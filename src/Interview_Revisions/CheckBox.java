package Interview_Revisions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBox {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement cbox = driver.findElement(By.cssSelector("input[type='checkbox'][name='accessories']"));
		List<WebElement> checkbox = driver.findElements(By.cssSelector("input[type='checkbox'][name='accessories']"));
		System.out.println("Total CheckBoxs: "+checkbox.size());
		System.out.println("************* Before Checked ***************");
		System.out.println("Is Displayed: "+cbox.isDisplayed());
		System.out.println("Is Enabled: "+cbox.isEnabled());
		System.out.println("Is Selected: "+cbox.isSelected());
		for(WebElement ac:checkbox) {
			if(!ac.isSelected()) {
				ac.click();
			}
		}
		System.out.println("************ After Checked **************");
		System.out.println("Is Displayed: "+cbox.isDisplayed());
		System.out.println("Is Enabled: "+cbox.isEnabled());
		System.out.println("Is Selected: "+cbox.isSelected());
		

	for(int i=0;i<checkbox.size();i++) {
		checkbox.get(i).click();
	}
	System.out.println("************ Again After Checked **************");
	System.out.println("Is Displayed: "+cbox.isDisplayed());
	System.out.println("Is Enabled: "+cbox.isEnabled());
	System.out.println("Is Selected: "+cbox.isSelected());
	
	
	driver.quit();
	}
}
