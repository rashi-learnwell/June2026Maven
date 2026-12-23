package BrowsersCommand;

import java.util.Scanner;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.*;

public class Multiplebrowsers {

	public static void main(String[] args) 
	
	{
		/* WebDriver driver= new ChromeDriver();
    	 driver.manage().window().maximize();
    	 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    	 

    	 WebDriver driver1= new EdgeDriver();
    	 driver1.manage().window().maximize();
    	 driver1.get("https://reqres.in/");*/
	
		Scanner sc= new Scanner(System.in);

         System.out.println("Enter the browser name");
         
         String browser= sc.next();
         
         if (browser.equalsIgnoreCase("chrome"))
         {
        	 WebDriver driver= new ChromeDriver();
        	 driver.manage().window().maximize();
        	 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
         }
         
         else if ( browser.equalsIgnoreCase("edge"))
         {
        	 WebDriver driver= new EdgeDriver();
        	 driver.manage().window().maximize();
        	 driver.get("https://reqres.in/");
         }
         
         else 
        	 
         {
        	 System.out.println("Invalid browser name");
         }

	}

}
