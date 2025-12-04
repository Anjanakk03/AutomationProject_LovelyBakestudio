package pageClsPkg;

import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class PageClass 
{
 WebDriver driver;
 @FindBy(xpath="//*[@id=\"site-header\"]/div/section[1]/div/div[2]/div/div/div/ul/li[1]/a") WebElement acc;
 @FindBy(xpath="//*[@id=\"username\"]") WebElement c_mail;
 @FindBy(xpath="//*[@id=\"password\"]") WebElement c_pass;
 @FindBy(xpath="//*[@id=\"customer_login\"]/div[1]/form/p[3]/button")WebElement c_login;
 @FindBy(xpath="/html/body/div[1]/ul/li[3]/a") WebElement createAc;
 @FindBy(xpath="//*[@id=\"reg_email\"]") WebElement fname;
 @FindBy(xpath="//*[@id=\"customer_login\"]/div[2]/form/p[3]/button")WebElement regbtn;
 @FindBy(xpath="//*[@id=\"content\"]/article/div/div/section[1]/div[3]/div/div/div[2]/div/div/a") WebElement shop;
 @FindBy(xpath="//*[@id=\"content\"]/article/div/div/section[5]/div/div/div/div[3]/div/div/ul/li[7]/div/ul/li[1]/div[2]/a[1]")
 WebElement pr;
 @FindBy(xpath="//*[@id=\"content\"]/article/div/div/section[5]/div/div/div/div[3]/div/div/ul/li[7]/div/ul/li[6]/a")
 WebElement addcart;
 @FindBy(xpath="//*[@id=\"site-header\"]/div/section[2]/div/div/div/div/div/a") WebElement lg;
 @FindBy(xpath="//*[@id=\"site-header\"]/div/section[2]/div/div/div/section/div/div[1]/div/div/div/div/a") WebElement home;
 @FindBy(xpath="/html/body/div[1]/div/div/header/div/section[2]/div/div/div/section/div/div[2]/div/div/div/nav[1]/ul/li[1]/a")WebElement aboutus;
 @FindBy(xpath="/html/body/div[1]/div/div/header/div/section[2]/div/div/div/section/div/div[2]/div/div/div/nav[1]/ul/li[1]/ul/li[4]/a") WebElement cert;
 @FindBy(xpath="/html/body/div[2]/ul/li[3]/p/a") WebElement fb;
 @FindBy(name="email") WebElement f_mail;
 @FindBy(name="pass") WebElement f_pass;
 @FindBy(xpath="/html/body/div[1]/div/div[1]/div/div[5]/div/div/div[1]/div/div[2]/div/div/div/div[2]/div/form/div/div/div/div[6]/div/div/div[2]")
 WebElement f_lg;
 @FindBy(tagName="a") List<WebElement> li;
 public PageClass (WebDriver driver)
 {
	 this.driver=driver;
	 PageFactory.initElements(driver,this);
 }
 public void clickAc() 
 {
	 acc.click();
 }
 public void setval(String mail,String pass)
 {
	 c_mail.clear();
	 c_mail.sendKeys(mail);
	 c_pass.clear();
	 c_pass.sendKeys(pass);
 }
 public void lgclick()
 {
	 c_login.click();
 }
 public void regiterClick() throws InterruptedException 
 {
	 Thread.sleep(2000);
	 createAc.click();
 }
 public void setRegval(String e) 
 {
	 fname.sendKeys(e);
 }
 public void regclick()
 {
	 regbtn.click();
 }
 public void screenshot() throws IOException
 {
	 File c=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	 FileHandler.copy(c, new File("C:\\Users\\User\\OneDrive\\Desktop\\screenshotpg1.png"));
 }
 public void scroll()
 {
	 JavascriptExecutor jc=(JavascriptExecutor)(driver);
	 jc.executeScript("window.scrollBy(0,200)", "");
	 shop.click();
 }
 public void Productadd() 
 {
	 driver.navigate().back();
	 JavascriptExecutor jc=(JavascriptExecutor)(driver);
	 jc.executeScript("window.scrollBy(0,1500)", "");
	 Actions ac=new Actions(driver);
	 ac.moveToElement(pr).perform();
	 ac.click(addcart).perform();
 }
 public void titleVerify()
 {
	 String exp="Lovely Bake Studio – The Home of Eggless Baking";
	 String act=driver.getTitle();
	 System.out.println(act);
	 Assert.assertEquals(exp,act);
	 System.out.println("Title Verified");
 }
 public void logoverify()
 {
	 boolean b=lg.isDisplayed();
	 Assert.assertTrue(b);
 }
 public void about()
 {
	 Actions ac=new Actions(driver);
	  driver.navigate().back();
	  JavascriptExecutor js = (JavascriptExecutor) driver;
	  js.executeScript("window.scrollBy(0, -4500);");
     ac.click(aboutus).perform();
     ac.moveToElement(cert).click().perform();
 }
 public void windowhandle() throws InterruptedException
 {
 String parentWindow=driver.getWindowHandle();
 System.out.println("Title :"+ driver.getTitle());
 fb.click();
 Set<String> allWindow=driver.getWindowHandles();
 for(String handle:allWindow)
 {
	 if(!handle.equalsIgnoreCase(parentWindow))
	 {
		 driver.switchTo().window(handle);
		 Thread.sleep(2000);
		f_mail.sendKeys("abcd@gmail.com");
		 Thread.sleep(2000);
		f_pass.sendKeys("12345667");
		 Thread.sleep(2000);
		 System.out.println(" Current Title"+driver.getTitle());
		 Thread.sleep(2000);
	     driver.close();
	 }
	 Thread.sleep(3000);
	 driver.switchTo().window(parentWindow);
 }
 }
 public void linkcount() throws URISyntaxException, MalformedURLException, IOException
 {
	 int c=li.size();
	 System.out.println(c);
	 for(WebElement e:li)
	 {
		 String val=e.getAttribute("href");
		 System.out.println(val);
		 if (val == null || val.isEmpty()) 
		 {
	            System.out.println("Empty link, skipping...");
	            continue;
	        }
	        if (!val.startsWith("http")) 
	        {
	            System.out.println(val + " ---> SKIPPED (Not an HTTP link)");
	            continue;
	        }
		 URI ob=new URI(val);
		 HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
		 int code=con.getResponseCode();
		 System.out.println(code);
		 if(code==200)
		 {
			 System.out.println(val+" -----------> successful");
		 }
		 else
		 {
			 System.out.println(val+ "-----------> Others");
		 }
		 
	 }
 }
}
