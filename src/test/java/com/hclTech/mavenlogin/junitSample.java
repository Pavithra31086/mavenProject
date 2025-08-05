package com.hclTech.mavenlogin;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;

public class junitSample {

	WebDriver driver;
	@BeforeEach
	public void launchBrowser() {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\pavithrag\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	    driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		junitSample js = new junitSample();
		js.testcase1(driver);
		js.testcase2(driver);
		//js.close();
		
	}
	@Test
	public void testcase1(WebDriver driver)
	{
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("admin");
	}
	@Test
	public void testcase2(WebDriver driver)
	{
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("pavi");
	}
//	@AfterTest
//	public void close()
//	{
//		driver.close();
//	}
	
	
	
}
