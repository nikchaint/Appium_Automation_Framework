package PageObjects_Android;

import Utilities.AbstractComponents;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class FormPage extends AbstractComponents {
    AndroidDriver driver;

    // Constructor to initialize the driver and elements on this page
    public FormPage(AndroidDriver driver){
        super(driver); // Call the constructor of AbstractComponents
        this.driver = driver;
        // Initialize the elements on this page
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }
    @AndroidFindBy (id = "com.androidsample.generalstore:id/nameField")
    private WebElement nameField;

    @AndroidFindBy (id = "com.androidsample.generalstore:id/radioFemale")
    private WebElement femaleRadioButton;

    @AndroidFindBy (id = "com.androidsample.generalstore:id/radioMale")
    private WebElement maleRadioButton;

    @AndroidFindBy (id = "android:id/text1")
    private WebElement countryDropdown;

    @AndroidFindBy (id = "com.androidsample.generalstore:id/btnLetsShop")
    private WebElement letsShopButton;

    @AndroidFindBy (xpath = "//android.widget.Toast[1]")
    private WebElement toastErrorMessage;

    public void enterName(String name) {
        nameField.sendKeys(name);
    }

    public void selectGender(String gender){
        if(gender.contains("female")){
            femaleRadioButton.click();
        }else{
            maleRadioButton.click();
        }
    }

    public void selectCountry(String countryName) {
        countryDropdown.click();
        scrollToText(countryName);
        driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text='" + countryName + "']")).click();
    }

    public ProductCataloguePage clickLetsShop() {
        letsShopButton.click();
        return new ProductCataloguePage(driver);
    }

    public @Nullable String getErrorMessageText(){
        return toastErrorMessage.getAttribute("name");
    }

}
