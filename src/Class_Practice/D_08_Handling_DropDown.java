package Class_Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class D_08_Handling_DropDown extends BaseFunctions{

	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://register.rediff.com/register/register.php?FormName=user_details");
		
		WebElement countrydd = driver.findElement(By.id("country"));
		Select sc = new Select(countrydd);
	//Default Option From DD
		System.out.println("Print Default country:"+sc.getFirstSelectedOption().getText());
	
	//Based On The Index
		System.out.println("Get Option:"+sc.getOptions().get(2).getText());
		
	//Print The All Size Of Options
		System.out.println("Total No.Of Size:"+sc.getOptions().size());
	List<WebElement> options = sc.getOptions();
		for(WebElement ddoptions:options) {
			System.out.println("Name Of Listed Country:"+ddoptions.getText());
		}
//		for(int i=0; i<options.size(); i++) {
//			System.out.println("Name Of Listed Country:"+options.get(i).getText());
//		}
		sc.selectByVisibleText("Angola");
		sc.selectByValue("19");
	}
}
