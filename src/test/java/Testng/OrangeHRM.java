package Testng;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class OrangeHRM extends Introduction
{

	@Test
	(priority=0)
	void geturl()
	{
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	
	@Test
	(priority=1)
	void login()
	{
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.tagName("button")).click();
		String expectedurl="https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
		String actualurl=driver.getCurrentUrl();
	
		
		
		
	}
	
	@Test
	(priority=2, dependsOnMethods= {"login"})
	void Admin()
	{
		driver.findElement(By.linkText("Admin")).click();
	}
	
	@Test
	(priority=3, dependsOnMethods= {"Admin"})
	void Usermanagement()
	{
		driver.findElement(By.xpath("//span[@class='oxd-topbar-body-nav-tab-item' and contains(text(),'User Management ')]")).click();
	}
	@Test
	(priority=4, dependsOnMethods= {"Usermanagement"})
	void Users()
	
	{
		driver.findElement(By.linkText("Users")).click();
	}
	@Test
	(priority=5, dependsOnMethods= {"Users"})
	void Adduser()
	{
		driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();
	}
	
}
