package Resizeandfileupload;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
public class Fileupload 

{
	public static void main(String[] args) throws InterruptedException 
	{
	
	
	WebDriver driver=new ChromeDriver();
	
	driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
	driver.manage().window().maximize();
 
	Thread.sleep(5000);
	//single file upload - Day-30.txt
	driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("C:\\Users\\Rashmi Mishra\\Downloads\\Test Cases Template April 2023.xlsx - Add Employee-Orange HRM.csv");
	
	if(driver.findElement(By.xpath("//ul[@id='fileList']//li")).getText().equals("Test Cases Template April 2023.xlsx - Add Employee-Orange HRM.csv"))
	{
		System.out.println("File is sucessfully uploaded");
	}
	else
	{
		System.out.println("Upload failed.");
	}
	
	driver.navigate().refresh();
	Thread.sleep(5000);
	//Multiple files uploaded
	String file1="C:\\Users\\Rashmi Mishra\\Downloads\\Test Cases Template April 2023.xlsx - Add Employee-Orange HRM.csv";
	String file2="C:\\Users\\Rashmi Mishra\\Downloads\\Day-32.txt";
	
	driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("C:\\Users\\Rashmi Mishra\\Downloads\\Test Cases Template April 2023.xlsx - Add Employee-Orange HRM.csv"+"\n"+file2);
	
	int noOfFilesUploaded=driver.findElements(By.xpath("//ul[@id='fileList']//li")).size();
	
	
	//validation 1 - Number of files 
	if(noOfFilesUploaded==2)
	{
		System.out.println("All Files are uploaded");
	}
	else
	{
		System.out.println("Files are not uploaded or incorrect files uploaded");
	}
	
	//validate file names
	
	/*if(driver.findElement(By.xpath("//ul[@id='fileList']//li[1]")).getText().equals("Day-30.txt")
			&& driver.findElement(By.xpath("//ul[@id='fileList']//li[2]")).getText().equals("test.png"))
	{
		System.out.println("File names matching..");
	}
	else
	{
		System.out.println("Files are not not matching.");
     }*/
	}
}
