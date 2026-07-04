package tests;


import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import pages.ConfirmationPage;
import pages.HomePage;
import pages.PurchasePage;
import pages.ReservePage;
import utils.BaseFunction;

public class FlightBookingTest extends BaseFunction {

	HomePage hp;
	ReservePage rs;
	PurchasePage pc;
	ConfirmationPage cp;
	@Test(priority = 1, groups = "smoke")
	public void TC_01() {
		hp = new HomePage(driver);
		hp.verifyHomePage();

	}

	@Test(priority = 2, groups = "functional")
	public void TC_02() {
		hp = new HomePage(driver);
		hp.searchFlight("Boston", "New York");
	}
	
	@Test(priority = 3, groups = "functional")
	public void TC_03() throws InterruptedException {
		rs = new ReservePage(driver);
		rs.selectFlight();
		Thread.sleep(2000);

	}
	
	@Test(priority = 4, dataProvider="supplydata",dependsOnMethods = {"TC_03"},groups = "Data-driven")
	public void TC_04(String fn, String add, String cy, String st, String zc,
			String card, String cnum, String cm, String cyear, String cn) throws InterruptedException {

	    pc = new PurchasePage(driver);
	    pc.fillPassengerDetails(fn, add, cy, st, zc, card, cnum, cm, cyear, cn);
	  pc.clickPurchase1();
	  
	   Thread.sleep(2000);
	   driver.navigate().back();
	   
	   
	   
	   driver.navigate().refresh();
	   Thread.sleep(2000);
	
	}
	
	
	
	@DataProvider
	public Object[][] supplydata() {
		return new Object[][] {
				{"Haritharani","Chennai Street 1","Chennai","TamilNadu","624587","Visa","548679426842","05","2030","Haritharani Vadivel"},
				{"Sathish","Bangalore Street 2","Bangalore","Karnataka","512369","American Express","1234567890123456","10","2050","Sathish Vengatraman"},
				{"Priya","Salem Streel 1","Salem","TamilNadu","684522","Diner's Club","9876543210987654","09","2040","Priya Vengatajalam"}				
		
		};
	}
	
		@Test(priority=5,groups = "confirm")
	public void TC_05() {
	
		cp = new ConfirmationPage(driver);
		
		cp.gettitle();
		
		cp.conformmessage();
		
	}

}

