package Interview_Revisions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
	
		WebElement dropdown = driver.findElement(By.id("multiselect1"));
		System.out.println("Total Value Of Size: "+dropdown.getText());
		Select sc = new Select(dropdown);
		
		sc.selectByValue("swiftx");
		List<WebElement> list = sc.getOptions();
		sc.selectByIndex(0);
		sc.selectByVisibleText("Hyundai");
		sc.selectByValue("audix");
		sc.deselectByValue("swiftx");
		sc.deselectByIndex(1);
		driver.quit();
	}
}
