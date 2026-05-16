package com.Selenium_Grid;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParallelTest {
  @Test
  @Parameters({"bname"})
  public void testParallelExecution(String bname) throws MalformedURLException, URISyntaxException, InterruptedException {
	  
	  
	  WebDriver driver = null;
	  if(bname.equals("chrome")) {
		  ChromeOptions option = new ChromeOptions();
		  driver = new RemoteWebDriver(new URI("http://localhost:4444").toURL(),option);
		  }
	  else if(bname.equals("edge")){
		  EdgeOptions option = new EdgeOptions();
		  driver = new RemoteWebDriver(new URI("http://localhost:4444").toURL(),option);
	  }
	  else if(bname.equals("firefox")){
		  FirefoxOptions option = new FirefoxOptions();
		  driver = new RemoteWebDriver(new URI("http://localhost:4444").toURL(),option);
	  }
	  System.out.println("******* Driver Session Started ***************");
	  Thread.sleep(10000);
	  driver.get("https://www.amazon.com/");
	  Thread.sleep(30000);
	  System.out.println("Get The Title Page: "+driver.getTitle());
	  driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Kurtis");
	  driver.findElement(By.id("twotabsearchtextbox")).sendKeys(Keys.ENTER);
	  Thread.sleep(30000);
	  System.out.println("After Search Get Title Page: "+driver.getTitle());
	  Thread.sleep(30000);
	  driver.quit();
	  System.out.println("********************* Driver Session Closed ****************************");

  }
}
