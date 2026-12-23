package Testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.testng.Assert;
public class BaseClass {

	WebDriver driver;
	@BeforeClass

	void invokebrowser()
	{
		driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}
	
	//@Test (priority=60000,dependsOnMethods= {"login"})
	 
	 void logout() throws InterruptedException
	 {
		 driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
		 driver.findElement(By.linkText("Logout")).click();
		 System.out.println("Inside Logout method");
		 Thread.sleep(2000);
	 }
	
	@Test (priority=1)
	
	void login()
	{
		driver.findElement(By.name("username")).sendKeys("Admin");
	    driver.findElement(By.xpath("//input[@type='password']")).sendKeys("admin1234");
	    driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']")).click();
	    System.out.println("Inside Login method");
	    SoftAssert SA= new SoftAssert();
	    SA.assertTrue(false);
	   // SA.assertEquals(false, driver.getCurrentUrl().contains("dashboard"));
	   // Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
	    System.out.println("This is after Assertion");
	   
	}
	
	/*@Test (priority=2000,dependsOnMethods= {"login"})
	
	void Admin() throws InterruptedException
	{
		 driver.findElement(By.linkText("Admin")).click();
		 Thread.sleep(2000);
		 System.out.println("Inside Admin method");
	}
	
@Test (priority=3019,dependsOnMethods= {"login"})
	
	void Pim() throws InterruptedException
	{
		 driver.findElement(By.linkText("PIM")).click();
		 Thread.sleep(2000);
		 System.out.println("Inside PIM method");
	}
 @Test (priority=4008,dependsOnMethods= {"login"})

 void Myinfo() throws InterruptedException
 {
	 driver.findElement(By.linkText("My Info")).click();
	 Thread.sleep(2000);
	 System.out.println("Inside My Info method");
 }

 @Test (priority=5500,dependsOnMethods= {"login"})

 void Performance() throws InterruptedException
 {
	 driver.findElement(By.linkText("Performance")).click();
	 Thread.sleep(2000);
	 System.out.println("Inside Performance method");
 }
 
 */
 
 @AfterClass
	
	void teardown()
	{
		driver.quit();
	}

}
