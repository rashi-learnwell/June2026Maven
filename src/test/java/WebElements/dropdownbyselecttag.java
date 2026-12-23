package WebElements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class dropdownbyselecttag {

	public static void main(String[] args) throws InterruptedException {
		 WebDriver driver= new ChromeDriver();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		 driver.manage().window().maximize();
		 driver.get("https://www.facebook.com/");
		 driver.findElement(By.xpath("//span[normalize-space()='Create new account']")).click();
		 
		 driver.findElement(By.xpath("//label[normalize-space()='First name']")).click();
		 driver.findElement(By.xpath("//label[normalize-space()='First name']")).sendKeys("Rashi");
		 driver.findElement(By.xpath("//label[normalize-space()='Surname']")).sendKeys("Rashi");
	
		// driver.findElement(By.name("firstname")).sendKeys("Rashi");
		// driver.findElement(By.name("lastname")).sendKeys("Mishra");
		// driver.findElement(By.name("reg_email__")).sendKeys("rashi.learnwell@gmail.com");
		// driver.findElement(By.name("reg_email_confirmation__")).sendKeys("rashi.learnwell@gmail.com");
		// driver.findElement(By.name("reg_passwd__")).sendKeys("Rashi@123#");
		/* WebElement dob=driver.findElement(By.xpath("//select[@id='day']"));
		 
		 Select drodwndob= new Select(dob);
		 drodwndob.selectByIndex(9);
		// drodwndob.selectByVisibleText("19");
		 drodwndob.selectByValue("19");
		 
		 Thread.sleep(2000);
		 //driver.findElement(By.id("day")).sendKeys("19");
		 Select monthdropdown= new Select(driver.findElement(By.name("birthday_month")));
		 
		 monthdropdown.selectByIndex(3);
		 Thread.sleep(2000);
		// driver.findElement(By.name("birthday_month")).sendKeys("Apr");
		 driver.findElement(By.name("birthday_year")).sendKeys("1985");*/
		 
	}

}
