package Revisions;

//import org.jspecify.annotations.Nullable;
//import org.openqa.selenium.WebDriver;

public class ReadTitle extends Basefunction{
	
	public static void main(String[] args) {
		
		lunchBrowser("Chrome");
		lunchUrl("https://www.google.co.in");
		String getTitle = driver.getTitle();
		System.out.println("Get Page Title: "+getTitle);
	
	sleep();
	driver.close();
	}
	

}
