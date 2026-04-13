package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * HomePage - Represents the ShareLane landing page (https://www.sharelane.com/).
 * Contains methods to interact with homepage elements.
 */
public class HomePage {

    WebDriver driver;

    // --- Locators ---

    // Red warning messages on the homepage (uses <font color="red"> tags)
    By redWarnings = By.xpath("//font[@color='red']");

    // The "ENTER" link to go to main page (uses linkText - more reliable)
    By enterLink = By.linkText("ENTER");

    // --- Constructor ---
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // --- Methods ---

    // Get all red warning text elements
    public List<WebElement> getRedWarnings() {
        return driver.findElements(redWarnings);
    }

    // Check if any warning text is displayed (safe - uses findElements)
    public boolean isWarningDisplayed() {
        List<WebElement> warnings = driver.findElements(redWarnings);
        return warnings.size() > 0;
    }

    // Get the color CSS value of the first red warning text
    // Returns "rgba(255, 0, 0, 1)" for red font elements in Chrome
    public String getWarningColor() {
        return driver.findElement(redWarnings).getCssValue("color");
    }

    // Click the ENTER link to proceed to main page
    public void clickEnter() {
        driver.findElement(enterLink).click();
    }
}
