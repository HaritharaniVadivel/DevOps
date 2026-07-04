package TestNG;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Class_Practice.BaseFunctions;

public class D_13_5_LoginForm_Dataprovider extends BaseFunctions{

	
	@Test(dataProvider = "supplydata")
	public void loginwithdatas(Object username , Object password) {
		lunchBrowser("Chrome");
		lunchURL("https://practicetestautomation.com/practice-test-login/");
		driver.findElement(By.id("username")).sendKeys(String.valueOf(username));
		driver.findElement(By.id("password")).sendKeys(String.valueOf(password));
		driver.findElement(By.id("submit")).click();
		sleep();
		String message = driver.findElement(By.xpath("//div[@id='loop-container']/div/article/div[2]/p[1]/strong"))
				.getText();
		System.out.println("GetMessage:"+message);
		driver.findElement(By.xpath("//div[@class='wp-block-group']/div/div/a")).click();
		
		
		
	}
	
	@DataProvider
	public Object[][] supplydata() {
		Object[][] data = new Object[4][2];  	 
		
		//Row 1
		data[0][0]="student";
		data[0][1]="password123";
		
		//Row 2
		data[1][0]="student";
		data[1][1]="password123";
	
		//Row 3
		data[2][0]="student";
		data[2][1]="password123";
	
		//Row 4
		data[3][0]="student";
		data[3][1]="password123";
		
		return data;
	}
}
