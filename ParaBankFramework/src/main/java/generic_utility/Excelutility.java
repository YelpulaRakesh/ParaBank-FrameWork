package generic_utility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

 
public class Excelutility {
public String  getData(String Sheet1,int Row,int cell) throws EncryptedDocumentException, IOException {
	FileInputStream fis=new FileInputStream("./ExcelFile/Book1.xlsx");
	 Workbook Wb = WorkbookFactory.create(fis);
    Sheet sh=Wb.getSheet(Sheet1);
    String data=sh.getRow(Row).getCell(cell).getStringCellValue();
	return data;
	
}
}
