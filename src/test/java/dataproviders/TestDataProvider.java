
package dataproviders;

import org.testng.annotations.DataProvider;
import com.fasterxml.jackson.databind.JsonNode;
import utils.JsonReader;
import utils.ExcelReader;

public class TestDataProvider {

    @DataProvider(name = "sectionData")
    public static Object[][] getSectionData() {

        return new Object[][] {
                {2},
                {3}
        };
    }

    @DataProvider(name = "textBoxJsonData",
    parallel = true)
    public static Object[][] getTextBoxJsonData() {

        JsonNode jsonData =
                JsonReader.readJson("test-data/textbox.json");

        Object[][] data =
                new Object[jsonData.size()][4];

        for (int i = 0; i < jsonData.size(); i++) {

            JsonNode row = jsonData.get(i);

            data[i][0] = row.get("fullName").asText();
            data[i][1] = row.get("email").asText();
            data[i][2] = row.get("currentAddress").asText();
            data[i][3] = row.get("permanentAddress").asText();
        }

        return data;
    }

    @DataProvider(name = "textBoxExcelData", parallel = true)
    public static Object[][] getTextBoxExcelData() {

        return ExcelReader.readExcel(
                "test-data/textbox.xlsx",
                "TextBox"
        );
    }
}
