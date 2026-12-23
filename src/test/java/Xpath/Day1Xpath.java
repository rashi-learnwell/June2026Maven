package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day1Xpath {

	public static void main(String[] args) throws InterruptedException 
	{
		// TODO Auto-generated method stub
		
       WebDriver driver = new ChromeDriver();
		
	   driver.manage().window().maximize();
		
       String URL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
		
		driver.get(URL);
		
		//Thread.sleep(25000);
		
		driver.findElement(By.name("username")).click();
		driver.findElement(By.name("username")).clear();
		driver.findElement(By.name("username")).sendKeys("Admin");
		
		driver.findElement(By.name("password")).click();
		driver.findElement(By.name("password")).clear();
		driver.findElement(By.name("password")).sendKeys("admin123");
		
		
		driver.findElement(By.tagName("button")).click();
		
		Thread.sleep(15000);
		
		driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
		
		Thread.sleep(12000);
		driver.findElement(By.xpath("//a[normalize-space()='Logout']")).click();
		
		/* driver.get("https://www.purnadata.in/PurnaDemo/");
		
		Thread.sleep(3000);
		
		driver.findElement(By.id("username")).click();
		driver.findElement(By.id("username")).clear();
		driver.findElement(By.id("username")).sendKeys("Admin");
		
		driver.findElement(By.name("password")).click();
		driver.findElement(By.name("password")).clear();
		driver.findElement(By.name("password")).sendKeys("admin");
		
		driver.findElement(By.name("submit")).click();
		
		Thread.sleep(3000);
		
		driver.findElement(By.linkText("Welcome")).click();
		
		Thread.sleep(1000);
		
		driver.findElement(By.partialLinkText("Logout")).click();*/
		
		//xpath Syntax //tagname[@property='value']

	}

}
