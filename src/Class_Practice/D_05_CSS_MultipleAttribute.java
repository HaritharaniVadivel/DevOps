package Class_Practice;

import org.openqa.selenium.By;

public class D_05_CSS_MultipleAttribute extends BaseFunctions{

	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://www.echotrak.com/Login.aspx?ReturnUrl=%2f");
		
		driver.findElement(By.cssSelector("input[type='text'][placeholder='Username']")).sendKeys("sdbvf@gmail.com");
		driver.findElement(By.cssSelector("input[type='password'][placeholder='Password']")).sendKeys("qsdfgfd");
		driver.findElement(By.cssSelector("[type='submit'][value='Login']")).click();
		
		sleep();
		driver.close();
	}
	
}
