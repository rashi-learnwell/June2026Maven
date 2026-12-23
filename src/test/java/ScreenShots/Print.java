package ScreenShots;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Print {

	public static void main(String[] args) throws IOException, InterruptedException {
			WebDriver driver= new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			Thread.sleep(5000);
			TakesScreenshot ts= (TakesScreenshot) driver;
			
			File login= ts.getScreenshotAs(OutputType.FILE);
			
			File trg= new File("F:\\5D Solutions Automation scripts\\JuneMaven\\src\\test\\java\\ScreenShots\\Screencapture\\Click.png");
			
			FileUtils.copyFile(login,trg);
			driver.findElement(By.name("username")).clear();
    		driver.findElement(By.name("username")).sendKeys("Admin");
    		driver.findElement(By.name("password")).clear();
    		driver.findElement(By.name("password")).sendKeys("dmin");
    		driver.findElement(By.xpath("//button[@type='submit']")).click();
    		
    		Thread.sleep(5000);
    		
    		
    		WebElement invalid=driver.findElement(By.className("orangehrm-login-error"));
    		File inv= invalid.getScreenshotAs(OutputType.FILE);
    		
    		File trg1= new File("F:\\5D Solutions Automation scripts\\JuneMaven\\src\\test\\java\\ScreenShots\\Screencapture\\invalid.png");
    		FileUtils.copyFile(inv,trg1);
    		
			
			WebElement signin= driver.findElement(By.xpath("//div[@class='orangehrm-login-form']"));
			
			File scr= signin.getScreenshotAs(OutputType.FILE);
			File trg2= new File("F:\\5D Solutions Automation scripts\\JuneMaven\\src\\test\\java\\ScreenShots\\Screencapture\\Loginform.png");
			FileUtils.copyFile(scr,trg2);
			
			
            WebElement loginbutton= driver.findElement(By.xpath("//button[@type='submit']"));
			
			File log= loginbutton.getScreenshotAs(OutputType.FILE);
			File trg3= new File("F:\\5D Solutions Automation scripts\\JuneMaven\\src\\test\\java\\ScreenShots\\Screencapture\\Loginbtn.png");
			FileUtils.copyFile(log,trg3);
			driver.quit();

	}
	//nb-card-body
}
