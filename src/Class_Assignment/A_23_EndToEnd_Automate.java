package Class_Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import Class_Practice.BaseFunctions;

public class A_23_EndToEnd_Automate extends BaseFunctions{

	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchURL("https://automationexercise.com");
	//3.To Verify that home page is visible successfully
		String ExpectedTitle = "Automation Exercise";
		String ActualTitle = driver.getTitle();
		System.out.println("Get HomeTitle:"+ActualTitle);
		Assert.assertEquals(ActualTitle, ExpectedTitle, "Home Page Is visible successfully!");
	//4.Click on Signup/Login button
		driver.findElement(By.xpath("//div[@class='header-middle']/div/div/div[2]/div/ul/li[4]/a")).click();
	//5.Verify New User Signup! is visible
		String user = driver.findElement(By.xpath("//div[@class='signup-form']/h2")).getText();
		System.out.println(user+"is visible!");
	//6.Enter name and email address
		driver.findElement(By.xpath("/html/body/section/div/div/div[3]/div/form/input[2]")).sendKeys("Haritharani");
		driver.findElement(By.xpath("//div[@class='signup-form']/form/input[3]")).sendKeys("harithadrani2026@gmail.com");
	//7. Click 'Signup' button
		driver.findElement(By.xpath("(//button[@type='submit'])[2]")).click();
	//8.Verify that 'ENTER ACCOUNT INFORMATION' is visible
		String accdetails = driver.findElement(By.xpath("//*[@id='form']/div/div/div/div[1]/h2/b")).getText();
		System.out.println(accdetails+"is visivle!");
	//9. Fill details: Title, Name, Email, Password, Date of birth
		WebElement radiobutton = driver.findElement(By.cssSelector("input[id='id_gender2']"));
		radiobutton.click();
		driver.findElement(By.xpath("/html/body/section/div/div/div/div[1]/form/div[4]/input")).sendKeys("Hari@123");
		WebElement daydd = driver.findElement(By.xpath("//section[@id='form']/div/div/div/div[1]/form/div[5]/div/div/div/select[1]"));
		Select sc = new Select(daydd);
		sc.selectByValue("20");
		WebElement monthdd = driver.findElement(By.xpath("/html/body/section/div/div/div/div[1]/form/div[5]/div/div[2]/div/select"));
		Select sc1 = new Select(monthdd);
		sc1.selectByValue("5");
		WebElement yeardd = driver.findElement(By.xpath("/html/body/section/div/div/div/div[1]/form/div[5]/div/div[3]/div/select"));
		Select sc2 = new Select(yeardd);
		sc2.selectByVisibleText("1999");
	//10. Select checkbox 'Sign up for our newsletter!'
	//11. Select checkbox 'Receive special offers from our partners!
		List<WebElement> allcheckbox = driver.findElements(By.xpath("//div[@class='checkbox']/div/span/input"));
		for(WebElement acb:allcheckbox) {
			if(!acb.isSelected()) {
				acb.click();
			}
		}
		
	//12. Fill details: First name, Last name, Company, Address, Address2, Country, State, City, Zipcode, Mobile Number
		driver.findElement(By.xpath("//input[@id='first_name']")).sendKeys("Haritharani");
		driver.findElement(By.xpath("//input[@id='last_name']")).sendKeys("Vadivel");
		driver.findElement(By.xpath("//input[@id='company']")).sendKeys("ABC Company");
		driver.findElement(By.xpath("//input[@id='address1']")).sendKeys("Dharmapuri(D.T),Palacode(T.K)");
		driver.findElement(By.xpath("//input[@id='address2']")).sendKeys("Jackcity-636805");
		WebElement countrydd = driver.findElement(By.xpath("//select[@id='country']"));
		Select sc3 = new Select(countrydd);
		sc3.getFirstSelectedOption();
		driver.findElement(By.xpath("//input[@id='state']")).sendKeys("TamilNadu");
		driver.findElement(By.xpath("//input[@id='city']")).sendKeys("Dharmapuri");
		driver.findElement(By.xpath("//input[@id='zipcode']")).sendKeys("636805");
		driver.findElement(By.xpath("//input[@id='mobile_number']")).sendKeys("8778698486");
	//13. Click 'Create Account button'
		driver.findElement(By.xpath("(//button[@type='submit'])[1]")).click();
	//14. Verify that 'ACCOUNT CREATED!' is visible
		String ExpectedT = "Automation Exercise - Account Created";
		String actualT=driver.getTitle();
		Assert.assertEquals(actualT, ExpectedT);
	//15. Click 'Continue' button
		driver.findElement(By.cssSelector("a[data-qa='continue-button']")).click();
	//16. Verify that 'Logged in as username' is visible
		String username = driver.findElement(By.xpath("//div[@class='header-middle']/div/div/div[2]/div/ul/li[10]/a")).getText();
		System.out.println("Logged UserName as:"+username);
	//17. Click 'Delete Account' button
		driver.findElement(By.xpath("//div[@class='header-middle']/div/div/div[2]/div/ul/li[5]/a")).click();
	//18. Verify that 'ACCOUNT DELETED!' is visible and click 'Continue' button
		String Et = "Automation Exercise - Account Created";
		String At = driver.getTitle();
		Assert.assertEquals(At, Et);
		driver.findElement(By.cssSelector("a[data-qa='continue-button']")).click();
		
		//driver.close();
	}
}
