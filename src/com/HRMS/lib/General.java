package com.HRMS.lib;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;

import com.HRMS.utility.Log;

public class General extends Global{
	//STD Rule:To provide reusable functions/methods for Whole Application
	public void openApp() {
		
		driver = new ChromeDriver();
		driver.navigate().to(url);
		System.out.println("App opend");
		Reporter.log("App opend");
		Log.info("App opend");
		
	}
	public void closeApp() {
		driver.quit();
		System.out.println("App Closed");
		Reporter.log("App Closed");
		Log.info("App Closed");
	}
	public void login() throws InterruptedException {
		driver.findElement(By.name(txt_loginName)).sendKeys(username);Thread.sleep(2000);
		driver.findElement(By.name(txt_password)).sendKeys(password);
		driver.findElement(By.name(btn_login)).click();
		System.out.println("Login completed");
		Reporter.log("Login completed");
		Log.info("Login completed");
	}
	public void logOut() {
		driver.findElement(By.linkText(link_logout)).click();
		System.out.println("Logout completed");
		Reporter.log("Logout completed");
		Log.info("Logout completed");
	}
	public void enter_frame() {
		driver.switchTo().frame(frame_empinfo);
		System.out.println("Enter into frame");
		Reporter.log("Enter into frame");
		Log.info("Enter into frame");
		
	}
	public void exit_frame() {
		driver.switchTo().defaultContent();
		System.out.println("Exit into frame");
		Reporter.log("Exit into frame");
		Log.info("Exit into frame");
	}
	public void addnewEMP() {
		driver.findElement(By.xpath(btn_add)).click();
		driver.findElement(By.name(txt_efirstname)).sendKeys(efn);
		driver.findElement(By.name(txt_elastname)).sendKeys(eln);
		driver.findElement(By.id(btn_save)).click();
		System.out.println("Add emp completed");
		Reporter.log("Add emp completed");
		Log.info("Add emp completed");
	}

}
