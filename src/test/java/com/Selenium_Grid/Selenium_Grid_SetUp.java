package com.Selenium_Grid;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class Selenium_Grid_SetUp {
  @Test
  public void TestSetUp() throws MalformedURLException, URISyntaxException, InterruptedException {

	  //Create Customized Browser Session
	  ChromeOptions cap = new ChromeOptions();
	  
	  //To Set Server Address
	  URL url = new URI("http://localhost:4444").toURL();
  
	  //To Start The Session On Remote Browser
	  WebDriver driver = new RemoteWebDriver(url,cap);
	  System.out.println("********************* Remote Browser Session Created *************************");
	  Thread.sleep(30000);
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
