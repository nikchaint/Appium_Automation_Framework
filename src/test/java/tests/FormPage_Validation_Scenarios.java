package tests;

import BaseTestPackage.BaseTest;
import PageObjects_Android.ProductCataloguePage;
import com.google.common.collect.ImmutableMap;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FormPage_Validation_Scenarios extends BaseTest {

    // This BeforeMethod is not working may be issues in app Activity
//    @BeforeMethod
//    public void preSetup() throws InterruptedException {
//        // This method executes before every test and as we have startActivity, everyTime the FormPage will open.
//        // Here, the Activity output is:
//        // C:\Users\nikhi\AppData\Local\Android\Sdk\platform-tools>adb shell dumpsys window | find "mCurrentFocus"
//        // mCurrentFocus=Window{21c7963 u0 com.androidsample.generalstore/com.androidsample.generalstore.MainActivity}
//        // But somehow the MainActivity is not working, so we are using SplashActivity
//        ((JavascriptExecutor)driver).executeScript(
//                "mobile: startActivity",
//                ImmutableMap.of("intent", "com.androidsample.generalstore/com.androidsample.generalstore.SplashActivity"
//                ));
//    }

    @Test (priority = 1)
    public void FormFillPage_Validation() throws InterruptedException {
        // fromPage object is initialized in the Class BaseTest >> Method "configureAppiumServer"

        //formPage.enterName("TestUser");
        formPage.selectGender("female");
        formPage.selectCountry("Australia"); //Select the "Australia" country from the dropdown

        ProductCataloguePage productCataloguePage = formPage.clickLetsShop();

        //Verify text from Toast popup
        // Here we cannot spy on the Toast Message directly using Appium Inspector, but to implement this toast
        //  message, developers need to use android.widget.Toast so we can directly take a reference of the Toast message
        String toastMessage = formPage.getErrorMessageText();
        Assert.assertEquals(toastMessage, "Please enter name"); // Correct: "Please enter your name"
    }

    @Test (priority = 2)
    public void FormFillPage_PositiveFlow() throws InterruptedException {
        // fromPage object is initialized in the Class BaseTest >> Method "configureAppiumServer"

        formPage.enterName("TestUser");
        formPage.selectGender("female");
        formPage.selectCountry("Australia"); //Select the "Australia" country from the dropdown

        ProductCataloguePage productCataloguePage = formPage.clickLetsShop();
    }
}


