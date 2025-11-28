package testNG;

import org.testng.annotations.Test;

public class Depends_OnMethod {
	@Test
	public void login() {
		  System.out.println("Login completed");
	  }
	   @Test(dependsOnMethods = {"login"})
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
