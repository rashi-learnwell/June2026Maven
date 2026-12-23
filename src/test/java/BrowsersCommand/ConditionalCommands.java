package BrowsersCommand;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;

//import WebdriverCommands.WebElement;
public class ConditionalCommands {

	public static void main(String[] args) throws InterruptedException 
	{
		// Conditionalcommands isdisplayed,isenabled, isselected
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		/* driver.get("https://demo.nopcommerce.com/register");
		 
		 Thread.sleep(7000);
		  
		 //boolean display= driver.findElement(By.xpath("//input[@id='small-searchterms']")).isDisplayed();
		 boolean display= driver.findElement(By.xpath("//input[@id='small-searchterms']")).isDisplayed();
		 
		 System.out.println(display);
         
         if (display==true)
         {
       	  System.out.println("Searchbox  is present");
       	  Thread.sleep(2000);
          driver.findElement(By.xpath("//input[@id='small-searchterms']")).click();
          Thread.sleep(2000);
       	 driver.findElement(By.xpath("//input[@id='small-searchterms']")).sendKeys("Test");
       	Thread.sleep(2000);
         }
         
         else
       	 System.out.println("Searchbox is not present, build is not stable");
         
         boolean select=driver.findElement(By.xpath("//input[@value='M']")).isSelected();
         ////input[@value='M' ]
       System.out.println(select);
         
         if (select==true)
         { System.out.println("Gender Male is selected");
         Thread.sleep(2000);}
         else
         { System.out.println("Gender male is not selected");
         Thread.sleep(2000);}
         
         driver.findElement(By.xpath("//input[@value='M']")).click();
         Thread.sleep(2000);
         boolean select1=driver.findElement(By.xpath("//input[@value='M']")).isSelected();
         
         System.out.println(select1);
           
           if (select1==true)
         	  System.out.println("Gender male is selected");
           else
         	  System.out.println("Gender male is not selected");
           Thread.sleep(2000);
          System.out.println(driver.findElement(By.xpath("//input[@id='small-searchterms']")).isEnabled());
           driver.quit();*/
           
          // driver.switchTo().newWindow(WindowType.TAB);
           driver.get("https://demoqa.com/radio-button");
           //Thread.sleep(10000);
           
           try {
        	   boolean displayed=driver.findElement(By.xpath("//img[@src='/assets/Toolsqa-DZdwt2ul.jpg']")).isDisplayed();
               System.out.println(displayed);
               boolean select=driver.findElement(By.xpath("//input[@id='yesRadio']")).isSelected();
               System.out.println(select);
               driver.findElement(By.xpath("//input[@id='yesRadio']")).click();
               boolean select1=driver.findElement(By.xpath("//input[@id='yesRadio']")).isSelected();
               System.out.println(select1);
               boolean enable=driver.findElement(By.xpath("//input[@id='noRadio']")).isEnabled();
               System.out.println(enable);
             }
            catch (Exception e)
           {
            	System.out.println(e);
           }
          // boolean enb=driver.findElement(By.xpath("//label[@for='noRadio']")).isEnabled();
           
          // System.out.println(enb);
		

	}

}
