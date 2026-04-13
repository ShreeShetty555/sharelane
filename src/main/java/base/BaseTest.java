package base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * BaseTest - Sets up and tears down the browser before/after each test.
 * Loads config.properties for URL and browser settings.
 */
public class BaseTest {

    // Shared WebDriver instance for all tests
    public WebDriver driver;

    // Properties object to read config values
    public Properties prop;

    @BeforeMethod
    public void setUp() throws IOException {

        // Load config.properties file
        prop = new Properties();
        FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
        prop.load(fis);
        fis.close(); // close file stream after loading

        // Read browser from config
        String browser = prop.getProperty("browser");

        // Use WebDriverManager to auto-download the correct driver
        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");       // open browser maximized
            options.addArguments("--disable-notifications");  // block popups
            driver = new ChromeDriver(options);
        }

        // Set implicit wait so elements have time to load (10 seconds)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Set page load timeout (15 seconds max per page)
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15));

        // Open the ShareLane website from config
        driver.get(prop.getProperty("url"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        // Close the browser after each test
        if (driver != null) {
            driver.quit();
        }
    }
}
