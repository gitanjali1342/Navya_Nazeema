package testNG;

import org.testng.annotations.Test;

public class Invacation_Count {
	@Test
	public void login() {
		  System.out.println("Login completed");
	  }
	   @Test(invocationCount = 4)
	  public void addemp() {
		  System.out.println("add new emp");
	  }
	   @Test
	   public void logout() {
	 	  System.out.println("Logout completed");
	 }

	  @Test
	  public void deleEMP() {
		  System.out.println("delete emp");
	  }


}
