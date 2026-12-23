package Testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameterization 

{
	public  WebDriver driver;
	@BeforeTest
	@Parameters ({"Browse","url"})
	
	void beforetest( String browser, String url)
	{
		if(browser.equalsIgnoreCase("Chrome"))
		{
		driver= new ChromeDriver();
		
		}
		
		else if(browser.equalsIgnoreCase("Edge"))
		{
		driver= new EdgeDriver();
		
		}
				
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();
		driver.get(url);
	}
	
	@Test
	(priority=1)
	void invalidusername()
	{   
		driver.findElement(By.name("username")).clear();
		driver.findElement(By.name("username")).sendKeys("dmin");
		driver.findElement(By.name("password")).clear();
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.tagName("button")).click();
		boolean actual= driver.findElement(By.xpath("//p[@class='oxd-text oxd-text--p oxd-alert-content-text']")).isDisplayed();
		Assert.assertEquals(actual, true);
		driver.navigate().refresh();
				
	}
	
	//@Test
	//(priority=2)
	void invalidpassword()
	{   driver.findElement(By.name("username")).clear();
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).clear();
		driver.findElement(By.name("password")).sendKeys("admin23");
		driver.findElement(By.tagName("button")).click();
		boolean actual= driver.findElement(By.xpath("//p[@class='oxd-text oxd-text--p oxd-alert-content-text']")).isDisplayed();
		Assert.assertEquals(actual, true);
		driver.navigate().refresh();
	}
	
	@Test
	(priority=3)
	void nousername()
	{
		driver.findElement(By.name("username")).clear();
		driver.findElement(By.name("username")).sendKeys("");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.tagName("button")).click();
		boolean actual= driver.findElement(By.xpath("//span[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message']")).isDisplayed();
		Assert.assertEquals(actual, true);
		driver.navigate().refresh();
	}
	
	@Test
	(priority=4)
	void nopswad()
	{
		driver.findElement(By.name("username")).clear();
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("");
		driver.findElement(By.tagName("button")).click();
		boolean actual= driver.findElement(By.xpath("//span[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message']")).isDisplayed();
		Assert.assertEquals(actual, true);
		driver.navigate().refresh();
	}
	
	@Test
	(priority=5)
	void bothblank()
	{
		driver.findElement(By.name("username")).clear();
		driver.findElement(By.name("username")).sendKeys("");
		driver.findElement(By.name("password")).sendKeys("");
		driver.findElement(By.tagName("button")).click();
		boolean actual= driver.findElement(By.xpath("//span[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message']")).isDisplayed();
		Assert.assertEquals(actual, true);
		driver.navigate().refresh();
	}
	@Test
	(priority=6)
	void bothinvalid()
	{
		driver.findElement(By.name("username")).clear();
		driver.findElement(By.name("username")).sendKeys("Adm");
		driver.findElement(By.name("password")).sendKeys("adn123");
		driver.findElement(By.tagName("button")).click();
		boolean actual= driver.findElement(By.xpath("//p[@class='oxd-text oxd-text--p oxd-alert-content-text']")).isDisplayed();
		Assert.assertEquals(actual, true);
		driver.navigate().refresh();
	}
	@Test
	(priority=7)
	void bothvalid()
	{ 
		driver.findElement(By.name("username")).clear();
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.tagName("button")).click();
		driver.findElement(By.xpath("//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']")).click();
		boolean actual= driver.findElement(By.linkText("Logout")).isDisplayed();
		Assert.assertEquals(actual, true);
		
	}
	
	@AfterTest
	void quit()
	{
		driver.quit();
	}
	
}
