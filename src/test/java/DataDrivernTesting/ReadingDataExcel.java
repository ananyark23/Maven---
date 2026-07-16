package DataDrivernTesting;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReadingDataExcel 

{
	public static void main(String[] args)  throws InterruptedException, IOException
	{
			// TODO Auto-generated method stub
			
			FileInputStream fis= new FileInputStream("C:\\Users\\Ananya\\Downloads\\login.xlsx");
			Workbook wb= WorkbookFactory.create(fis);
			
			Sheet s=wb.getSheet("Sheet1");
			Row r= s.getRow(1);
			//printing all data values from Excel
			for(int i=0;i<3;i++) 
			{
				 String data=r.getCell(i).toString();
				 System.out.println(data);
				 
			}
			
//			String url=c.toString();
			
			//Method chaining
			String url= wb.getSheet("Sheet1").getRow(1).getCell(0).toString();
			String email= wb.getSheet("Sheet1").getRow(1).getCell(1).toString();	
			String pwd= wb.getSheet("Sheet1").getRow(1).getCell(2).toString();
			
			
			WebDriver driver=new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.manage().window().maximize();
			driver.get(url);
			//login 
			driver.findElement(By.xpath("//a[text()='Log in']")).click();
			driver.findElement(By.id("Email")).sendKeys(email,Keys.TAB,pwd);

			driver.findElement(By.id("RememberMe")).click();
			driver.findElement(By.xpath("//input[@class='button-1 login-button']")).click();
			
		
		
		}
		

	}


