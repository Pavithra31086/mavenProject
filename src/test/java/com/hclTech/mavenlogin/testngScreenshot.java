package com.hclTech.mavenlogin;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class testngScreenshot {
	
	  public static void main(String[] args) {
		  System.setProperty("webdriver.chrome.driver", "C:\\Users\\pavithrag\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			
			WebDriver driver = new ChromeDriver();
	 
	        try {
	            driver.get("https://www.example.com");
	 
	            // Take screenshot
	            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	 
	            // Generate timestamp
	            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
	 
//	            file path with timestamp
	            String filePath = "C:\\Users\\pavithrag\\OneDrive - HCL TECHNOLOGIES LIMITED\\Pictures\\Screenshots" + timestamp + ".png";
	 
	            // Save screenshot
	            FileUtils.copyFile(src, new File(filePath));
	 
	            System.out.println("Screenshot saved successfully at: " + filePath);
	        } catch (IOException e) {
	            System.out.println("Failed to save screenshot.");
	            e.printStackTrace();
	        } finally {
	            driver.quit();
	        }
	    }

}
