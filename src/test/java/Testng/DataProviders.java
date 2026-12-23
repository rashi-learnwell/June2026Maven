package Testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviders
{

	public  WebDriver driver;
	@BeforeTest
	void beforetest()
	{
		driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
	}
	
	@Test
	
	(priority=0,dataProvider= "DP" )
	void login(String user, String pswad)
	{
		driver.findElement(By.name("username")).clear();
		driver.findElement(By.name("username")).sendKeys(user);
		driver.findElement(By.name("password")).clear();
		driver.findElement(By.name("password")).sendKeys(pswad);
		driver.findElement(By.tagName("button")).click();
		boolean actual= driver.findElement(By.xpath("//p[@class='oxd-text oxd-text--p oxd-alert-content-text']")).isDisplayed();
		//Assert.assertEquals(actual, true);
		driver.navigate().refresh();
	}
	
	
	@DataProvider (name="DP")
	String[][] provide()
	  {
		String S[][]= {{"adin","admin123"},
				         {"Admin","min123"},
				         {"","admin123"},
				         {"Admin",""},
				         {"",""},
				         {"Admin","admin123"}};
		 return S;
		  
	  }
	@AfterTest
	void quit()
	{
		driver.quit();
	}
	
}
