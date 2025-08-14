package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;

public class Readxlsxdata {
	public static List<String> firstNames;

	@DataProvider(name = "creationOfEmployeeDetails")
	public String[][] getdata(Method m) throws EncryptedDocumentException, IOException {
		String excelsheetname = m.getName();
		System.out.println(excelsheetname + " sheet name of excel");
		File f = new File(System.getProperty("user.dir") + "\\src\\test\\resources\\exceldata\\employee details.xlsx");
		FileInputStream fis = new FileInputStream(f);
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sheet_Name = wb.getSheet(excelsheetname);

		int totalRows = sheet_Name.getLastRowNum();
		System.out.println(totalRows + "totalrows present");
		Row rowcells = sheet_Name.getRow(0);
		int totalColumns = rowcells.getLastCellNum();
		System.out.println(totalColumns + " total columns present");

		DataFormatter format = new DataFormatter();
		String[][] testData = new String[totalRows][totalColumns];
		for (int i = 1; i <= totalRows; i++) {
			for (int j = 0; j < totalColumns; j++) {

				testData[i - 1][j] = format.formatCellValue(sheet_Name.getRow(i).getCell(j));
				System.out.println(testData[i - 1][j]);

			}
		}
		firstNames = new ArrayList<>();
		for (int r = 0; r < totalRows; r++) {
			firstNames.add(testData[r][0]);

		}
		System.out.println(firstNames);
		return testData;

	}

}
