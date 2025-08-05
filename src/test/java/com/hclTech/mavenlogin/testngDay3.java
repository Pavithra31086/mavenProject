package com.hclTech.mavenlogin;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class testngDay3 {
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
	public void testcase1() throws InterruptedException {
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("!standarduser");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secretsauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		System.out.println("testcase1");
		Thread.sleep(2000);
	}
	@Test(dependsOnMethods= {"testcase1"})
	public void testcase2() throws InterruptedException {
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standarduse");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secretsauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		System.out.println("testcase2");
		Thread.sleep(2000);
	}
	
	@Test(dependsOnMethods= {"testcase2"})
	public void testcase3() throws InterruptedException {
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standarduser123");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret sauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		System.out.println("testcase3");
		Thread.sleep(2000);
	}
	@Test(dependsOnMethods= {"testcase3"})
	public void testcase4() throws InterruptedException {
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		System.out.println("testcase4");
		Thread.sleep(2000);
	}
	@AfterMethod
	public void close() {
		driver.close();
		
	}

}
