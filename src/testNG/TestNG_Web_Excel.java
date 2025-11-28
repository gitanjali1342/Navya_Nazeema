//Excel + Webdriver +TestNG
package testNG;

import java.io.FileInputStream;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;

public class TestNG_Web_Excel {
	WebDriver driver;
	@BeforeClass
	public void startup() {
		driver = new ChromeDriver();
	}
	@AfterClass
	public void teardown() {
		driver.quit();
	}
	@Test
	public void tc001() throws BiffException, IOException, InterruptedException {
		FileInputStream file = new FileInputStream("C:\\Users\\shaik\\Desktop\\anjali\\Online_Downloads\\TestNG_Excel.xls");
	    Workbook wb = Workbook.getWorkbook(file);
	    Sheet st = wb.getSheet(0);
	    String username = st.getCell(0, 1).getContents();
	    String password = st.getCell(1, 1).getContents();
	    Reporter.log(username);
	    Reporter.log(password);
	    driver.navigate().to("https://ctcorphyd.com/SureshIT/login.php");

		driver.findElement(By.name("txtUserName")).sendKeys(username); 
		Thread.sleep(3000);
		System.out.println("Enter Username");

		driver.findElement(By.name("txtPassword")).sendKeys(password); 
		Thread.sleep(3000);
		System.out.println("Enter Password");

		driver.findElement(By.name("Submit")).click();
		Thread.sleep(3000);
		System.out.println("Login completed");
		driver.findElement(By.linkText("Logout")).click();
		Thread.sleep(3000);
		System.out.println("Logout complted");

		
		
	}

}
