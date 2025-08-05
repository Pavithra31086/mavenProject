package com.hclTech.mavenlogin;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class testngParameters {
	WebDriver driver;
	@BeforeMethod
	public void launchbrowser()
	{
		System.setProperty("webdriver.edge.driver", "C:\\Users\\pavithrag\\Downloads\\edgedriver_win64\\msedgedriver.exe");
	    driver = new EdgeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	@Parameters({"username","password"})
	public void login(String username,String password) throws InterruptedException {
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys(username);
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(password);
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		Thread.sleep(1000);
		
	} 
//	@Test(expectedExceptions=ArithmeticException.class)
//	public void divideByZero() {
//		int result = 1/0;
//		System.out.print(result);
//	}
	
	@AfterMethod
	public void close() {
		driver.close();
	}
}
