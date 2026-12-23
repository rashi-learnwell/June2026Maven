package BrowsersCommand;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Getcommand

{
	
	public static void main( String args[]) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
		//String title=driver.getTitle();
	//	System.out.println(title);
		
		
		
		System.out.println(driver.getPageSource());
		/*System.out.println(driver.getWindowHandle()); 
		
				
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		System.out.println(driver.getWindowHandle());
		
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://www.purnadata.in/PurnaDemo/");
		Thread.sleep(2000);
		System.out.println(driver.getWindowHandle());
		Set <String> Windids= driver.getWindowHandles();
		
		List <String> windowlist= new ArrayList(Windids);
		
		String wind1=windowlist.get(0);
		String wind2=windowlist.get(1);
		String wind3=windowlist.get(2);
		
		driver.switchTo().window(wind1);
		Thread.sleep(2000);
		driver.switchTo().window(wind2);
		Thread.sleep(2000);
		driver.switchTo().window(wind3);
		
		//System.out.println(driver.getWindowHandle());
		/*if (title.equals("OrangeHRM"))
		{
			System.out.println("Correct title");
		}
		
		else
			
			System.out.println("Invalid title");
		
		Thread.sleep(3000);*/
		//System.out.println(driver.getPageSource());
		
		//driver.close();
		//driver.quit(); driver.switchTo().newWindow(WindowType.TAB);
		//Thread.sleep(5000);
		//driver.close();
		//driver.quit();
	}

}
