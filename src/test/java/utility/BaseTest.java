package utility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
public class BaseTest extends ListenerLogic {
		
	   public WebDriver driver;
		@BeforeMethod
		public void launchBrowser() 
		{
			 driver=new ChromeDriver();
			 driver.get("https://www.amazon.in/");
			 driver.manage().window().maximize();
		     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


		}
		@AfterMethod
		public void quitBrowser() 
		{
			//Thread.sleep(3000);
			driver.close();
		}
	
	
}

