package LMS_Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class A_4_RegistationFom {

public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://autotestacademy.com/#/practice/forms");
	
//FirstName Field
	driver.findElement(By.id("firstName")).sendKeys("Haritharani");
//LastName Field
	driver.findElement(By.id("lastName")).sendKeys("Vadivel");
//Email ID Field
	driver.findElement(By.id("email")).sendKeys("haritharaniv2026@gmail.com");
//Gender radio button
	driver.findElement(By.xpath("//div[@id=\"root\"]/div/main/div/div/form/div[3]/div/label[2]/input")).click();
//Hobbies checkbox field
	List<WebElement> checkbox = driver.findElements(By.xpath("//div[@id='root']/div/main/div/div/form/div[4]/div/label/input"));
	for(WebElement allc:checkbox) {
		if(!allc.isSelected()) {
			allc.click();
		}
	}
//Select Country DD
	WebElement dd = driver.findElement(By.id("country"));
	Select sc = new Select(dd);
	sc.selectByValue("in");
//Submission Button
	driver.findElement(By.cssSelector("button[type='submit']")).click();
//Fetching Submission Message
	String message = driver.findElement(By.xpath("//div[@id='submit-message']/span")).getText();
	System.out.println("Getting Message:"+message);
	
	Thread.sleep(4000);
	driver.close();
	}

}
