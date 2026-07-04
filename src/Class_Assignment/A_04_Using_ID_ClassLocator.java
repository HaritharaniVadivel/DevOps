package Class_Assignment;

import org.openqa.selenium.By;

import Class_Practice.BaseFunctions;

public class A_04_Using_ID_ClassLocator extends BaseFunctions{
	
	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://www.echotrak.com/Login.aspx?ReturnUrl=%2f");
	/* //UserName Using ID And Class Locator
		driver.findElement(By.cssSelector("input[id='txtCustomerID'][class='form-control']")).sendKeys("haritharaniv2026@gmail.com");
	//PassWord Using ID And Class Locator
		driver.findElement(By.cssSelector("input[id='txtPassword'][class='form-control']")).sendKeys("Hari@123");
	//Login Button Using ID And Class Locator
		driver.findElement(By.cssSelector("input[id='Butsub'][class='btn btn-lg btn-block btn-primary']")).click();
	//Fetching Error Message In Login Page
		String emesg = driver.findElement(By.xpath("//form[@id='Form2']/fieldset/div/span")).getText();
		System.out.println("Error Messgae:"+emesg); */
		
/*	//UserName Using Dot(.) and Class(#) Locator
		driver.findElement(By.cssSelector("#txtCustomerID.form-control")).sendKeys("haritharaniv2026@gmail.com");
	//PassWord Using Dot(.) and Class(#) Locator
		driver.findElement(By.cssSelector("#txtPassword.form-control")).sendKeys("Hari@123");
	//Login Button Using Dot(.) and Class(#) Locator
		driver.findElement(By.cssSelector("#Butsub.btn.btn-lg.btn-block.btn-primary")).click();
	//Fetching Error Message In Login Page
		String emesg = driver.findElement(By.xpath("//form[@id='Form2']/fieldset/div/span")).getText();
		System.out.println("Error Messgae:"+emesg); 	*/
		
/*	//UserName Using Single CSS Locator
		driver.findElement(By.cssSelector("input[placeholder='Username']")).sendKeys("haritharaniv2026@gmail.com");
	//PassWord Using Single CSS Locator
		driver.findElement(By.cssSelector("input[placeholder='Password']")).sendKeys("Hari@123");
	//Login Button Using Single CSS Locator
		driver.findElement(By.cssSelector("input[type='submit']")).click();
	//Fetching Error Message In Login Page
		String emesg = driver.findElement(By.xpath("//form[@id='Form2']/fieldset/div/span")).getText();
		System.out.println("Error Messgae:"+emesg);  */
		
	//UserName Using Multiple CSS Locator
		driver.findElement(By.cssSelector("input[placeholder='Username'][type='text']")).sendKeys("haritharaniv2026@gmail.com");
	//PassWord Using Single CSS Locator
		driver.findElement(By.cssSelector("input[placeholder='Password'][type='password']")).sendKeys("Hari@123");
	//Login Button Using Single CSS Locator
		driver.findElement(By.cssSelector("input[title='Login'][type='submit']")).click();
	//Fetching Error Message In Login Page
		String emesg = driver.findElement(By.xpath("//form[@id='Form2']/fieldset/div/span")).getText();
		System.out.println("Error Messgae:"+emesg); 
		
		sleep();
		driver.close();
	
	}

}
