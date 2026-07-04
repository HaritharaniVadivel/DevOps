package TestNG;

import org.testng.annotations.Test;

public class D_12_1_FirstScript {

	@Test(priority=1, groups="smoke")
	public void testA() {
		System.out.println("Test A");
	}
	
	@Test(priority=2, groups="smoke")
	public void testB() {
		System.out.println("Test B");
	}

	@Test(priority=3, groups="Regression")
	public void testC() {
		System.out.println("Test C");
	}
	
	@Test(priority=4, groups="login")
	public void testD() {
		System.out.println("Test C");
	}
	@Test(priority=5, groups="Regression")
	public void testE() {
		System.out.println("Test C");
	}
}
