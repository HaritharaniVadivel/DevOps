package Revisions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class Basefunction {

	public static WebDriver driver = null;
	public static void lunchBrowser(String BrowserName){
		
		if (BrowserName.equals("Chrome")) {
			 driver = new ChromeDriver();
		}
		else if(BrowserName.equals("Firefox")) {
			driver = new FirefoxDriver();
		}
		else if(BrowserName.equals("Edge")) {
			driver = new EdgeDriver();
		}
		else if(BrowserName.equals("Safari")) {
			driver = new SafariDriver();
		}
		
		driver.manage().window().maximize();
	}
	public static void lunchUrl(String url) {
		driver.get(url);
	}
	
	public static void sleep() {
		try {
			Thread.sleep(4000);
		}
		catch(Exception e) {
			e.getMessage();
		}
	}
	public static void quite() {
		driver.quit();
	}
		public static void close() {
			driver.close();
		}
	}
