package testScripts;

import org.apache.log4j.xml.DOMConfigurator;
import org.testng.annotations.Test;

import com.HRMS.lib.General;

public class TC001 {
	@Test
	public void tc001() throws InterruptedException {
	//public static void main(String[] args) throws InterruptedException {
		DOMConfigurator.configure("logger1.xml");
		//Test Steps
		General obj = new General();
		obj.openApp();
		obj.login();
		obj.logOut();
		obj.closeApp();
	}

}
