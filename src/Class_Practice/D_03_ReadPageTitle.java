package Class_Practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class D_03_ReadPageTitle {
	
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("http://www.facebook.com");
		
		 String gettitle = driver.getTitle();
		 String geturl = driver.getCurrentUrl();
		 System.out.println("Get Page Title:"+gettitle);
		 System.out.println("Get CurrentURL:"+geturl);
		 
		 if(gettitle.equals("Facebook")) {
			 System.out.println("TestCase Is Pass");
		 }else
		 {
			 System.out.println("TestCase Is Fail");
		 }
		 
		 driver.close();
	}

}
