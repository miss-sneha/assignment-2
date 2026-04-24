package com.assignment;

	import org.junit.Assert;
import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver; // Import for the assertion // Import for @Test

	public class FacebookLoginTest {
	   
	    public static void main(String[] args) {  
	        // Set the path to your chromedriver
	        System.setProperty("webdriver.chrome.driver", "D:\\selenium\\chromedriver-win64\\chromedriver.exe");
	        
	        WebDriver driver = new ChromeDriver();
	        driver.get("https://www.facebook.com/");
	        driver.findElement(By.id("email")).sendKeys("test@gmail.com");

	        driver.findElement(By.id("pass")).sendKeys("123456");
	        driver.findElement(By.name("login")).click();
	        boolean isErrorDisplayed = driver.getPageSource().contains("incorrect");
	       
	        Assert.assertTrue(isErrorDisplayed);

	        driver.quit();
	    }
	}
	
