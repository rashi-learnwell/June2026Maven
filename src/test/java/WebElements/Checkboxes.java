package WebElements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;

public class Checkboxes {

	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();
      driver.get("https://www.htmlelements.com/demos/listbox/overview/");
		
		driver.findElement(By.cssSelector("input[placeholder='Search demos..']")).sendKeys("check");
		
		driver.findElement(By.linkText("Checkboxes")).click();
		
		WebElement Frame= driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
		driver.switchTo().frame(Frame);

		List <WebElement> check=driver.findElements(By.xpath("//span[@class='smart-content-label']"));
		
		for (int i=0;i<check.size();i++)
		{
			check.get(i).click();
			Thread.sleep(2000);
		}
		//driver.findElement(By.xpath("//span[@class='smart-content-label' and contains (text(),'Americano')]")).click();
		
	   /* driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    driver.findElement(By.name("username")).sendKeys("Admin");
	    driver.findElement(By.xpath("//input[@type='password']")).sendKeys("admin123");
	    driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']")).click();
	    driver.findElement(By.linkText("Admin")).click();
	    driver.findElement(By.xpath("//span[@class='oxd-topbar-body-nav-tab-item' and contains(text(),'Qualifications ')]")).click();
	    driver.findElement(By.xpath("//a[@class='oxd-topbar-body-nav-tab-link' and contains(text(),'Education')] ")).click();
	    List<WebElement> check= driver.findElements(By.xpath("//i[@class='oxd-icon bi-check oxd-checkbox-input-icon']"));
	    for(int i=1;i<check.size();i++)
	    {
	    check.get(i).click();
	    Thread.sleep(2000);
	    }
	    
	    Thread.sleep(4000);
	    driver.quit(); */
		
	  //span[@class='smart-content-label' and contains (text(),'Americano')]
	}

}
