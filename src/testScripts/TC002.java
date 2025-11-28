package testScripts;

import org.apache.log4j.xml.DOMConfigurator;
import org.testng.annotations.Test;

import com.HRMS.lib.General;

public class TC002 {
	@Test
	public void tc002() throws InterruptedException {
		DOMConfigurator.configure("logger1.xml");
		General obj = new General();
		obj.openApp();
		obj.login();
		obj.enter_frame();
		obj.addnewEMP();
		obj.exit_frame();
		obj.logOut();
		obj.closeApp();
		
	}

}
