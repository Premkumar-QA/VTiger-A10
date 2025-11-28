package pratice;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

import genericUtility.ExcelUtility;

public class EnteringDateToExeclFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
//		FileInputStream fis =new FileInputStream("C:\\Users\\Prem Abede\\OneDrive\\Documents\\TestData.xlsx");
//		Workbook wb=WorkbookFactory.create(fis);
//		Cell c=wb.getSheet("Fruits").getRow(3).createCell(0);
//		c.setCellValue("lemon");
//		FileOutputStream fos=new FileOutputStream("C:\\Users\\Prem Abede\\OneDrive\\Documents\\TestData.xlsx");
//		wb.write(fos);
		ExcelUtility eUtil=new ExcelUtility();
		eUtil.writeDateToExcel("Sports", 2, 1, "Kabaddi");
	}

}
