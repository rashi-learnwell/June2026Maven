package MouseandKeyboard;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mouseevent {

	public static void main(String[] args) throws InterruptedException
	{
		 WebDriver driver= new ChromeDriver();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.manage().window().maximize();	
		 driver.get("https://www.amazon.in/");
		 WebElement Home= driver.findElement(By.xpath(" //span[@class='nav-line-1 nav-progressive-content' and contains (text(),'Hello, sign in')]"));
		 WebElement Signin= driver.findElement(By.xpath("//span[@class='nav-action-inner' and contains ( text(),'Sign in')]"));
         Actions act= new Actions(driver);
         act.moveToElement(Home).moveToElement(Signin).click().perform();
        
         Thread.sleep(6000);
         driver.switchTo().newWindow(WindowType.TAB);
         driver.get("https://demo.guru99.com/test/simple_context_menu.html");
         
         WebElement rightclick= driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));
       
         WebElement Paste= driver.findElement(By.xpath("//body[@id='authentication']/ul/li[4]/span"));
         
         WebElement doubleclick =driver.findElement(By.xpath("//body[@id='authentication']/button"));
         act.contextClick(rightclick).contextClick(Paste).perform();
         Thread.sleep(2000);
         driver.switchTo().alert().accept();
         
         Thread.sleep(2000);
         act.doubleClick(doubleclick).build().perform();
		 Thread.sleep(2000);
		 driver.switchTo().alert().accept();
		 
				 
	    
		 
		

	}

}
