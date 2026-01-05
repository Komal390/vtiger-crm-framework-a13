package generic_utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtilityKomal {

	Properties properties;
	
	Sheet sheet;
	
	public FileUtilityKomal() throws IOException {
		FileInputStream fis = new FileInputStream("./src/test/resources/commondata.properties");
		properties = new Properties();
		properties.load(fis);
		
		FileInputStream fis2 = new FileInputStream("./src/test/resources/testScriptPractiseData.xlsx");
		Workbook wb = WorkbookFactory.create(fis2);
		String sheetName = getProperty("sheet");
		sheet = wb.getSheet(sheetName);
	}
	
	public String getProperty(String key) {
		return properties.getProperty(key);
	}
	
	public String getDataFromExcelFile(int rowNum,int cellNum) throws IOException {
	   String value = sheet.getRow(rowNum).getCell(cellNum).getStringCellValue();
	   return value;
	}
}
