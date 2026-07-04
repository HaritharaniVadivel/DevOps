package tests;

import org.testng.annotations.Test;

import pages.CartPage;
import pages.CheckoutPage;
import utils.BaseTest;

public class AddToCartTest extends BaseTest{

	CartPage cp;
	@Test(priority=1)
    public void AddItems() throws InterruptedException {
    	cp = new CartPage(driver);
//    	cp.AddToCart();
//    	cp.VerifyItem();
    	
    	cp.addItemsToCart();
    	cp.RemoveItem();
    	
    }
	
	@Test(priority=2,dependsOnMethods= {"AddItems"})
	  public void CheckOut() {
	  	CheckoutPage ckp = new CheckoutPage(driver);
	  	ckp.chechout("Harithrani", "Sathish", "Street-1,Chennai","TamilNadu", "657432");
	  	ckp.GetMessage();
	  }

	
}
