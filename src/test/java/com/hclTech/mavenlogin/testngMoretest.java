package com.hclTech.mavenlogin;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class testngMoretest {
	
	WebDriver driver;
	String url;
	@BeforeTest(groups= {"smoke"})
	public void launchbrowser()
	{
		System.setProperty("webdriver.edge.driver", "C:\\Users\\pavithrag\\Downloads\\edgedriver_win64\\msedgedriver.exe");
	    driver = new EdgeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		url=driver.getCurrentUrl();
	}
	
	@BeforeMethod(groups= {"smoke"})
	public void uRL() {
		driver.navigate().to(url);
	}
	
	@Test(groups= {"smoke"})
	public void testcase1() throws InterruptedException {
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("!standarduser");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secretsauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		Thread.sleep(2000);
		
	}
	@Test(groups= {"smoke"})
	public void testcase2() throws InterruptedException {
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standarduse");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secretsauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		Thread.sleep(2000);
	}
	
	@Test(groups= {"sanity"})
	public void testcase3() throws InterruptedException {
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standarduser123");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret sauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		Thread.sleep(2000);
	}
	@Test(groups= {"sanity"})
	public void testcase4() throws InterruptedException {
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("stand arduser");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("!secretsauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		Thread.sleep(2000);
	}

	@Test(groups= {"regression"})
	public void testcase5() throws InterruptedException {
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standarduser");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secretsaucer");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		Thread.sleep(2000);
	}
	
	
	@Test(groups= {"smoke","sanity","regression"})
	public void testcase6() throws InterruptedException {
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standardUser");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secretSauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		Thread.sleep(2000);
	}
	
	@Test
	public void testcase7() throws InterruptedException {
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		Thread.sleep(2000);
	}
	@AfterTest
	public void close() {
		driver.close();
	}

}
