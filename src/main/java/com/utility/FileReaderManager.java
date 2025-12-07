package com.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import dev.failsafe.internal.util.Assert;

public class FileReaderManager {
	
	private static FileInputStream fileInputStream;
	private static Properties properties;
	
	public static void main(String[] args) throws IOException {
		System.out.println(getDataProprty("browser"));
	}
	
	public static String getDataProprty(String dataValue) throws IOException
	{
		setupProperty();
		String property = properties.getProperty(dataValue);
		return property;
		
	}
	private static void setupProperty() throws IOException
	{
		File file = new File("E:\\java app and library\\Maven_Project\\src\\main\\resources\\TestData.properties");
		try {
			fileInputStream = new FileInputStream(file);
			properties = new Properties();
			properties.load(fileInputStream);
		}catch (Exception e) {
			Assert.notNull("ERROR: OCCUR DURING LOADING", "ERROR: OCCUR DURING READING");
		}
	}
	
	
	
}
