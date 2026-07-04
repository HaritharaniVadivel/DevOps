package Class_Practice;

import org.openqa.selenium.By;

public class D_11_Handling_FileUpload extends BaseFunctions{

	public static void main(String[] args) {
		
		String filepath = "C:\\Users\\sathi\\OneDrive\\Desktop\\java class notes and videos\\PPT";
		lunchBrowser("Chrome");
		lunchURL("https://demoqa.com");
		
		driver.findElement(By.xpath("//div[@id='root']/div/div/div/div/a[2]")).click();
		driver.findElement(By.xpath("//div[@id='root']/div/div/div/div[1]/div/div/div[2]/div/ul/li/a")).click();
		
		driver.findElement(By.id("uploadPicture")).sendKeys(filepath);		
		
		
		
	}
}
