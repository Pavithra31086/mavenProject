package com.hclTech.mavenlogin;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class testngTestcaseReport {
		 
		WebDriver driver;
		 
		ExtentReports extent;
		 
		ExtentTest test;
		 
		@BeforeSuite
		 
		public void setupReport() {
		 
			extent = testngExtentReport.getReportObject();
		}
		 
		 
		@BeforeMethod 
		public void launchBrowserk() {
			//System.setProperty("webdriver.edge.driver", "C:\\Users\\pavithrag\\Downloads\\edgedriver_win64\\msedgedriver.exe");
		    //driver = new EdgeDriver();
		    
//		    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//	        driver.manage().window().maximize();
		    ChromeOptions options=new ChromeOptions();
			options.addArguments("--disable-notifications");
			driver = new ChromeDriver (options);
			driver.get("https://www.flipkart.com");
		 
		}
		 
		@Test
		public void testCase1() {
		 
			
			test = extent.createTest("testCase1 Search Laptop");
			
			driver.findElement(By.name("q")).sendKeys("laptop");
			
			driver.findElement(By.cssSelector("button[type='submit']")).click();
		}
		 
		@Test
		public void testCase2() {
		 
			
			test = extent.createTest("testCase2 Search TV");
			
			driver.findElement(By.name("q")).sendKeys("tv");
			
			driver.findElement(By.cssSelector("button[type='submit']")).click();
		}
		 
		@AfterMethod
		 
		public void tearDown (ITestResult result) {
		 
		if (result.getStatus() == ITestResult. FAILURE) {
		 
		test.fail(result.getThrowable());
		 
		} else if (result.getStatus() == ITestResult.SUCCESS) {
		 
		test.pass("Test passed");
		 
		} else if (result.getStatus() == ITestResult.SKIP) {
		 
		test.skip("Test skipped");
		 
		}
		 
		driver.quit();
		 
		}
		 
		@AfterSuite
		 
		public void flushReport() {
		 
		extent.flush();
		 
		}
}