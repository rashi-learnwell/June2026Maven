package DataDriven;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;  

public class Readdata {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	

	    // Opening the File
		FileInputStream File= new FileInputStream ("F:\\5D Solutions Automation scripts\\JuneMaven\\src\\test\\java\\DataDriven\\Datafile\\Excel.xlsx");
		//FileOutputStream File1= new FileInputStream ("F:\\5D Solutions Automation scripts\\Julymaven\\src\\test\\java\\DataDriven\\Datafile\\Excel.xlsx");
		//FileInputStream File1= new FileInputStream(System.getProperty(("user.dir")+("\\Datafile\\Excel.xlsx")));
		// to get work book
		
		// Opening the Workbook
        XSSFWorkbook book= new  XSSFWorkbook(File);
        
        // to get Sheet
        XSSFSheet sheet= book.getSheet("Sheet1");
        
        // find number of rows and cell
        
        int row= sheet.getLastRowNum();
        
        
        int cell= sheet.getRow(0).getLastCellNum();
        
        System.out.println("number of rows are"+ row); //6
        System.out.println("number of cells are"+ cell); //2
        
        // to read the data from excel and pass to application
        
       for( int i=1; i<row;i++)
        {   
        	XSSFRow currentrow= sheet.getRow(i);
        	
        	for(int j=0;j<cell;j++)
        	{
        		XSSFCell user= currentrow.getCell(j);
        		//String Value= user.toString();
        		j=j+1;
        		XSSFCell pass= currentrow.getCell(j); 
        		//System.out.print(user.toString()+ "           ");
            	//	System.out.println(pass.toString());
            		driver.findElement(By.name("username")).clear();
            		driver.findElement(By.name("username")).sendKeys(user.toString());
            		Thread.sleep(2000);
            		driver.findElement(By.name("password")).clear();
            		driver.findElement(By.name("password")).sendKeys(pass.toString());
            		Thread.sleep(2000);
            		driver.findElement(By.xpath("//button[@type='submit']")).click();
            		Thread.sleep(2000);
            		
        		      driver.navigate().refresh();
        		    
        		j=j+1;
        		      
        		    
        		    	  
        	//System.out.print(user.toString()+ "           ");
        	//	System.out.println(pass.toString());
        	
        	}
        	//System.out.println();
        }
       book.close();
       File.close();
       driver.quit();
	}
	
}
