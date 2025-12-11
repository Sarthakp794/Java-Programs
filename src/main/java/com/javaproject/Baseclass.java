package com.javaproject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeSuite;

public class Baseclass {
	
	WebDriver driver;
	
	@BeforeSuite
	public void Launchbrowser() {
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		System.out.println("Driver launched successfully");
		
	}

}