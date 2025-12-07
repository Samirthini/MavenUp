package com.runner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.utility.ReadExcelData;

public class TestClassExcel extends ReadExcelData  {
	public static void main(String[] args)  {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.youtube.com/");
		String name = ReadExcelData.readParticularData(0,0);
		driver.findElement(By.xpath("//input[@name='search_query']")).sendKeys(name);
		driver.findElement(By.xpath("//button[@class='ytSearchboxComponentSearchButton']")).click();
				
	}
}
