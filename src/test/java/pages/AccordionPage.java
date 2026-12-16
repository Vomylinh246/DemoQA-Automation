
package pages;

import base.BasePage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class AccordionPage extends BasePage {

    public static final String PATH = "/accordian";

    public AccordionPage(Page page) {
        super(page);
    }

    public Locator getSectionHeading(int section) {

        return getLocator(
                "#section" + section + "Heading"
        );
    }

    public Locator getSectionContent(int section) {

        return getLocator(
                "#section" + section + "Content"
        );
    }

    public void clickSection(int section) {
        getSectionHeading(section).click();
    }
}
