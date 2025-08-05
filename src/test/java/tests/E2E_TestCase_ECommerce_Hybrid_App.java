package tests;

import BaseTestPackage.BaseTest;
import PageObjects_Android.CartPage;
import PageObjects_Android.ProductCataloguePage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;


public class E2E_TestCase_ECommerce_Hybrid_App extends BaseTest {

    @Test (dataProvider = "getData", groups = {"smoke"})
    public void generalStoreHybridAppTest(HashMap<String, String> input) throws InterruptedException {
        // We can use the Page Object Model to interact with the elements on the form page

        // 1. Login
        // fromPage object is initialized in the Class BaseTest >> Method "configureAppiumServer"
        formPage.enterName(input.get("name"));
        formPage.selectGender(input.get("gender"));
        formPage.selectCountry(input.get("country")); //Select the country from the dropdown
        ProductCataloguePage productCataloguePage = formPage.clickLetsShop();

        productCataloguePage.addProductByIndex(0); // Add the first product to the cart
        // as after adding to Cart, the Add to Cart button text changes to Added to Cart, we can use again index as 0 to
        // select the one more product
        productCataloguePage.addProductByIndex(0); // Add the second product to the cart

        CartPage cartPage = productCataloguePage.goToCart("Cart");
        double totalSumOfProductInCart = cartPage.getTheSumOfAllProductsInCart();
        double actualSumOfProductInCart = cartPage.getTheActualTotalPriceInCart();

        // Validate the total amount
        Assert.assertEquals(actualSumOfProductInCart, totalSumOfProductInCart);

        cartPage.clickTermsAndConditionsButton();
        cartPage.clickNotifyOnDiscountCheckbox();
        cartPage.clickProceedButton();
    }

    @DataProvider
    public Object[][] getData() throws IOException {

        List<HashMap<String, String>> data = getJsonData(System.getProperty("user.dir")+"\\src\\test\\java\\testData" +
                "\\eCommerce.json");

        return new Object[][]{{data.get(0)}};
    }
}
