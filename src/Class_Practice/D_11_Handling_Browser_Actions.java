package Class_Practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class D_11_Handling_Browser_Actions {

	//GoBack, GoForward,Refresh method available in Navigator interface 
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://google.co.in");
		String googleTitle = driver.getTitle();
		System.out.println("Title 1:"+googleTitle);
		
		driver.navigate().to("https://facebook.com");	// this method also lunch the URL
		String facebookTitle = driver.getTitle();
		System.out.println("Title 2:"+facebookTitle);
	
		driver.navigate().back(); 	//Simulateback button on browser
		String gTitle = driver.getTitle();
		System.out.println("Title 3:"+gTitle);
	
		driver.navigate().forward();
		String fbTitle = driver.getTitle();
		System.out.println("Title 4:"+fbTitle);
		
		Thread.sleep(2000);
		driver.navigate().refresh();
		
		driver.close();
	
	
	}
}
