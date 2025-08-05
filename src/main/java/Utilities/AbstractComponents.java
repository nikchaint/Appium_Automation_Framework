package Utilities;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

/**
 * This class contains common methods for performing gestures on mobile elements.
 * It uses JavaScriptExecutor to perform long press, swipe, and drag-and-drop actions.
 */
public class AbstractComponents {

    AndroidDriver driver;
    WebDriverWait wait;

    public AbstractComponents(AndroidDriver driver){
        this.driver = driver;
        // Initialize WebDriverWait with a default timeout of 5 seconds
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void longPressGesture(WebElement element){
        // Perform long press on the element
        //using JavaScriptExecutor to perform long press
        // we have three ways to perform long press 1. using TouchAction, 2. using JavaScriptExecutor,
        // 3. Using W3C Actions API "mobile":longPress, but 1st is deprecated from Appium Java Client (v8 and above).
        // 3rd one is more complicated to implement but reliable.
        // So we will use JavaScriptExecutor to perform long press, which has some limitations but
        // Easy to use: Simple for gestures
        // Deprecated: Works (but limited)
        // Appium Specific: May not support complex actions
        //Might break in new versions of Appium: Supported officially

        ((JavascriptExecutor) driver).executeScript("mobile: longClickGesture",
                ImmutableMap.of("elementId", ((RemoteWebElement) element).getId(),
                        "duration", 2000));

        // Deprecated: Perform long press using TouchAction
        //  TouchAction <?> action = new TouchAction<>(driver);
        // action.longPress(LongPressOptions.longPressOptions()
        //               .withElement(ElementOption.element(peopleNameField))
        //                .withDuration(Duration.ofSeconds(2)))
        //       .release()
        //       .perform();
    }

    public void scrollToText(String country) {
        driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"" + country + "\"));"));
    }

    //Not Used in this project, but can be used in future projects.
    public void swipeAction(WebElement element, String direction){
        ((JavascriptExecutor)driver).executeScript("mobile: swipeGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement)element).getId(),
                "direction", direction,
                "percent", 0.3)); // Swipe 30% of the element's width to the left.
        //The distance of the swipe is based on "percent" of the element's width/height.
        //A longer swipe (higher percent) increases the chance of overshooting.
    }

    //Not Used in this project, but can be used in future projects.
    public void dragAndDrop(WebElement source, int endX, int endY) {
        ((JavascriptExecutor) driver).executeScript("mobile: dragGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) source).getId(),
                "endX", endX,
                "endY", endY
        ));
        // endX and endY values may vary based on the device screen size and resolution.
        // Use Appium Inspector to get the exact coordinates for your device.
    }

    public void waitUntilTextToBePresentInElementLocated(By element, String pageTitle) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(element, pageTitle));
    }

    /**
     * Switches the context to the WebView if available.
     * This method waits until a WebView context is available.
     * Context: NATIVE_APP
     * Context: WEBVIEW_com.androidsample.generalstore
     */
    public void waitUntilContextGetChange(String contextToWaitFor) {
        // Wait until the web view context is available
        // Using a lambda expression here as a custom condition to wait for:
        //getContextHandles() returns all available contexts (e.g., "NATIVE_APP", "WEBVIEW_com.androidsample.generalstore", etc.).
        //It waits until at least one context contains "WEBVIEW", which means the browser/web view is loaded.
        wait.until(d -> {
            Set<String> contextNames = driver.getContextHandles();
            return contextNames.stream().anyMatch(context -> context.contains(contextToWaitFor));
        });
    }

    public void switchToContext(String context) {
        //    // Switch to WebView context
        Set<String> contexts = driver.getContextHandles();
            for(String contextName : contexts){
            if(contextName.contains(context)){
                driver.context(context);
                System.out.println("Available context: " + context);
                break; // Switch to the first available web view context
            }
        }
    }

    public void waitUntilElementIsVisible(By element) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(element));
    }


}
