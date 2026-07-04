package TestNG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class D_13_3_UnderBeforeAfter_Methods {

	@BeforeMethod
	public void lunchBrowser() {
		System.out.println("Open The Browser");
		
		System.out.println("********************************************");
	}
	
	@AfterMethod
	public void exist() {
		System.out.println("Close Browser");
	}
	
	@Test(priority=1)
	public void openfacebbok() {
		System.out.println("Open FaceBook URl");
		System.out.println("********************************************");
	}
	
	@Test(priority=2)
	public void opengoogle() {
		System.out.println("Open Google URL");
		System.out.println("********************************************");
	}
	
	@Test(priority=3)
	public void  openmeesho() {
		System.out.println("Open Meesho URL");
		System.out.println("************************************************");
	}
}
