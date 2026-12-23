package AlertsFrameAndScroll.copy;
import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Alertwithwait {

	public static void main(String[] args) throws InterruptedException
	{
         WebDriver driver=new ChromeDriver();
		
		WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(10)); //explicit wiat declaration
		

		System.out.println("Alert with wait new");

		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click(); //opens alert box
		Thread.sleep(5000);
		
		Alert myalert=mywait.until(ExpectedConditions.alertIsPresent()); // capture alertbox using explicit wait
		
		
		myalert.accept();
		Thread.sleep(2000);
		
		driver.navigate().refresh();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();
		Thread.sleep(2000);
		Alert myalert1=mywait.until(ExpectedConditions.alertIsPresent());
		myalert1.dismiss();
		
		
		driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();
		Thread.sleep(2000); 
		
		Alert myalert2=mywait.until(ExpectedConditions.alertIsPresent());
		
		driver.switchTo().alert();
		myalert2.sendKeys("Testing");
		//myalert2.dismiss();
		Thread.sleep(2000);
		//driver.quit();
		
		

	}

}
