package utility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryLogic implements IRetryAnalyzer {
	 int initialCount=0;
     int retryCount=2;
     @Override
     public boolean retry(ITestResult result) 
     {
             if(initialCount<retryCount)//0<2, 1<2, 2<2
             {
                     initialCount++;
                     return true;
             }
             return false;
     }
}
