package Resizeandfileupload;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class Resize {

	public static void main(String[] args) throws InterruptedException 
	{
         WebDriver driver=new ChromeDriver();
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
	    driver.manage().window().minimize();
		Thread.sleep(5000);
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		js.executeScript("document.body.style.zoom='50%'");  // set zoom level 50%
		Thread.sleep(5000);

		js.executeScript("document.body.style.zoom='80%'");  // set zoom level 80%
		Thread.sleep(5000);
		js.executeScript("document.body.style.zoom='150%'"); 
		Thread.sleep(5000);
		driver.quit();

	}

}
