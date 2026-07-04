package TestNG;

import org.testng.SkipException;
import org.testng.annotations.Test;

public class D_12_2_Using_Priority {

	boolean flag = true;
	@Test(priority=1)
	public void lunchBrowser() {
		
		if(flag) {
			throw new SkipException("Skipping The TestCase.........");
		}
		System.out.println("To Lunch Browser");
	}

	@Test(priority=2)
	public void lunchURL() {
		System.out.println("To Lunch URL");
	}

	@Test(priority=3)
	public void login() {
		System.out.println("Login The Page");
	}

	@Test (priority=4)
	public void exist() {
		System.out.println("Exist The Browser");
	}
}

