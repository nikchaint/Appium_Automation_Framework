package PageObjects_Android;

import Utilities.AbstractComponents;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CartPage extends AbstractComponents {
    AndroidDriver driver;

    public CartPage(AndroidDriver driver){
        super(driver); // Call the constructor of AbstractComponents
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(id = "com.androidsample.generalstore:id/productPrice")
    private List<WebElement> productPricesWebElement;

    @AndroidFindBy (id = "com.androidsample.generalstore:id/totalAmountLbl")
    private WebElement totalAmountLabel;

    @AndroidFindBy (id = "com.androidsample.generalstore:id/termsButton")
    private WebElement termsAndConditionButton;

    @AndroidFindBy (id = "android:id/button1")
    private WebElement acceptTermsAndConditionButton;

    @AndroidFindBy (className = "android.widget.CheckBox")
    private WebElement notifyOnDiscountCheckbox;

    @AndroidFindBy (id = "com.androidsample.generalstore:id/btnProceed")
    private WebElement proceedButton;

    By googleTextArea = By.name("q");

    public int getTheTotalProductCountInCart(){
        return productPricesWebElement.size(); // Return the count of products in the cart
    }

    public double getTheSumOfAllProductsInCart() {
        double totalSum = 0;
        for (int i = 0; i < getTheTotalProductCountInCart(); i++) {
            String productPrice = productPricesWebElement.get(i).getText();
            // Remove the currency symbol and convert to float for comparison
            String actualPriceInStringFormat = productPrice.substring(1);
            double actualPrice = Double.parseDouble(actualPriceInStringFormat);
            totalSum = totalSum + actualPrice;
        }
        return totalSum; // Return the total sum of all products in the cart
    }

    public double getTheActualTotalPriceInCart() {
        String totalAmountInString =
                totalAmountLabel.getText();
        // Remove the currency symbol and convert to float for comparison
        String expectedTotalAmountInStringFormat = totalAmountInString.substring(2);

        return Double.parseDouble(expectedTotalAmountInStringFormat); // Return the expected total amount in the cart
    }

    public void clickTermsAndConditionsButton() {
        longPressGesture(termsAndConditionButton);
        acceptTermsAndConditionButton.click();
    }

    public void clickNotifyOnDiscountCheckbox() {
        notifyOnDiscountCheckbox.click();
    }

    public void clickProceedButton() {
        proceedButton.click();

        waitUntilContextGetChange("WEBVIEW");
        switchToContext("WEBVIEW");// Switch to the web view context after clicking the Proceed button

        waitUntilElementIsVisible(googleTextArea); // Wait until the Google search text area is visible
        driver.findElement(By.name("q")).sendKeys("Rahul Shetty Academy", Keys.ENTER);
        driver.pressKey(new KeyEvent(AndroidKey.BACK));

        waitUntilContextGetChange("NATIVE_APP");
        switchToContext("NATIVE_APP"); // Switch back to the native app context after performing the search
    }


}
