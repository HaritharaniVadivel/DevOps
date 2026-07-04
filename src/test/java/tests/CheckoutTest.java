package tests;

import org.testng.annotations.Test;

import pages.CheckoutPage;
import utils.BaseTest;

public class CheckoutTest extends BaseTest{
  @Test
  public void CheckOut() {
  	CheckoutPage ckp = new CheckoutPage(driver);
  	ckp.chechout("Harithrani", "Sathish", "Street-1,Chennai","TamilNadu", "657432");
  	ckp.GetMessage();
  }
}
