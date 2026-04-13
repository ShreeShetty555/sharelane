package utils;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

/**
 * ScreenshotUtil - Captures screenshots and saves them in organized folders.
 * Naming format: TestCaseName_Status_Timestamp.png
 * Uses Java NIO (no extra dependency needed).
 */
public class ScreenshotUtil {

    /**
     * Takes a screenshot and saves it to: screenshots/testCaseName/
     *
     * @param driver       - the WebDriver instance
     * @param testCaseName - name of the test case (used as folder name)
     * @param status       - PASS or FAIL
     */
    public static void captureScreenshot(WebDriver driver, String testCaseName, String status) {

        try {
            // Generate timestamp for unique file naming
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

            // Build the file name: e.g. TestCase1_HomePage_PASS_20260412_120000.png
            String fileName = testCaseName + "_" + status + "_" + timestamp + ".png";

            // Build the folder path: screenshots/TestCase1_HomePage/
            String folderPath = "screenshots" + File.separator + testCaseName;

            // Create folder if it does not exist
            File folder = new File(folderPath);
            if (!folder.exists()) {
                folder.mkdirs();
            }

            // Take the screenshot
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            // Save the screenshot using Java NIO
            File destFile = new File(folderPath + File.separator + fileName);
            Files.copy(srcFile.toPath(), destFile.toPath(), StandardCopyOption.REPLACE_EXISTING);

            System.out.println("Screenshot saved: " + destFile.getAbsolutePath());

        } catch (Exception e) {
            System.out.println("Failed to save screenshot: " + e.getMessage());
        }
    }
}
