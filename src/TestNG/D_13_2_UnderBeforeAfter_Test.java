package TestNG;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class D_13_2_UnderBeforeAfter_Test {

	@BeforeTest
	public void lunchBrowser() {
		System.out.println("Open Browser");
		System.out.println("*******************************************");
	}

	@AfterTest
	public void exist() {
		System.out.println("Quit Browser");
	}
	
	@Test(priority=1)
	public void openfacebook() {
		System.out.println("Lunch FaceBook URl");
		System.out.println("Fetch The Details");
		
		System.out.println("*********************************************");
	}
	
	@Test(priority=2)
	public void openmeesho() {
		System.out.println("lunch Meesho URl");
		System.out.println("Fetch The Details");
		
		
	System.out.println("**********************************************");
	}
	
	@Test(priority=3)
	public void opengoogle() {
		System.out.println("Lunch Google URL");
		System.out.println("Fetch The Details");
		
		System.out.println("*************************************************");
	}
}
