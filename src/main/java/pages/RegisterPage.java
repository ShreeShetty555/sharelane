package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * RegisterPage - Represents the registration form page.
 * Appears after entering a valid ZIP code (5+ digits).
 */
public class RegisterPage {

    WebDriver driver;

    // --- Locators ---

    // Registration form fields
    By firstNameInput = By.name("first_name");
    By lastNameInput = By.name("last_name");
    By emailInput = By.name("email");
    By passwordInput = By.name("password1");
    By confirmPasswordInput = By.name("password2");

    // Register button
    By registerButton = By.xpath("//input[@value='Register']");

    // Error message after failed registration
    By errorMessage = By.xpath("//span[@class='error_message']");

    // --- Constructor ---
    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    // --- Methods ---

    // Fill first name
    public void enterFirstName(String name) {
        driver.findElement(firstNameInput).sendKeys(name);
    }

    // Fill last name
    public void enterLastName(String name) {
        driver.findElement(lastNameInput).sendKeys(name);
    }

    // Fill email
    public void enterEmail(String email) {
        driver.findElement(emailInput).sendKeys(email);
    }

    // Fill password
    public void enterPassword(String password) {
        driver.findElement(passwordInput).sendKeys(password);
    }

    // Fill confirm password
    public void enterConfirmPassword(String password) {
        driver.findElement(confirmPasswordInput).sendKeys(password);
    }

    // Click Register button
    public void clickRegister() {
        driver.findElement(registerButton).click();
    }

    // Get error message text
    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }

    // Check if error message is displayed (safe - returns false if not found)
    public boolean isErrorDisplayed() {
        List<WebElement> elements = driver.findElements(errorMessage);
        return elements.size() > 0 && elements.get(0).isDisplayed();
    }
}
