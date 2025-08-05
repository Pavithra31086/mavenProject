package com.hclTech.mavenlogin;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
 
public class LaunchBrowser {
    protected WebDriver driver;
 
    @BeforeClass
    public void setUp() {
        String browser = ConfigReader.get("browser");
 
        if(browser.equalsIgnoreCase("chrome")) {
        	System.setProperty("webdriver.chrome.driver", "C:\\Users\\pavithrag\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
    		driver = new ChromeDriver();
        } else if(browser.equalsIgnoreCase("edge")) {
        	System.setProperty("webdriver.edge.driver", "C:\\Users\\pavithrag\\Downloads\\edgedriver_win64\\msedgedriver.exe");
    		driver = new EdgeDriver();
        } else {
            throw new RuntimeException("Browser not supported: " + browser);
        }
 
        // Launch URL
        driver.get(ConfigReader.get("url"));
    }
 
    @Test
    public void checkTitle() {
    	String username = ConfigReader.get("username");
    	String password = ConfigReader.get("password");
    	
    	driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys(username);
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(password);
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
    	System.out.print(driver.getTitle());
    }
    @AfterClass
    public void tearDown() {
        if(driver != null) {
            driver.quit();
        }
    }
}
