package com.hclTech.mavenlogin;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	private static Properties properties;
	
	public static void loadProperties() {
		try {
			FileInputStream fis = new FileInputStream("C:\\Users\\pavithrag\\eclipse-workspace\\mavenlogin\\src\\test\\resources\\config.properties");
			properties = new Properties();
			properties.load(fis);
			}catch(IOException e) {
				System.out.print("Failed to load config file: "+e.getMessage());
			}
	}
public static String get(String key) {
	if(properties==null) {
		loadProperties();
	}
	return properties.getProperty(key);
}
}
