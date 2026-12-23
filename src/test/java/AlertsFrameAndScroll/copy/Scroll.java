package AlertsFrameAndScroll.copy;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;

public class Scroll {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://jqueryui.com/datepicker/");
		
		JavascriptExecutor Js= (JavascriptExecutor)driver;
		
		// Scroll by Pixel
		Thread.sleep(5000);
		
	//	Js.executeAsyncScript("window.scrollBy(0,1000);");
		
		//Thread.sleep(5000);
		
		//Js.executeAsyncScript("window.scrollBy(0,-1000);");
		
		
		
	WebElement script= driver.findElement(By.linkText("Easing"));

		
        //Scrollupto element
            //   Js.executeScript("arguments[0].scrollIntoView(true);",script);

		
		// scroll down till end of the page/document
		Js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
	//System.out.println(Js.executeScript("return window.pageYOffset;"));
				
		Thread.sleep(3000);
				
	    // go back to initial position
	   Js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
	   
	   Thread.sleep(3000);
	   
	   driver.quit();
	//	driver.navigate().back();
		
		
	

	}

}
