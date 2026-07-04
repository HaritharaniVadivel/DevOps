package TestNG;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class D_14_1_AssertionInTestNG {

	@Test
	public void teasA() {
		
//		System.out.println("test1");
//		Assert.assertTrue(2>=2);		//Pass the testcase
//		System.out.println("test2");
//		System.out.println("test3");
//		System.out.println("test4");
//		Assert.assertEquals("Haritharani", "haritharani");//Fail the testcase
//		System.out.println("test5");
//		System.out.println("test6");
		
		SoftAssert softassert = new SoftAssert();
		System.out.println("test1");
		System.out.println("test2");
		softassert.assertEquals("helan", "Helan");
		System.out.println("test3");
		System.out.println("test4");
		softassert.assertTrue(4<2);	//fail
		System.out.println("test5");
		
		softassert.assertAll();
	}
}
