package Interview_Revisions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Relative_Xpath {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://autotestacademy.com/#/auth");

	driver.findElement(By.xpath("//input[@type='email']")).sendKeys("hari123@gmail.com");
	driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Hari");
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	
	System.out.println("Sucessfully login");
	driver.quit();
	}
}
