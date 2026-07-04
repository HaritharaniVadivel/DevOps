package Interview_Revisions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Uploadfile {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/");
		driver.manage().window().maximize();
		
		
		//Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@id='root']/div/div/div[2]/div/a[2]/div/div/div[3]")).click();
		driver.findElement(By.xpath("//span[text()='Practice Form']")).click();
		String filepath ="C://Users//sathi//Demo//wallpaper.jpg";
		driver.findElement(By.id("uploadPicture")).sendKeys(filepath);
		
		Thread.sleep(2000);
		//driver.quit();
	}
}
