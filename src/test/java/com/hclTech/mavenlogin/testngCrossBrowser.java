package com.hclTech.mavenlogin;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class testngCrossBrowser {
	WebDriver driver;
	
	@Parameters("browser")
	@BeforeClass	 
	public void setup(String browser) {
	 
	if (browser.equalsIgnoreCase("chrome"))
	{ 
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\pavithrag\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();	 
	} 
	else if (browser.equalsIgnoreCase("firefox")) 
	{
		System.setProperty("webdriver", "null");
		driver = new FirefoxDriver();
	}
	else if (browser.equalsIgnoreCase("edge")) 
	{
		System.setProperty("webdriver.edge.driver", "C:\\Users\\pavithrag\\Downloads\\edgedriver_win64\\msedgedriver.exe");
		driver = new EdgeDriver(); 
	} 
	else 
	{
		throw new IllegalArgumentException("Browser not supported");
	}
		driver.manage().window().maximize();
	 
	}
	 
	@Test
	public void openApp() {
		driver.get("https://example.com");
		System.out.println("Title: " + driver.getTitle());
	 
	}
	 
	@AfterClass 
	public void tearDown() {
			driver.quit();
	}
	 

}
