package WebElements;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CalenderBySendKeys {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();
	    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    
	    // Login to the application
	    driver.findElement(By.name("username")).sendKeys("Admin");
	    driver.findElement(By.xpath("//input[@type='password']")).sendKeys("admin123");
	    driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']")).click();
	   
	    // Click on Recruitment option 
	    driver.findElement(By.linkText("Recruitment")).click();
	    
	    driver.findElement(By.xpath("//form[@class='oxd-form']//div//div//div//div//div[2]//div//div//div[2]")).click();
	    Thread.sleep(7000);
	    List <WebElement> option= driver.findElements(By.xpath("//div[@class='oxd-select-option']"));
	    option.get(2).click();
	  //div[contains(text(),'Software Architect')]
	       
	   Thread.sleep(2000);
	   
	   driver.findElement(By.xpath("//input[@placeholder='From']")).click();
	   
	   driver.findElement(By.xpath("//input[@placeholder='From']")).sendKeys("2026-09-02");
	   Thread.sleep(2000);
	   
       driver.findElement(By.xpath("//input[@placeholder='To']")).click();
	   
	   driver.findElement(By.xpath("//input[@placeholder='To']")).sendKeys("2026-15-02");
	   
	   Thread.sleep(2000);
	   
	    driver.quit();

	}

}
