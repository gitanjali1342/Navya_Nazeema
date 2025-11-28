//Webdriver + TestNG + TestSuite
package com.HRMS.lib;

import org.openqa.selenium.WebDriver;

public class Global {
	//STD Rule:To provide TestData & Objects Whole Application
	
	public WebDriver driver;
	
	//----TestData
	public String url      = "https://ctcorphyd.com/SureshIT/login.php";
	public String username =  "sureshit";
	public String password =  "sureshit";
	public String efn      =  "Nazeema";
	public String eln      =  "Navya";
	
	//---Objets/elements
	public String txt_loginName = "txtUserName";
	public String txt_password  = "txtPassword";
	public String btn_login     = "Submit";
	public String link_logout   = "Logout";
	public String frame_empinfo = "rightMenu";
	public String btn_add        = "//input[@value='Add']";
	public String txt_efirstname = "txtEmpFirstName";
	public String txt_elastname  = "txtEmpLastName";
	public String btn_save       = "btnEdit";
	
}
