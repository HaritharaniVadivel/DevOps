package Class_Assignment;

import org.openqa.selenium.By;

import Class_Practice.BaseFunctions;

public class A_05_Absolurte_Relative_Xpath extends BaseFunctions {
	
		public static void main(String[] args) {
			
			lunchBrowser("Chrome");
			lunchURL("https://www.facebook.com/");
			
		//UserName Using Relative Xpath
			driver.findElement(By.xpath("//form[@id='login_form']/div/div[1]/div/div[1]/div/div/div/input")).sendKeys("sathishhari26@gmail.com");
		//PassWord Using Relative Xpath
			driver.findElement(By.xpath("//form[@id='login_form']/div/div[1]/div/div[2]/div/div/div[1]/input")).sendKeys("Sathish@123");
		//Login Button Using Relative Xpath
			driver.findElement(By.xpath("//form[@id='login_form']/div/div/div/div[3]/div/div/div/div[1]/div/span/span")).click();
										  //form[@id='login_form']/div/div[1]/div/div[3]/div/div/div/div[1]/div/span/span
		//Fetching Error Message In Login Page
			String emesg = driver.findElement(By.xpath("//form[@id='login_form']/div/div[1]/div/div[1]/div/div[2]/div/div[2]/span/span")).getText();
			System.out.println("Error Message:"+emesg);
		
		sleep();
		driver.close();
			
		}
}
