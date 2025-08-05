package com.hclTech.mavenlogin;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class testngSample2 {
	WebDriver driver;
	@BeforeSuite
	public void launchbrowser()
	{
		System.setProperty("webdriver.edge.driver", "C:\\Users\\pavithrag\\Downloads\\edgedriver_win64\\msedgedriver.exe");
	    driver = new EdgeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}
	@Test(enabled=false)
	public void testcase1() throws InterruptedException
	{
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		Thread.sleep(2000);
	}
	@Ignore
	public void testcase2() throws InterruptedException
	{
		driver.findElement(By.xpath("//*[@id=\"item_4_img_link\"]/img")).click();
		Thread.sleep(2000);
		
	}
	@Test(enabled=true)
	public void testcase3() throws InterruptedException
	{
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		Thread.sleep(2000);
	}
	@AfterSuite
	public void close() {
		driver.close();
	}

}
