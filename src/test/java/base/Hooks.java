package base;

import com.microsoft.playwright.Page;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.testng.ITestResult;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import utils.ScreenshotUtil;

public class Hooks {

    private static final Logger logger =
            LoggerFactory.getLogger(Hooks.class);

    @BeforeMethod
    public void setUp() {

        logger.info("Starting test setup");

        BrowserFactory.initBrowser();
    }

    protected Page getPage() {

        return BrowserFactory.getPage();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {

        try {

            Page page = getPage();

            if (result.getStatus() == ITestResult.FAILURE
                    && page != null
                    && !page.isClosed()) {

                ScreenshotUtil.captureScreenshot(
                        page,
                        result.getName()
                );
            }

        } catch (Exception e) {

            logger.error("Cannot capture screenshot", e);

        } finally {

            BrowserFactory.closeBrowser();
        }
    }
}
