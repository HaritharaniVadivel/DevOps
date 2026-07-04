package Revisions;

//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;

public class LunchBrowser_LunchURL extends Basefunction {

	public static void main(String[] args) {
		//Approach 1
		/*WebDriver driver = new ChromeDriver();
		System.out.println("Browser Lunched Sucessfully");
		driver.get("https://www.google.co.in");
		System.out.println("Application URL Lunched Sucessfully");
		*/
		
		//Approach 2
		lunchBrowser("Chrome");
		System.out.println("Browser Lunched Sucessfully");
		lunchUrl("https://www.google.co.in");
		System.out.println("Application URL Lunched Sucessfully");
		
		sleep();
		close();
		
	}
}
