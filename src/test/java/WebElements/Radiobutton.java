package WebElements;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Radiobutton {

	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();
		/*driver.navigate().to("https://demo.opencart.com/");
		driver.findElement(By.xpath("//span[@class='d-none d-md-inline' and contains( text(),'My Account')]")).click();
		driver.findElement(By.linkText("Register")).click();
		driver.findElement(By.name("firstname")).sendKeys("Rashi");
		driver.findElement(By.id("input-lastname")).sendKeys("Mishra");
		driver.findElement(By.id("input-email")).sendKeys("test@test.com");
		driver.findElement(By.name("password")).sendKeys("Rashi@123");
		WebElement radio= driver.findElement(By.name("newsletter"));
		//System.out.println(radio.isSelected());
		
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		//wait.until(ExpectedConditions.elementToBeClickable(radio)); 
		radio.click();
		System.out.println(radio.isSelected());
		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		driver.findElement(By.xpath("//button[@type='submit']")).click();*/
		driver.get("https://www.htmlelements.com/demos/listbox/overview/");
		
		driver.findElement(By.cssSelector("input[placeholder='Search demos..']")).sendKeys("Radio");
		driver.findElement(By.linkText("Radio Buttons")).click();
		driver.findElement(By.id("demoTab")).click();
		WebElement frame= driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
		driver.switchTo().frame(frame);
		Thread.sleep(5000);
		driver.findElement(By.xpath("//span[@class='smart-content-label' and contains(text(),'Andorra')]")).click();
		driver.switchTo().defaultContent();
		
		
		Thread.sleep(5000);
	    //driver.quit();
		

	}

}
