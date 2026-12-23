package AlertsFrameAndScroll.copy;
import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAlert {

	public static void main(String[] args) throws InterruptedException 
	{
         WebDriver driver=new ChromeDriver();
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		
		/*//1) Normal alert with OK button
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click(); // opens alert box
		Thread.sleep(5000);
		
		//Alert myalert=driver.switchTo().alert();
		//myalert.accept();
		driver.switchTo().alert().accept();*/
		
		
		//2) confirmation Alert - OK & Cancel
		//driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();// opens alert
		//Thread.sleep(5000);
		
		//driver.switchTo().alert().accept();  // close alert window using OK button
		//driver.switchTo().alert().dismiss();  // close alert window using Cancel button
		
		//3) Prompt alert- Input box 
		
	driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click(); //opens alert
     Thread.sleep(5000);
		
		
    Alert myalert=driver.switchTo().alert();
			
		
	System.out.println("Text msg on alert:"+myalert.getText()); //I am a JS prompt
	
	myalert.sendKeys("john");
		myalert.accept();
		
		String res=driver.findElement(By.xpath("//p[@id='result']")).getText();
		
		
		if(res.contains("John"))
		{
			System.out.println("test passed");
		}
		else
		{
			System.out.println("test failed");
		}
		// TODO Auto-generated method stub*/

	}

}
