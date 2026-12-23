package Waits;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Explicitywait {

	public static void main(String[] args) 
	{
		String URL= "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
		WebDriver driver1 = new ChromeDriver();
		driver1.manage().window().maximize();		
		driver1.get(URL);
		/*
		 * driver.findElement(By.name("username")).sendKeys("Admin");
		 * driver.findElement(By.name("password")).sendKeys("admin123");
		 * driver.findElement(By.tagName("button")).click();
		 */
		 
		WebDriverWait mywait= new WebDriverWait(driver1,Duration.ofSeconds(25));
		
		mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
		  "//input[@placeholder='Username']")));
		
		driver1.findElement(By.xpath(
		  "//input[@placeholder='Username']")).click();
		driver1.findElement(By.xpath(
				  "//input[@placeholder='Username']")).sendKeys("Admin");
		/*  WebDriverWait mywait= new WebDriverWait(driver,Duration.ofSeconds(15));
		  //WebElement username=
		  mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
		  "//input[@placeholder='Username']")));
		  
		  WebElement username=mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
		  "//input[@placeholder='Username']"))); username.click();
		  username.sendKeys("Admin");
		  
		  WebElement Password=
		  mywait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password"
		  )));
		  Password.click();
		  Password.sendKeys("admin123");
		  driver.findElement(By.xpath("//button[@type='submit']")).click();
		  driver.findElement(By.linkText("Admin")).click();*/
		  
		

			
		
	}

}
