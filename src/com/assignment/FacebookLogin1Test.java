package com.assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FacebookLogin1Test {
	WebDriver driver;

	@BeforeMethod
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "D:\\selenium\\chromedriver-win64\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.get("https://www.facebook.com/");
        driver.manage().window().maximize();
    }

	@Test
    public void loginTest() throws InterruptedException {

        driver.findElement(By.id("email")).sendKeys("your_email");

        driver.findElement(By.id("pass")).sendKeys("your_password");

        driver.findElement(By.name("login")).click();

        Thread.sleep(5000); // wait to observe result
    }

	  @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
