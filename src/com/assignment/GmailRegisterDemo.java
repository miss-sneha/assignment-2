package com.assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GmailRegisterDemo {
	 public static void main(String[] args) throws InterruptedException {

	        System.setProperty("webdriver.chrome.driver","D:\\selenium\\chromedriver-win64\\chromedriver.exe");
	        WebDriver driver = new ChromeDriver();
	        driver.get("https://accounts.google.com/signup");
	        driver.manage().window().maximize();
	        Thread.sleep(2000);
	        
	        driver.findElement(By.id("firstName")).sendKeys("Sneha");
	        driver.findElement(By.id("lastName")).sendKeys("Nikhare");
	        driver.findElement(By.id("username")).sendKeys("sneha123test");
	        driver.findElement(By.name("Passwd")).sendKeys("Test@123");
	        driver.findElement(By.name("ConfirmPasswd")).sendKeys("Test@123");
	        Thread.sleep(2000);

	        driver.findElement(By.xpath("//span[text()='Next']")).click();
	        Thread.sleep(5000);
	        
	        driver.quit();
	    }
}
