package demoExample;

import org.testng.annotations.Test;

public class FirstClass {
	

	@Test(priority=1)
	void openapp() {
		System.out.println("Opening the application");
	}
	
	@Test(priority=2)
	void login() {
		System.out.println("Login to the application");
	}
	
	@Test(priority=3)
	void logout() {
		System.out.println("Logout from application");
	}
	

	@Test(priority=3)
	void logoutall() {
		System.out.println("Logout from application");
	}
	

}
