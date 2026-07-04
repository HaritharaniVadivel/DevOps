package Class_Practice;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class BaseFunctions {

	public static WebDriver driver = null;
	public static void lunchBrowser(String Browsername) {
		
		if(Browsername.equals("Chrome")) {
			driver = new ChromeDriver();
		}
		else if(Browsername.equals("Firefox")) {
			driver= new FirefoxDriver(); 
		}
		else if (Browsername.equals("Safari")) {
			driver = new SafariDriver();
		}
		else if(Browsername.equals("Edge")) {
			driver = new EdgeDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	public static void lunchURL(String url) {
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
	
	
	
	
}
