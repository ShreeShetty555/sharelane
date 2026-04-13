package tests;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.RegisterPage;
import pages.SearchPage;
import pages.SignUpPage;
import utils.ScreenshotUtil;

/**
 * ShareLaneTest - Contains 6 test cases for ShareLane website.
 * Each test is independent and runs in strict sequence using priority.
 * Negative tests PASS when expected error message is displayed.
 */
public class ShareLaneTest extends BaseTest {

    // =========================================================
    // TEST CASE 1: Home Page Validation
    // Verify red warning messages are displayed on the homepage
    // =========================================================
    @Test(priority = 1)
    public void testCase1_HomePage() {

        String testName = "TestCase1_HomePage";
        System.out.println("\n=== " + testName + " ===");

        try {
            // Step 1: Open ShareLane homepage (already done by @BeforeMethod)
            HomePage homePage = new HomePage(driver);

            // Step 2: Verify warning messages are displayed
            boolean warningsVisible = homePage.isWarningDisplayed();
            Assert.assertTrue(warningsVisible, "Warning messages should be displayed on homepage");

            // Step 3: Validate both warning texts are displayed
            List<WebElement> warnings = homePage.getRedWarnings();
            System.out.println("  Number of red warnings found: " + warnings.size());

            // Print each warning text
            for (WebElement warning : warnings) {
                System.out.println("  Warning: " + warning.getText());
            }

            // Verify at least 2 warnings exist
            Assert.assertTrue(warnings.size() >= 2, "At least 2 warning messages should be displayed");

            // Step 4: Validate text color is RED
            // Chrome returns "rgba(255, 0, 0, 1)" for <font color="red">
            String warningColor = homePage.getWarningColor();
            System.out.println("  Warning color (CSS): " + warningColor);

            Assert.assertTrue(
                warningColor.contains("255, 0, 0"),
                "Warning text color should be RED. Actual: " + warningColor
            );

            // PASS: Both warnings displayed in RED color
            System.out.println(testName + " → PASS → Both warnings displayed in RED color");

        } catch (AssertionError ae) {
            System.out.println(testName + " → FAIL → Expected behavior NOT observed");
            throw ae;
        } catch (Exception e) {
            System.out.println(testName + " → FAIL → " + e.getMessage());
            Assert.fail(testName + " failed: " + e.getMessage());
        }
    }

    // =========================================================
    // TEST CASE 2: Zip Code Validation (Negative - less than 5 digits)
    // Enter invalid ZIP → expect error → PASS if error shown
    // =========================================================
    @Test(priority = 2)
    public void testCase2_ZipValidation() {

        String testName = "TestCase2_ZipValidation";
        System.out.println("\n=== " + testName + " ===");

        try {
            HomePage homePage = new HomePage(driver);
            SignUpPage signUpPage = new SignUpPage(driver);

            // Step 1: Click ENTER to go to main page
            homePage.clickEnter();

            // Step 2: Click SIGN UP link
            signUpPage.clickSignUp();

            // Step 3: Enter zip code less than 5 digits (invalid)
            signUpPage.enterZipCode("123");
            System.out.println("  Entered invalid zip code: 123");

            // Step 4: Click Continue button
            signUpPage.clickContinue();

            // Step 5: Verify error message is displayed
            Assert.assertTrue(signUpPage.isErrorDisplayed(),
                "Error message should be displayed for invalid zip code");

            String errorMsg = signUpPage.getErrorMessage();
            System.out.println("  Error message: " + errorMsg);

            // Verify error mentions ZIP code should have 5 digits
            Assert.assertTrue(
                errorMsg.contains("ZIP code should have 5 digits"),
                "Expected 'ZIP code should have 5 digits'. Actual: " + errorMsg
            );

            // PASS: Error displayed for invalid ZIP
            System.out.println(testName + " → PASS → Error displayed for invalid ZIP");

        } catch (AssertionError ae) {
            System.out.println(testName + " → FAIL → Expected behavior NOT observed");
            throw ae;
        } catch (Exception e) {
            System.out.println(testName + " → FAIL → " + e.getMessage());
            Assert.fail(testName + " failed: " + e.getMessage());
        }
    }

