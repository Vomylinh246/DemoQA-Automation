package tests;
import base.Hooks;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.AccordionPage;
import dataproviders.TestDataProvider;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import org.testng.annotations.AfterMethod;

public class AccordionTest extends Hooks {
    private final ThreadLocal<AccordionPage> accordionPage =
            new ThreadLocal<>();
    private AccordionPage getAccordionPage() {
        return accordionPage.get();
    }

    @BeforeMethod
    public void preparePage() {

        accordionPage.set(
                new AccordionPage(getPage())
        );

        accordionPage.get().openPage(AccordionPage.PATH);
    }

    @Test
    public void TC001_verifyDefaultState() {
        assertThat(getAccordionPage().getSectionContent(1))
                .isVisible();

        assertThat(getAccordionPage().getSectionContent(2))
                .isHidden();

        assertThat(getAccordionPage().getSectionContent(3))
                .isHidden();
    }

    /*@Test
    public void TC002_expandSection2() {
        accordionPage.clickSection(2);

        assertThat(accordionPage.getSectionContent(2))
                .isVisible();

        assertThat(accordionPage.getSectionContent(1))
                .isHidden();

        assertThat(accordionPage.getSectionContent(3))
                .isHidden();
    }

    @Test
    public void TC003_expandSection3() {
        accordionPage.clickSection(3);

        assertThat(accordionPage.getSectionContent(3))
                .isVisible();

        assertThat(accordionPage.getSectionContent(1))
                .isHidden();

        assertThat(accordionPage.getSectionContent(2))
                .isHidden();
    }*/

    @Test
    public void TC004_collapseSection1() {
        assertThat(getAccordionPage().getSectionContent(1))
                .isVisible();

        getAccordionPage().clickSection(1);

        assertThat(getAccordionPage().getSectionContent(1))
                .isHidden();
    }

    @Test
    public void TC005_switchBetweenSections() {
        getAccordionPage().clickSection(2);

        assertThat(getAccordionPage().getSectionContent(2))
                .isVisible();

        getAccordionPage().clickSection(3);

        assertThat(getAccordionPage().getSectionContent(3))
                .isVisible();

        assertThat(getAccordionPage().getSectionContent(2))
                .isHidden();

        getAccordionPage().clickSection(1);

        assertThat(getAccordionPage().getSectionContent(1))
                .isVisible();

        assertThat(getAccordionPage().getSectionContent(3))
                .isHidden();
    }
    /* @DataProvider
    public Object[][] sectionData() {

        return new Object[][] {
                {2},
                {3}
        };
    }*/
    @Test(dataProvider = "sectionData", dataProviderClass = TestDataProvider.class)
    public void verifyExpandSection(int section) {

        getAccordionPage().clickSection(section);

        for (int i = 1; i <= 3; i++) {

            if (i == section) {

                assertThat(
                        getAccordionPage().getSectionContent(i)
                ).isVisible();

            } else {

                assertThat(
                        getAccordionPage().getSectionContent(i)
                ).isHidden();
            }
        }
    }
   /* @Test
    public void TC997_verifyListenerPass() {
        Assert.assertTrue(true);
    }

    @Test
    public void TC998_verifyListenerFail() {
        Assert.fail("Intentional failure");
    }

    @Test
    public void TC999_verifyListenerSkip() {
        throw new SkipException("Intentional skip");
    }*/


}
