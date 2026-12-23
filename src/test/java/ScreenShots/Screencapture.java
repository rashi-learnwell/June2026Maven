package ScreenShots;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screencapture {

	public static void main(String[] args) throws InterruptedException, IOException
	
	{

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://demo.nopcommerce.com/register");
		Thread.sleep(5000);
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		File sourcefile=ts.getScreenshotAs(OutputType.FILE);
		File trg= new File("F:\\5D Solutions Automation scripts\\DecMavenProject\\src\\test\\resources\\Screenshots\\fullpage.png");
		FileUtils.copyFile(sourcefile,trg);


		WebElement grid= driver.findElement(By.xpath("//nav[@class='menu-container menu-dropdown']"));
		File srcf=grid.getScreenshotAs(OutputType.FILE);
		File trg1= new File("F:\\5D Solutions Automation scripts\\DecMavenProject\\src\\test\\resources\\Screenshots\\fgrid.png");
		FileUtils.copyFile(srcf,trg1);
		
		WebElement fname= driver.findElement(By.xpath("(//div[@class='inputs'])[2]"));
		File srcs=fname.getScreenshotAs(OutputType.FILE);
		File trg2= new File("F:\\5D Solutions Automation scripts\\DecMavenProject\\src\\test\\resources\\Screenshots\\name.png");
		FileUtils.copyFile(srcs,trg2);
		
	}

}
