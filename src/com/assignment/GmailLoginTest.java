package com.assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class GmailLoginTest {
	 WebDriver driver;

	    @BeforeTest
	    public void setUp() {
	        System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://accounts.google.com/");
	    }

	    @Test
	    public void loginTest() throws InterruptedException {

	        // Enter Email
	        driver.findElement(By.id("identifierId"))
	              .sendKeys("your_email@gmail.com");

	        // Click Next
	        driver.findElement(By.xpath("//span[text()='Next']")).click();

	        Thread.sleep(3000);

	        // Enter Password
	        driver.findElement(By.name("Passwd"))
	              .sendKeys("your_password");

	        // Click Next
	        driver.findElement(By.xpath("//span[text()='Next']")).click();

	        Thread.sleep(5000); // wait to observe result
	    }

	    @AfterTest
	    public void tearDown() {
	        driver.quit();
	    }
}
