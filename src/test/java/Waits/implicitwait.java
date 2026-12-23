package Waits;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class implicitwait {

	public static void main(String[] args) throws InterruptedException 
	
	{
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		
		String URL= "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
		
		driver.manage().window().maximize();		
		driver.get(URL);
		System.out.println(LocalTime.now());
		
		driver.findElement(By.name("username")).sendKeys("Admin");
		
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.tagName("button")).click();
		System.out.println(LocalTime.now());
		driver.findElement(By.linkText("Admin")).click();
		System.out.println(LocalTime.now());
		
		driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
		System.out.println(LocalTime.now());
		driver.findElement(By.xpath("//a[normalize-space()='Logout']")).click();
		System.out.println(LocalTime.now());
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}

}
