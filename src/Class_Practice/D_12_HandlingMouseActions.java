package Class_Practice;



import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class D_12_HandlingMouseActions extends BaseFunctions{
	
	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://www.istqb.in/");
		
		//WebElement foundation = driver.findElement(By.xpath("//div[@id='sp-menu']/div/nav/ul/li[3]/span"));
		
		List<WebElement> istqbmenus = driver.findElements(By.xpath("//*[@id=\"sp-menu\"]/div/nav/ul/li"));
		Actions ac = new Actions(driver);
		//It was a single mouse action
		//ac.moveToElement(foundation).build().perform();
			//multiple mouse action
		for (int i=0; i<istqbmenus.size(); i++) {
			sleep();
			System.out.println("Menus Name:"+istqbmenus.get(i).getText());
			ac.moveToElement(istqbmenus.get(i)).build().perform();
		}
			//to click corporate exam	
		//driver.findElement(By.xpath("//*[@id=\"sp-menu\"]/div/nav/ul/li[3]/div/div/div/div[1]/ul/li[7]/a")).click();
	}



}
