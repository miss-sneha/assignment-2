package com.assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookLogoXPath {
	 public static void main(String[] args) {

	        WebDriver driver = new ChromeDriver();

	        
	        driver.get("https://www.facebook.com/");
	        driver.manage().window().maximize();

	        
	        driver.findElement(By.xpath("//a[@title='Go to Facebook Home']")).click();

	        System.out.println("Facebook logo accessed successfully");

	        driver.quit();
	    }
}
