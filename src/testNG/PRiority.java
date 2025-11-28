package testNG;

import org.testng.annotations.Test;

public class PRiority {
	  @Test(priority = 1)
	public void login() {
		  System.out.println("Login completed");
	  }
	   @Test(priority = 2)
	  public void addemp() {
		  System.out.println("add new emp");
	  }
	   @Test(priority = 4)
	   public void logout() {
	 	  System.out.println("Logout completed");
	 }

	  @Test(priority = 3)
	  public void deleEMP() {
		  System.out.println("delete emp");
	  }


}
