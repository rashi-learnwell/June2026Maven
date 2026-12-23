package DataDriven;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.util.Scanner;


public class Writedata {

	public static void main(String[] args) throws IOException 
	{
       FileOutputStream file=new FileOutputStream("F:\\5D Solutions Automation scripts\\JuneMaven\\src\\test\\java\\DataDriven\\Datafile\\Excell.xlsx"); 
	
		XSSFWorkbook workbook=new XSSFWorkbook();
		
		XSSFSheet sheet=workbook.createSheet();
		
		//Creating rows, cells and update data without loop
		//XSSFRow row1=sheet.createRow(0);
				
		/*XSSFRow row2=sheet.createRow(1);
		
		row2.createCell(3).setCellValue("Rashi");
		System.out.println("Data Added");
		/*row1.createCell(0).setCellValue("Name");
		row1.createCell(1).setCellValue("English");
		row1.createCell(2).setCellValue("Spanish");
		 System.out.println("Row 1 data added");		
		XSSFRow row2=sheet.createRow(1);
		
		row2.createCell(0).setCellValue("Rashi");
		row2.createCell(1).setCellValue("60");
		row2.createCell(2).setCellValue("80");
		
		System.out.println("Data Added");
		workbook.write(file);
		workbook.close();
		file.close();*/
		//creating rows, cells and update data using loop
		
		Scanner sc=new Scanner(System.in);
		
		for(int r=0;r<=3;r++)
		{
			XSSFRow currentrow=sheet.createRow(r);
						
			for(int c=0;c<2;c++)
			{
				//currentrow.createCell(c).setCellValue("welcome");
				
				System.out.println("Enter a value:");
				String value=sc.next();
				currentrow.createCell(c).setCellValue(value);
				
			}
			System.out.println("Writing done for row");
		}
		
			
		workbook.write(file);
		workbook.close();
		file.close();
		
		
		System.out.println("Writing is done!!!!");
	}
	

}
