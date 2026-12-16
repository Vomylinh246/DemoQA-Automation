package tests;

import base.Hooks;
import io.qameta.allure.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pages.TextBoxPage;
import utils.Locators;
import com.fasterxml.jackson.databind.JsonNode;
import org.testng.annotations.DataProvider;
import utils.JsonReader;
import utils.ExcelReader;
import dataproviders.TestDataProvider;
import org.testng.annotations.AfterMethod;


@Epic("DemoQA Automation")
@Feature("Elements - Text Box")
public class TextBoxTest extends Hooks {
    private static final Logger log = LoggerFactory.getLogger(TextBoxTest.class);
    private final ThreadLocal<TextBoxPage> textBoxPage =
            new ThreadLocal<>();

    private TextBoxPage getTextBoxPage() {
        return textBoxPage.get();
    }

    @BeforeMethod
    public void preparePage() {

        textBoxPage.set(
                new TextBoxPage(getPage())
        );

        getTextBoxPage().openPage(TextBoxPage.PATH);
    }

    @AfterMethod(alwaysRun = true)
    public void clearPageObject() {
        textBoxPage.remove();
    }


   /* @DataProvider(name = "textBoxData")
    public Object[][] getTextBoxData() {

        JsonNode jsonData =
                JsonReader.readJson("test-data/textbox.json");

        Object[][] testData =
                new Object[jsonData.size()][4];

        for (int i = 0; i < jsonData.size(); i++) {

            JsonNode row = jsonData.get(i);

            testData[i][0] = row.get("fullName").asText();

            testData[i][1] = row.get("email").asText();

            testData[i][2] = row.get("currentAddress").asText();

            testData[i][3] = row.get("permanentAddress").asText();
        }

        return testData;
    }*/

    @Test(enabled = false)/*(dataProvider = "textBoxData")*/
    @Parameters({"fullName", "email", "currentAddress", "permanentAddress"})

    public void TC001_TextBox_fillInAllValues(String fullName, String email, String currentAddress, String permanentAddress) {
        getTextBoxPage().fill(Locators.textBoxFullName, fullName);
        getTextBoxPage().fill(Locators.textBoxEmail, email);
        getTextBoxPage().fill(Locators.textBoxCurrentAddress, currentAddress);
        getTextBoxPage().fill(Locators.textBoxPermanentAddress, permanentAddress);
        getTextBoxPage().click(Locators.textBoxSubmitButton);
        getTextBoxPage().verifyElementText(Locators.textBoxOutputName, "Name:" + fullName);
        getTextBoxPage().verifyElementText(Locators.textBoxOutputEmail, "Email:" + email);
        getTextBoxPage().verifyElementText(Locators.textBoxOutputCurrentArea, "Current Address :" + currentAddress);
        getTextBoxPage().verifyElementText(Locators.textBoxOutputPermananetAddress, "Permananet Address :" + permanentAddress);
    }

    /* @DataProvider(name = "textBoxExcelData")
     public Object[][] getTextBoxExcelData() {

         return ExcelReader.readExcel(
                 "test-data/textbox.xlsx",
                 "TextBox"
         );
     }*/
    @Test(dataProvider = "textBoxExcelData", dataProviderClass = TestDataProvider.class)
    public void TC002_TextBox_fillInAllValues(String fullName, String email, String currentAddress, String permanentAddress) {
        getTextBoxPage().fill(Locators.textBoxFullName, fullName);
        getTextBoxPage().fill(Locators.textBoxEmail, email);
        getTextBoxPage().fill(Locators.textBoxCurrentAddress, currentAddress);
        getTextBoxPage().fill(Locators.textBoxPermanentAddress, permanentAddress);
        getTextBoxPage().click(Locators.textBoxSubmitButton);

        getTextBoxPage().verifyElementText(Locators.textBoxOutputName, "Name:" + fullName);
        getTextBoxPage().verifyElementText(Locators.textBoxOutputEmail, "Email:" + email);
        getTextBoxPage().verifyElementText(Locators.textBoxOutputCurrentArea, "Current Address :" + currentAddress);
        getTextBoxPage().verifyElementText(Locators.textBoxOutputPermananetAddress, "Permananet Address :" + permanentAddress);

    }
}
