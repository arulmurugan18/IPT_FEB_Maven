package com.base.dataDriven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.utility.ReadExcelData;

public class Test_runner extends ReadExcelData{
	
public static void main(String[] args)  {
		
	    writeData();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		//driver.get("https://www.facebook.com");
		driver.get("https://www.youtube.com/");
		
//		String userName = ReadExcelData.getParticularRowData(4,0);
		String Search = ReadExcelData.getParticularRowData(1,2);
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys(Search);
		driver.findElement(By.xpath("//button[@title='Search']")).click();
		
//		driver.findElement(By.name("email")).sendKeys(userName);
		
//		String password = ReadExcelData.getParticularRowData(1,1);
		
//		driver.findElement(By.name("pass")).sendKeys(password);
		
		
	}

}
