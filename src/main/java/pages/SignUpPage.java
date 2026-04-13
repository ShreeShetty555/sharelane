package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * SignUpPage - Represents the ZIP code entry page.
 * User enters ZIP code here before proceeding to registration.
 */
public class SignUpPage {

    WebDriver driver;

    // --- Locators ---

    // Sign Up link on the main page
    By signUpLink = By.linkText("Sign up");

    // ZIP code input field
    By zipCodeInput = By.name("zip_code");

    // Continue button to submit ZIP code
    By continueButton = By.xpath("//input[@value='Continue']");

    // Error message when ZIP code is invalid
    By errorMessage = By.xpath("//span[@class='error_message']");

    // --- Constructor ---
    public SignUpPage(WebDriver driver) {
        this.driver = driver;
    }

    // --- Methods ---

    // Click the Sign Up link
    public void clickSignUp() {
        driver.findElement(signUpLink).click();
    }

    // Enter ZIP code value
    public void enterZipCode(String zipCode) {
        driver.findElement(zipCodeInput).clear();
        driver.findElement(zipCodeInput).sendKeys(zipCode);
    }

    // Click Continue button
    public void clickContinue() {
        driver.findElement(continueButton).click();
    }

    // Get the error message text
    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }

    // Check if error message is displayed (safe - returns false if not found)
    public boolean isErrorDisplayed() {
        List<WebElement> elements = driver.findElements(errorMessage);
        return elements.size() > 0 && elements.get(0).isDisplayed();
    }
}
