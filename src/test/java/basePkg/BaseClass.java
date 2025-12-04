package basePkg;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class BaseClass 
{
	  public static WebDriver driver;
	  ExtentSparkReporter reporter;
	  public static ExtentTest test;
	  public static ExtentReports extent;
	  @BeforeTest
	  public void extentreport()
	  {
			  
			  reporter=new ExtentSparkReporter("./testreports/whitecub.html");
			  reporter.config().setDocumentTitle("Automation report");
			  reporter.config().setReportName("Functional Test");
			  reporter.config().setTheme(Theme.DARK);
			  extent=new ExtentReports();
			  extent.attachReporter(reporter);
			  extent.setSystemInfo("Host name", "local host");
			  extent.setSystemInfo("os", "windows 11");
			  extent.setSystemInfo("Tester name", "Abcd");
			  extent.setSystemInfo("browser name", "chrome");
	  }
	  @BeforeClass
	  public void loadurl()
	  {
		  driver=new ChromeDriver();
		  driver.get("https://lovelybakestudio.com/");
		  driver.manage().window().maximize();
	  }
	  @AfterTest
	  public void Mustmethod()
	  {
		  extent.flush();
		  driver.close();
	  }
	  @AfterMethod
	  public void browserclose(ITestResult result) throws IOException
	  {
		  if(result.getStatus()==ITestResult.FAILURE)
		  {
			  test.log(Status.FAIL, "test failed is" +result.getName());
			  test.log(Status.FAIL, "test failed is" +result.getThrowable());
		  }
		  else if(result.getStatus()==ITestResult.SKIP)
		  {
			  test.log(Status.SKIP, "test failed is" +result.getName());
		  }
		  else if(result.getStatus()==ITestResult.SUCCESS)
		  {
			  test.log(Status.PASS, "test passed is " +result.getName());
		  }
		  
	  }

}
