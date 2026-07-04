package utils;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import pages.LoginPage;

public class BaseTest {

    protected WebDriver driver;
    protected LoginPage lp;

    @BeforeTest(alwaysRun = true)
    public void setUp() {
        driver = new ChromeDriver();
         driver.manage().window().maximize();
         driver.get("https://bstackdemo.com/");
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
         lp = new LoginPage(driver);
         
    }

   

   @AfterTest(alwaysRun = true)
    public void tearDown() {
        
            driver.quit();
        
    }
}
