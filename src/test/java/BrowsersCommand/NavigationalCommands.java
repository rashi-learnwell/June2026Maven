package BrowsersCommand;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationalCommands {

	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		//driver.get("https://www.purnadata.in/PurnaDemo/");
		
		driver.navigate().to("https://www.purnadata.in/PurnaDemo/");
		Thread.sleep(3000);
		// Add User name 
		driver.findElement(By.xpath("//input[@id='username']")).clear();
		driver.findElement(By.xpath("//input[@id='username']")).click();
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("admin");
		
		//Add password
		
		driver.findElement(By.xpath("//input[@type='password']")).clear();
		
		driver.findElement(By.xpath("//input[@type='password']")).click();
		
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("admin");
		
		
		//Click on login button
		
		driver.findElement(By.xpath("//button[@class='btn btn-success']")).click();
		
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//button[@name='btn_new_party']")).click();
		
		Thread.sleep(2000);
		
		
		driver.navigate().refresh();
		
		Thread.sleep(2000);
		
		driver.navigate().back();
		
		Thread.sleep(5000);
		
		driver.navigate().forward();
	}

}
