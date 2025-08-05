package BaseTestPackage;

import PageObjects_Android.FormPage;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.apache.commons.io.FileUtils;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

public class BaseTest {
    public AppiumDriverLocalService service;
    public AndroidDriver driver;
    protected FormPage formPage;
    Properties prop;

    @BeforeClass (alwaysRun = true)
    public void configureAppiumServer() throws URISyntaxException, IOException {

        // Set the device name for the Android driver
        prop = getGlobalVariables();
        String deviceName = prop.getProperty("deviceName");

        // Set up the Appium server
        StartAppiumServer();

        // Set up the desired capabilities for the Android driver
        // Note: You need to set the desired capabilities according to your app and device configuration
        UiAutomator2Options options = new UiAutomator2Options();
        options.setChromedriverExecutable("E:\\Appium_Automation\\ChromeDriver\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
        options.setDeviceName(deviceName); //AppiumEmulator API 36 (Emulator)
        //options.setDeviceName("Android Device"); // (Real Device)
        // To run the app on a real device, we need to configure Developer Options on the device
        // Follow this link and enable Developer Options on your Android device: https://developer.android.com/studio/debug/dev-options.html
        // Connect your Android device to your computer via USB, Through Developer Tools enable USB debugging,
        // and ensure the device is recognized by ADB.
        //(Optional but useful):
        //Enable Install via USB
        //Enable USB Debugging (Security Settings) (if prompted)

        options.setApp(System.getProperty("user.dir")+"\\src\\test\\java\\resources\\General-Store.apk");

        // Initialize the Android driver with the Appium server URL and desired capabilities
        //driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
        //or
        driver = new AndroidDriver(service.getUrl(), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        formPage = new FormPage(driver);
    }

    @AfterClass (alwaysRun = true)
    public void testDown(){
        // Close the driver after use
        if (driver != null) {
            driver.quit();
        }
        // Stop the Appium server
        if (service != null && service.isRunning()) {
            service.stop();
        }
    }

    public void StartAppiumServer() throws IOException {
        // Load the global variables from the properties file
        prop = getGlobalVariables();
        // Get the IP address from the system property through Maven commands (mvn test -Dkey=Value) or properties file
        String ipAddress = System.getProperty("ipAddress")!=null ? System.getProperty("ipAddress") :
                prop.getProperty("ipAddress");
        // Set up the Appium server using AppiumDriverLocalService
        service = new AppiumServiceBuilder().withAppiumJS(new File("C:\\Users\\nikhi\\appium" +
                "-global\\node_modules\\appium\\build\\lib\\main.js")).withIPAddress(ipAddress).usingPort(Integer.parseInt(prop.getProperty("port"))).build();
        // Start the Appium server
        service.start();
    }

    public Properties getGlobalVariables() throws IOException {
        prop = new Properties();
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\Resources\\data" +
                ".properties");
        prop.load(fis);
        return prop;
    }

    public List<HashMap<String, String>> getJsonData(String jsonFilePath) throws IOException {
        // Convert the JSON file (eCommerce.json) data into the String format
        String jsonContent = FileUtils.readFileToString(new File(jsonFilePath), StandardCharsets.UTF_8);
        // Convert String data to List of HashMap
        ObjectMapper mapper = new ObjectMapper();
        List<HashMap<String, String>> data =  mapper.readValue(jsonContent,
                new TypeReference<List<HashMap<String, String>>>() {
        });
        return data;
    }
}
