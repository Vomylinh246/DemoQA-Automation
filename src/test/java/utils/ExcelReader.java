
package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.InputStream;

public class ExcelReader {

    public static Object[][] readExcel(
            String filePath,
            String sheetName) {

        try (InputStream input =
                     ExcelReader.class.getClassLoader()
                             .getResourceAsStream(filePath)) {

            if (input == null) {
                throw new RuntimeException(
                        "Excel file not found: " + filePath
                );
            }

            try (Workbook workbook =
                         new XSSFWorkbook(input)) {

                Sheet sheet = workbook.getSheet(sheetName);

                if (sheet == null) {
                    throw new RuntimeException(
                            "Sheet not found: " + sheetName
                    );
                }

                int rowCount = sheet.getLastRowNum();

                int columnCount =
                        sheet.getRow(0).getLastCellNum();

                Object[][] data =
                        new Object[rowCount][columnCount];

                DataFormatter formatter =
                        new DataFormatter();

                for (int i = 1; i <= rowCount; i++) {

                    Row row = sheet.getRow(i);

                    for (int j = 0; j < columnCount; j++) {

                        Cell cell = row == null
                                ? null
                                : row.getCell(j);

                        data[i - 1][j] =
                                formatter.formatCellValue(cell);
                    }
                }

                return data;
            }

        } catch (Exception e) {

            throw new RuntimeException(
                    "Cannot read Excel file: " + filePath, e
            );
        }
    }
}
