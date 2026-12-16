
package tests;

import com.microsoft.playwright.*;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BrowserTest {

    @Test
    public void openAccordionPage() {

        try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions()
                            .setHeadless(false)
            );

            Page page = browser.newPage();

            page.navigate(
                    "https://demo-qa-app.azurewebsites.net/accordian"
            );

            assertThat(
                    page.getByText(
                            "What is Lorem Ipsum?",
                            new Page.GetByTextOptions().setExact(true)
                    )
            ).isVisible();

            System.out.println("Page title: " + page.title());

            browser.close();
        }

    }
}
