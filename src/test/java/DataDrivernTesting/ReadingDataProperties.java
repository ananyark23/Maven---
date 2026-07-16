package DataDrivernTesting;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReadingDataProperties 
{
		public static void main(String[] args) throws InterruptedException, IOException
		{
			// TODO Auto-generated method stub
			FileInputStream fis= new FileInputStream("C:\\Users\\Ananya\\Downloads\\DemoWebShop.properties");
			Properties p=new Properties();
			p.load(fis);
			String url=p.getProperty("URL");
			String product= p.getProperty("ProductName");
			String fname = p.getProperty("firstname");
			String lname =p.getProperty("lastname");
			String email=p.getProperty("email");
			String pwd= p.getProperty("pwd");
			
			System.out.println(url);
			System.out.println(product);
			System.out.println(fname);
			System.out.println(lname);
			System.out.println(email);

			WebDriver driver=new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.manage().window().maximize();
			driver.get(url);
			
			driver.findElement(By.xpath("//a[@class='ico-register']")).click();
			driver.findElement(By.xpath("//label[text()='Female']")).click();
			driver.findElement(By.id("FirstName")).sendKeys(fname,Keys.TAB,lname,Keys.TAB,email,Keys.TAB,pwd,Keys.TAB,pwd,Keys.ENTER);
			
//			driver.findElement(By.id("LastName")).sendKeys(lname);
//			driver.findElement(By.id("Email")).sendKeys(email);
//			driver.findElement(By.id("Password")).sendKeys(pwd);
//			driver.findElement(By.id("ConfirmPassword")).sendKeys(pwd,Keys.ENTER);
//			
			//driver.findElement(By.className("button-1 register-continue-button")).click();
			Thread.sleep(2000);
			driver.findElement(By.linkText("Log out")).click();
			Thread.sleep(2000);
			//login 
			driver.findElement(By.xpath("//a[text()='Log in']")).click();
			driver.findElement(By.id("Email")).sendKeys(email,Keys.TAB,pwd);
			
//			driver.findElement(By.id("Password")).sendKeys(pwd);
			
			driver.findElement(By.id("RememberMe")).click();
			driver.findElement(By.xpath("//input[@class='button-1 login-button']")).click();
			
			driver.findElement(By.id("small-searchterms")).sendKeys(product , Keys.ENTER);
			
		}

	}


