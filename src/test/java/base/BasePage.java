
package base;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Allure;
import utils.ConfigReader;
import org.testng.Assert;
import io.qameta.allure.Allure;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BasePage {
    private static final Logger logger =
            LoggerFactory.getLogger(BasePage.class);

    protected final Page page;

    public BasePage(Page page) {
        this.page = page;
    }

    public void navigateTo(String url) {

        logger.info("Navigate to: {}", url);

        Allure.step("Navigate to: " + url, () -> {
            page.navigate(url);
        });
    }

    public void click(String locator) {

        logger.info("Click element: {}", locator);

        Allure.step("Click element: " + locator, () -> {
            page.locator(locator).click();
        });
    }

    public void fill(String locator, String value) {

        logger.info("Fill element: {}", locator);

        Allure.step("Fill element: " + locator, () -> {
            page.locator(locator).fill(value);
        });
    }

    public String getText(String locator) {

        logger.debug("Get text from element: {}", locator);

        return page.locator(locator).innerText();
    }

    public Locator getLocator(String selector) {
        return page.locator(selector);
    }

    public String getTitle() {
        return page.title();
    }

    public void openPage(String path) {

        navigateTo(
                ConfigReader.get("base.url") + path
        );
    }

    public void isVisible(String selector) {
        page.locator(selector).isVisible();

    }

    public void verifyElementText(
            String locator, String expectedValue) {

        logger.info("Verify text of element 123: {}", locator);

        Allure.step("Verify text of: " + locator, () -> {

            assertThat(page.locator(locator))
                    .hasText(expectedValue);

        });
    }

}
