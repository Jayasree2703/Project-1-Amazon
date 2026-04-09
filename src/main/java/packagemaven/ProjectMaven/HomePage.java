package packagemaven.ProjectMaven;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
//import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

	WebDriver driver;       
    FluentWait<WebDriver> wait=new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(10)).pollingEvery(Duration.ofSeconds(1)).ignoring(NoSuchElementException.class);


    @FindBy(xpath="//span[@class='nav-line-2 ']")
    WebElement AccountAndList;
 
    @FindBy(xpath="//a[@class='nav-action-signin-button']")
    private WebElement signinHome;
    
    public void hoverOverOnAccountList(WebDriver driver) 
    {
            wait.until(ExpectedConditions.visibilityOf(AccountAndList));
            Actions a1=new Actions(driver);
            a1.moveToElement(AccountAndList).perform();
            
    }
    public void clickOnSignin() throws InterruptedException
    {
            wait.until(ExpectedConditions.elementToBeClickable(signinHome));
            signinHome.click();
    }
    //initilization
    public HomePage(WebDriver driver)
    {
            PageFactory.initElements(driver,this );
    }
	
	
}
