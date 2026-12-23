package Testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Groups

{
	public static WebDriver driver;

	@BeforeTest
	(groups= {"smoke"})
	void beforetest()
	{
		driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
	}
	
	
	
	@Test
	(priority=1, groups= {"smoke"})   // smoke 
	void login()
	{
		
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.tagName("button")).click();
			
	}
	
	@Test
	(priority=2, dependsOnMethods= {"login"},groups= {"smoke"}) // smoke
	void Admin()
	{
		driver.findElement(By.linkText("Admin")).click();
	}
	
	@Test
	(priority=3, dependsOnMethods= {"Admin"},groups= {"regression","smoke"})  // regression
	void Usermanagement()
	{
		driver.findElement(By.xpath("//span[@class='oxd-topbar-body-nav-tab-item' and contains(text(),'User Management ')]")).click();
	}
	@Test
	(priority=4, dependsOnMethods= {"Usermanagement"}, groups= {"regression","smoke"})  // regression
	void Users()
	
	{
		driver.findElement(By.linkText("Users")).click();
	}
	@Test
	(priority=5, dependsOnMethods= {"Users"}, groups= {"regression"})  // regression 
	void Adduser()
	{
		driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();
	}
	
	@Test
	(priority=6, dependsOnMethods= {"Admin"}, groups= {"regression","sanity"})
	void job()// regression  and sanity
	{
		driver.findElement(By.xpath("//span[@class='oxd-topbar-body-nav-tab-item' and contains(text(),'Job')]")).click();
	}
	@Test
	(priority=7, dependsOnMethods= {"Admin"}, groups= {"sanity"})
	void qualification()// sanity
	{
		driver.findElement(By.xpath("//span[@class='oxd-topbar-body-nav-tab-item' and contains(text(),'Qualifications ')]")).click();
	}
	
	
	@AfterTest
	(groups= {"smoke"})
	void quitdriver()
	{
		driver.quit();
	}
	
}
