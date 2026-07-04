package TestNG;

import org.testng.SkipException;
import org.testng.annotations.Test;

public class D_13_1_MobileScenario {

	boolean flag = true;
	@Test(priority=1)
	public void searchmobile() {
		if(flag) {
			throw new SkipException("Skipping The TestCase...........");
		}
		System.out.println("To Search Mobile In Eccomerce");
	}

	@Test(priority=2, dependsOnMethods={"searchmobile"})
	public void addtocard() {
		System.out.println("To Add the mobile ");
	}

	@Test(priority=3, dependsOnMethods={"searchmobile" , "addtocard"})
	public void checkout() {
		System.out.println("CheckOut The Product");
	}

}
