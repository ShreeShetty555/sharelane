package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * SearchPage - Represents search functionality on the main ShareLane page.
 * Used for searching books and adding to cart.
 */
public class SearchPage {

    WebDriver driver;

    // --- Locators ---

    // Search input box
    By searchInput = By.name("keyword");

    // Search button
    By searchButton = By.xpath("//input[@value='Search']");

    // "Nothing is found :(" message for invalid search (can be in any element)
    By notFoundMessage = By.xpath("//*[contains(text(),'Nothing is found')]");

    // Error message (e.g., "No keyword is provided", "You must log in")
    By errorMessage = By.xpath("//span[@class='error_message']");

    // "Add to Cart" link in search results
    By addToCartLink = By.xpath("//a[contains(@href,'add_to_cart')]");

    // --- Constructor ---
    public SearchPage(WebDriver driver) {
        this.driver = driver;
    }

    // --- Methods ---

    // Type a keyword into the search box
    public void enterSearchKeyword(String keyword) {
        driver.findElement(searchInput).clear();
        driver.findElement(searchInput).sendKeys(keyword);
    }

    // Click the Search button
    public void clickSearch() {
        driver.findElement(searchButton).click();
    }

    // Get the "not found" message text
    public String getNotFoundMessage() {
        return driver.findElement(notFoundMessage).getText();
    }

    // Check if "not found" message is displayed (safe - uses findElements)
    public boolean isNotFoundDisplayed() {
        List<WebElement> elements = driver.findElements(notFoundMessage);
        return elements.size() > 0 && elements.get(0).isDisplayed();
    }

    // Click Add to Cart link (first one found in results)
    public void clickAddToCart() {
        driver.findElement(addToCartLink).click();
    }

    // Get error message text
    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }

    // Check if error message is displayed (safe - uses findElements)
    public boolean isErrorDisplayed() {
        List<WebElement> elements = driver.findElements(errorMessage);
        return elements.size() > 0 && elements.get(0).isDisplayed();
    }
}
