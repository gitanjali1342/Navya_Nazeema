//webDriver + testNG
package testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestNG_WebDriver {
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
	public void tc001() throws InterruptedException {
		driver.navigate().to("https://ctcorphyd.com/SureshIT/login.php");

		driver.findElement(By.name("txtUserName")).sendKeys("sureshit"); 
		Thread.sleep(3000);
		System.out.println("Enter Username");

		driver.findElement(By.name("txtPassword")).sendKeys("sureshit"); 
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
