package testpkg;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.time.Duration;
import org.testng.annotations.Test;
import basePkg.BaseClass;
import pageClsPkg.PageClass;
import utilitiespkg.UtilityCls;

public class TestCls extends BaseClass
{
	@Test(priority=0)
	public void verify()
	{
		test=extent.createTest("Verification Test");
		PageClass obj=new PageClass(driver);
		obj.titleVerify();
		obj.logoverify();
	}
  @Test(priority=1)
  public void test1() throws InterruptedException
  {
	  test=extent.createTest("DataDriven Test");
	  PageClass ob=new PageClass(driver);
		String XL="C:\\Users\\User\\OneDrive\\Documents\\Book3.xlsx";
		String sh="Sheet1";
		int rc=UtilityCls.getRowCount(XL, sh);
	    ob.clickAc();
		for(int i=1;i<=rc;i++)
		{
			String mail=UtilityCls.getCellDetail(XL, sh, i, 0);
			System.out.println(mail);
			String pass=UtilityCls.getCellDetail(XL, sh, i, 1);
			System.out.println(pass);
		    ob.setval(mail,pass);
			Thread.sleep(2000);
			ob.lgclick();
			Thread.sleep(2000);
            driver.navigate().back();
  }		
  }
  @Test(priority=2)
  public void tets2() throws InterruptedException
  {
	  test=extent.createTest("Register Test");
	  PageClass ob1=new PageClass(driver);
	  driver.navigate().back();
	  ob1.clickAc();
	  ob1.regiterClick();
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20))	;
      ob1.setRegval("acbfd@gmail.com");
		ob1.regclick();
  }
  @Test(priority=3)
  public void test3() throws IOException
  {
	  test=extent.createTest("screenshot Test");
	  PageClass ob2=new PageClass(driver);
      ob2.screenshot();
  }
  @Test(priority=4)
  public void test4() throws InterruptedException
  {   
	  driver.navigate().back();
	  test=extent.createTest("scroll Test");
	  PageClass ob3=new PageClass(driver);
	  driver.navigate().back();
 	  Thread.sleep(2000);
	  ob3.scroll();
  }
  @Test(priority=5)
  public void test5()
  {
	  test=extent.createTest("AddToCart Test");
	  PageClass ob4=new PageClass(driver);
	  ob4.Productadd();
	  
  } 
  @Test(priority=6)
  public void aboutus()
  {
	  test=extent.createTest("AddToCart Test");
	  PageClass ob5=new PageClass(driver);
	  ob5.about();
  }
  @Test(priority=7)
  public void window() throws InterruptedException 
  {
	  test=extent.createTest("window handle Test");
	  PageClass ob6=new PageClass(driver);
	  ob6.windowhandle();
  }
  @Test(priority=8)
  public void Verifylink() throws MalformedURLException, URISyntaxException, IOException
  {
	  test=extent.createTest("Link verification Test");
	  PageClass ob7=new PageClass(driver);
	  ob7.linkcount();

  }
}
