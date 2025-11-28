package pratice;

import java.io.IOException;
import java.util.ArrayList;

import org.apache.poi.EncryptedDocumentException;

import genericUtility.ExcelUtility;

public class FetchingDateFromExeclFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
//		FileInputStream fis=new FileInputStream("C:\\Users\\Prem Abede\\OneDrive\\Documents\\TestData.xlsx");
//		Workbook wb=WorkbookFactory.create(fis);
//		Sheet sh=wb.getSheet("Fruits");
////		Row r=sh.getRow(4);
////		Cell c=r.getCell(0);
////		String value=c.getStringCellValue();
////		System.out.println(value);
////		String value=wb.getSheet("Animal").getRow(4).getCell(0).getStringCellValue();
////	System.out.println(value);
//		
////		ExcelUtility eUtill=new ExcelUtility();
////		String value=eUtill.getSingleCellDateFromExcel("Animal", 0, 0);
////		System.out.println(value);
//		int lastRowNum=sh.getLastRowNum();
//		DataFormatter df=new DataFormatter();
//		for(int i=0;i<=lastRowNum;i++) {
//			
//			Row r=sh.getRow(i);
//			int lastCellNum = r.getLastCellNum();
//			
//			for(int j=0;j<=lastCellNum;j++) {
//				
//				Cell c= r.getCell(j);
//				String value= df.formatCellValue(c);
//				System.out.print(value+" ");
//			}
//			System.out.println();
//		
//		}
//	}
		
		ExcelUtility eUtil=new ExcelUtility();
		ArrayList<String>allData=eUtil.getMultipleDataFromExcel("Fruits", 1, 0);
		System.out.println(allData);
		
		
	}
}
