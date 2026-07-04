package tests;


import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utils.ExtentReportListener;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductPage;
import utils.BaseTest;
@Listeners(ExtentReportListener.class)


public class LoginTest extends BaseTest {

	LoginPage lp;
	ProductPage pp;
	CartPage cp;
	
	@Test(priority=1)
    public void testLogin() throws InterruptedException {
		lp = new LoginPage(driver);        
        lp.login();
        Thread.sleep(2000);
     }
    
   @Test(priority=2)
    public void ProductValidation() throws InterruptedException {
  	  pp = new ProductPage(driver);
  	  pp.filterclick();
  	  Thread.sleep(2000);
  	  pp.productlist();
  	}

    @Test(priority=3)
    public void AddItems() throws InterruptedException {
    	cp = new CartPage(driver);    	
    	cp.addItemsToCart();
    	cp.RemoveItem();
    }
    
   @Test(priority=4,dependsOnMethods = {"AddItems"})
    public void CheckOut() {
    	CheckoutPage ckp = new CheckoutPage(driver);
    	ckp.chechout("Harithrani", "Sathish", "Street-1,Chennai","TamilNadu", "657432");
    	ckp.GetMessage();
    }
}