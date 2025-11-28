package testNG;

import org.testng.annotations.Test;

public class Times_Out {
	@Test(timeOut = 4)
	public void login() {
		  System.out.println("Login completed");
	  }
	   @Test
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
