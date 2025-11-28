package genericUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	private static final String sheetname = null;
	private IOException ioException;
	/**
	 * This is the generic method to fetch SingleCell data from ExcelFile
	 * @param sheetname
	 * @param rowIndex
	 * @param cellIndex
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	
	public String getSingleCellDateFromExcel(String sheetname,int rowIndex,int cellIndex) throws EncryptedDocumentException, IOException{
		
		FileInputStream fis =new FileInputStream(IPathUtility.excelPath);
		Workbook wb=WorkbookFactory.create(fis);
		Cell c=wb.getSheet(sheetname).getRow(rowIndex).getCell(cellIndex);
		DataFormatter df=new DataFormatter();
		String value=df.formatCellValue(c);
		return value;
	}
	/**
	 * 	 * This is the generic method to fetch Multipledata from ExcelFile

	 * @param sheetname
	 * @param startRowNum
	 * @param startCellNum
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public ArrayList<String> getMultipleDataFromExcel(String sheetname,int startRowNum,int startCellNum) throws EncryptedDocumentException, IOException
	{
	FileInputStream fis=new FileInputStream(IPathUtility.excelPath);
	Workbook wb=WorkbookFactory.create(fis);
	Sheet sh=wb.getSheet(sheetname);
	int lastRowNum=sh.getLastRowNum();
	DataFormatter df=new DataFormatter();
	ArrayList<String>a=new ArrayList<String>();
	for(int i=startRowNum;i<=lastRowNum;i++) {
		
		Row r=sh.getRow(i);
		int lastCellNum = r.getLastCellNum();
		
		for(int j=startCellNum;j<=lastCellNum;j++) {
			
			Cell c= r.getCell(j);
			String value= df.formatCellValue(c);
			a.add(value);
		}
	
	}
	return a;
	
	
}
	/**
	 * 	 * This is the generic method to Write Date to ExcelFile

	 * @param sheetname
	 * @param rowIndex
	 * @param cellIndex
	 * @param cellValue
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public void writeDateToExcel(String sheetname,int rowIndex,int cellIndex,String cellValue) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis=new FileInputStream(IPathUtility.excelPath);
		Workbook wb=WorkbookFactory.create(fis);
		Cell c=wb.getSheet(sheetname).createRow(rowIndex).createCell(cellIndex);
		c.setCellValue(cellValue);
		FileOutputStream fos=new FileOutputStream("C:\\Users\\Prem Abede\\OneDrive\\Documents\\TestData.xlsx");
		wb.write(fos);
	}
	
	
	}
