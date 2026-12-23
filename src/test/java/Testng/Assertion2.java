package Testng;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.openqa.selenium.WebElement;

public class Assertion2

{
	public static WebDriver driver;
	@BeforeTest
	void beforetest()
	{
		driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();
	}

	/*@Test
	(priority=1)
	
	void validations() throws InterruptedException
	
	{
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);
		WebElement Admin= driver.findElement(By.linkText("Admin"));
		
		boolean A=Admin.isDisplayed();
		
		Assert.assertNotEquals(A, true);
		
		System.out.println("Test case executed");
		
		
	}*/
	
	@Test
	(priority=2)
	
	void validationssoftassertion() throws InterruptedException
	
	{
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);
		WebElement Admin= driver.findElement(By.linkText("Admin"));
		
		boolean A=Admin.isDisplayed();
		
		SoftAssert SA= new SoftAssert();
		
		SA.assertEquals(A, false);//false
		
		System.out.println("Test case executed");
		
		
	}
	@AfterTest()
	void After()
	{
		driver.quit();
	}

}
