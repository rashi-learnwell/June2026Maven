package Testng;

import org.testng.Assert;
import org.testng.annotations.*;


public class Fisttestngclass 
{
	@BeforeSuite
	
	void setup()
	{
		System.out.println("BeforeSuite");
	}

	
	@BeforeTest
	 void beforetest()
	{
		System.out.println("Beforetest");
	}
	
	
	@BeforeClass
	void beforeclass()
	{
		System.out.println("BeforeClass");
	}
	
	
	
	@Test
	(priority=0,groups= {"Smoke"})
	void Login()
	{
		System.out.println("Inside Login is failed");
		Assert.assertEquals(1, 1);
	}
	
   @Test
   (priority=5,dependsOnMethods= {"Login"},groups= {"Smoke","Sanity"})
	void Admin()
	{
		System.out.println("Inside Admin");
		Assert.assertEquals(1, 1);
	}
   
   @Test
   (priority=9,dependsOnMethods= {"Admin"},groups= {"Regression","Sanity"})
  	void AddAdmin()
  	{
  		System.out.println("Inside Add Admin");
  		Assert.assertEquals(1, 0);
  	}

   @Test
   (priority=99,dependsOnMethods= {"AddAdmin"},groups= {"Retesting","Regression"})
  	void Save()
  	{
  		System.out.println("Inside Save");
  	}
   
   @Test
   (priority=110,dependsOnMethods= {"Login","AddAdmin"},groups= {"Sanity"})
 	void Logout()
 	{
 		System.out.println("Loggedout");
 	}
}
