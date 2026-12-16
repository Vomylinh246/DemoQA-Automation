
package utils;

import com.microsoft.playwright.Page;
import io.qameta.allure.Allure;

import java.io.ByteArrayInputStream;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ScreenshotUtil {
    private static final Logger logger =
            LoggerFactory.getLogger(ScreenshotUtil.class);

    public static void captureScreenshot(
            Page page, String testName) {

        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern(
                        "yyyyMMdd_HHmmss_SSS"
                ));

        String fileName =
                testName + "_" + timestamp
                        + "_" + UUID.randomUUID() + ".png";

        String filePath = "screenshots/" + fileName;

        // Capture screenshot and save to file
        byte[] screenshot = page.screenshot(
                new Page.ScreenshotOptions()
                        .setPath(Paths.get(filePath))
                        .setFullPage(true)
        );

        // Attach screenshot to Allure Report
        Allure.addAttachment(
                "Failure Screenshot",
                "image/png",
                new ByteArrayInputStream(screenshot),
                ".png"
        );

        logger.info("Screenshot saved: {}", filePath);
    }
}
