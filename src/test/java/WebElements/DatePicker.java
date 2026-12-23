package WebElements;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePicker {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		
         driver.switchTo().frame(0);
		
		//Method1 : using sendkeys()
		//driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("06/06/2025"); //mm/yy//yyyy
		
		
		//Method2 : using date picker 
		driver.findElement(By.xpath("//input[@id='datepicker']")).click(); //opens date picker
		
		String year="2026";
		String month="July";
		String date="23";
		
		
				
		while(true)
		{
			String currentMonth=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();//actutal month
			String currentYear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();//actual year
					
			if(currentMonth.equals(month) && currentYear.equals(year))
				{
						break;
				}
				
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();
			
			//driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();//
			Thread.sleep(2000);
			
		}
		
  List<WebElement> allDates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr/td//a"));
		
		for(WebElement dt:allDates)
			{
				if(dt.getText().equals(date))
				{
					dt.click();
					break;
				}
				
			}	

	}

}
