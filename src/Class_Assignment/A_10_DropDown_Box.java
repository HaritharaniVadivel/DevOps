package Class_Assignment;



import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import Class_Practice.BaseFunctions;

public class A_10_DropDown_Box extends BaseFunctions{
	
	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://register.rediff.com/register/register.php?FormName=user_details");
		
		WebElement day = driver.findElement(By.xpath("//form[@name='register_mail']/div/div[8]/select[1]"));
		Select sc = new Select(day);
		sc.selectByValue("20");
		WebElement month = driver.findElement(By.xpath("//form[@name='register_mail']/div/div[8]/select[2]"));
		Select sc1 = new Select(month);
		sc1.selectByValue("05");
		WebElement year = driver.findElement(By.xpath("//form[@name='register_mail']/div/div[8]/select[3]"));
		Select sc2 = new Select(year);
		sc2.selectByVisibleText("1999");
		
		System.out.println("Date OF Birth:"+sc.getOptions().get(20).getText()+"-"+sc1.getOptions().get(05).getText()
				+"-"+sc2.getOptions().get(15).getText());
	}

}
