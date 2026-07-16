package DataDrivernTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WritingDataBackToExcel {

	public static void main(String[] args) throws InterruptedException, IOException
	{
		// TODO Auto-generated method stub
		
		FileInputStream fis= new FileInputStream("C:\\Users\\Ananya\\Downloads\\login.xlsx");
		Workbook wb= WorkbookFactory.create(fis);
		//setting data by creating cell 
		wb.getSheet("Sheet1").getRow(0).createCell(3).setCellValue("confirm pwd ");	
		wb.getSheet("Sheet1").getRow(1).createCell(3).setCellValue("aryan@2003");	
		
		
		int noOfRowsFilledWithData = wb.getSheet("Sheet1").getPhysicalNumberOfRows();
		System.out.println(noOfRowsFilledWithData);
		
		int f=wb.getSheet("Sheet1").getFirstRowNum();
		System.out.println(f);
		
		int l=wb.getSheet("Sheet1").getLastRowNum();
		System.out.println(l);
		
		FileOutputStream fos= new FileOutputStream("C:\\Users\\Ananya\\Downloads\\login.xlsx");
		wb.write(fos);
	
	}
	

}