    // =========================================================
    // TEST CASE 3: Registration (Missing Email)
    // Leave email empty → expect error → PASS if error shown
    // =========================================================
    @Test(priority = 3)
    public void testCase3_Registration() {

        String testName = "TestCase3_Registration";
        System.out.println("\n=== " + testName + " ===");

        try {
            HomePage homePage = new HomePage(driver);
            SignUpPage signUpPage = new SignUpPage(driver);
            RegisterPage registerPage = new RegisterPage(driver);

            // Step 1: Navigate to Sign Up page
            homePage.clickEnter();
            signUpPage.clickSignUp();

            // Enter valid zip code (5 digits) and proceed
            signUpPage.enterZipCode("12345");
            System.out.println("  Entered valid zip code: 12345");

            // Step 2: Click Continue to go to registration form
            signUpPage.clickContinue();

            // Step 3: Fill all fields EXCEPT email (leave email empty)
            registerPage.enterFirstName("Test");
            registerPage.enterLastName("User");
            // Skipping email intentionally to trigger error
            registerPage.enterPassword("Test1234");
            registerPage.enterConfirmPassword("Test1234");
            System.out.println("  Filled all fields except email");

            // Step 4: Click Register button
            registerPage.clickRegister();

            // Step 5: Verify error message about missing/invalid email
            Assert.assertTrue(registerPage.isErrorDisplayed(),
                "Error message should be displayed when email is missing");

            String errorMsg = registerPage.getErrorMessage();
            System.out.println("  Error message: " + errorMsg);

            // Verify error mentions invalid data
            Assert.assertTrue(
                errorMsg.contains("invalid data") || errorMsg.contains("error"),
                "Expected error about invalid data. Actual: " + errorMsg
            );

            // PASS: Email validation working
            System.out.println(testName + " → PASS → Email validation working");

        } catch (AssertionError ae) {
            System.out.println(testName + " → FAIL → Expected behavior NOT observed");
            throw ae;
        } catch (Exception e) {
            System.out.println(testName + " → FAIL → " + e.getMessage());
            Assert.fail(testName + " failed: " + e.getMessage());
        }
    }

    // =========================================================
    // TEST CASE 4: Invalid Book Search
    // Search wrong book → expect "Nothing is found" → PASS if shown
    // =========================================================
    @Test(priority = 4)
    public void testCase4_SearchInvalid() {

        String testName = "TestCase4_SearchInvalid";
        System.out.println("\n=== " + testName + " ===");

        try {
            HomePage homePage = new HomePage(driver);
            SearchPage searchPage = new SearchPage(driver);

            // Navigate to main page where search box is available
            homePage.clickEnter();

            // Step 1: Search for an invalid/non-existent book name
            String invalidBook = "xyzNonExistentBook123";
            searchPage.enterSearchKeyword(invalidBook);
            searchPage.clickSearch();
            System.out.println("  Searched for invalid book: " + invalidBook);

            // Step 2: Verify "Nothing is found :(" message is displayed
            Assert.assertTrue(searchPage.isNotFoundDisplayed(),
                "'Nothing is found' message should be displayed");

            // Step 3: Print the result message in console
            String resultMsg = searchPage.getNotFoundMessage();
            System.out.println("  Search result: " + resultMsg);

            Assert.assertTrue(
                resultMsg.contains("Nothing is found"),
                "Expected 'Nothing is found'. Actual: " + resultMsg
            );

            // PASS: Invalid book handled
            System.out.println(testName + " → PASS → Invalid book handled");

        } catch (AssertionError ae) {
            System.out.println(testName + " → FAIL → Expected behavior NOT observed");
            throw ae;
        } catch (Exception e) {
            System.out.println(testName + " → FAIL → " + e.getMessage());
            Assert.fail(testName + " failed: " + e.getMessage());
        }
    }

