package com.assignment;



import java.sql.Driver;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertHandling {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\selenium\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/");
		Thread.sleep(2000);
	
	        
	        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
	        Alert alert1 = driver.switchTo().alert();
	        System.out.println("Alert Text: " + alert1.getText());
	        alert1.accept();  // Click OK

	        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
	        Alert alert2 = driver.switchTo().alert();
	        alert2.dismiss();  // Click Cancel
	        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
	        Alert alert3 = driver.switchTo().alert();
	        alert3.sendKeys("Hello Selenium");
	        alert3.accept();

	        driver.quit();
	    }
	}

