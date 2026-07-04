package LMS_Assignment;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class A_5_Screenshot {

	  public static void main(String[] args) throws Exception {

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.google.com");
	        

	        File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	        File dest = new File("C:\\Users\\sathi\\OneDrive\\Pictures\\Selenium Sceernshot.jpg");

	      FileHandler.copy(src, dest);

	        driver.quit();
	    }
	}
	
	