    // =========================================================
    // TEST CASE 5: Add to Cart Without Login
    // Search "Gitanjali" → Add to Cart → expect login error → PASS
    // =========================================================
    @Test(priority = 5)
    public void testCase5_AddToCart() {

        String testName = "TestCase5_AddToCart";
        System.out.println("\n=== " + testName + " ===");

        try {
            HomePage homePage = new HomePage(driver);
            SearchPage searchPage = new SearchPage(driver);

            // Navigate to main page
            homePage.clickEnter();

            // Step 1: Search for a valid book that exists on the site
            String validBook = "Gitanjali";
            searchPage.enterSearchKeyword(validBook);
            searchPage.clickSearch();
            System.out.println("  Searched for valid book: " + validBook);

            // Step 2: Try to click Add to Cart (without being logged in)
            searchPage.clickAddToCart();
            System.out.println("  Clicked 'Add to Cart' without login");

            // Step 3: Verify login-required error message is displayed
            Assert.assertTrue(searchPage.isErrorDisplayed(),
                "Error message should be displayed when not logged in");

            String errorMsg = searchPage.getErrorMessage();
            System.out.println("  Error message: " + errorMsg);

            // Verify error mentions need to log in
            Assert.assertTrue(
                errorMsg.contains("log in"),
                "Expected 'You must log in'. Actual: " + errorMsg
            );

            // PASS: Login restriction working
            System.out.println(testName + " → PASS → Login restriction working");

        } catch (AssertionError ae) {
            System.out.println(testName + " → FAIL → Expected behavior NOT observed");
            throw ae;
        } catch (Exception e) {
            System.out.println(testName + " → FAIL → " + e.getMessage());
            Assert.fail(testName + " failed: " + e.getMessage());
        }
    }

    // =========================================================
    // TEST CASE 6: Empty Search
    // Click search without input → expect error → PASS if shown
    // =========================================================
    @Test(priority = 6)
    public void testCase6_EmptySearch() {

        String testName = "TestCase6_EmptySearch";
        System.out.println("\n=== " + testName + " ===");

        try {
            HomePage homePage = new HomePage(driver);
            SearchPage searchPage = new SearchPage(driver);

            // Navigate to main page
            homePage.clickEnter();

            // Step 1: Click search button without entering any keyword
            searchPage.clickSearch();
            System.out.println("  Clicked Search without entering any keyword");

            // Step 2: Verify error message is displayed for empty search
            Assert.assertTrue(searchPage.isErrorDisplayed(),
                "Error message should be displayed for empty search");

            String errorMsg = searchPage.getErrorMessage();
            System.out.println("  Error message: " + errorMsg);

            // Verify error mentions no keyword provided
            Assert.assertTrue(
                errorMsg.contains("keyword"),
                "Expected 'No keyword is provided'. Actual: " + errorMsg
            );

            // PASS: Empty search validation working
            System.out.println(testName + " → PASS → Empty search validation working");

        } catch (AssertionError ae) {
            System.out.println(testName + " → FAIL → Expected behavior NOT observed");
            throw ae;
        } catch (Exception e) {
            System.out.println(testName + " → FAIL → " + e.getMessage());
            Assert.fail(testName + " failed: " + e.getMessage());
        }
    }

    // =========================================================
    // SCREENSHOT CAPTURE: Runs after every test (PASS or FAIL)
    // Runs BEFORE BaseTest.tearDown() so browser is still open
    // =========================================================
    @AfterMethod(alwaysRun = true)
    public void captureResult(ITestResult result) {

        // Get the test method name
        String testName = result.getMethod().getMethodName();

        // Map method names to screenshot folder names
        String folderName;
        switch (testName) {
            case "testCase1_HomePage":
                folderName = "TestCase1_HomePage";
                break;
            case "testCase2_ZipValidation":
                folderName = "TestCase2_ZipValidation";
                break;
            case "testCase3_Registration":
                folderName = "TestCase3_Registration";
                break;
            case "testCase4_SearchInvalid":
                folderName = "TestCase4_SearchInvalid";
                break;
            case "testCase5_AddToCart":
                folderName = "TestCase5_AddToCart";
                break;
            case "testCase6_EmptySearch":
                folderName = "TestCase6_EmptySearch";
                break;
            default:
                folderName = testName;
        }

        // Capture screenshot for BOTH pass and fail
        if (result.getStatus() == ITestResult.FAILURE) {
            ScreenshotUtil.captureScreenshot(driver, folderName, "FAIL");
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            ScreenshotUtil.captureScreenshot(driver, folderName, "PASS");
        }
    }
}
