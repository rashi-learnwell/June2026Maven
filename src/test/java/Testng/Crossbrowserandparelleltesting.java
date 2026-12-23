package Testng;

import java.time.Duration;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Crossbrowserandparelleltesting 
{
 public WebDriver driver;
 
 @BeforeTest
 @Parameters({"browse","url"})
 void setup(String browser, String app)
 
 {
	
   if(browser.equals("Chrome"))
    {
    	driver= new ChromeDriver();
    	
    }
    else if (browser.equals("Edge"))
    {
    	driver= new EdgeDriver();
    }
    
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    driver.manage().window().maximize();
    driver.get(app);
    
 }
 
 @Test
(priority=0)
 void login()
 {
	 driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).clear();
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.tagName("button")).click();
 }
 @Test
(priority=1)
 void admin()
 {
	 driver.findElement(By.linkText("Admin")).click();
 }
 @AfterTest
 void quit()
 {
	 driver.quit();
 }

}
