package packagemaven.ProjectMaven;


import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseTest;
import utility.ListenerLogic;
import utility.RetryLogic;
@Listeners(ListenerLogic.class)
public class TestCase1_LoginToAmazon extends BaseTest
{
	

    @Test(retryAnalyzer=RetryLogic.class)
	public void withValidCredentail() throws InterruptedException
    {
            HomePage homepage=new HomePage(driver);
            homepage.hoverOverOnAccountList(driver);
            homepage.clickOnSignin();
    }
}

