package com.assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class FacebookLoginParameterTest {
	WebDriver driver;

    @BeforeMethod
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
    }

    @Test
    @Parameters({"email", "password"})
    public void loginTest(String email, String password) throws InterruptedException {

        // Enter Email
        driver.findElement(By.id("email")).sendKeys(email);

        // Enter Password
        driver.findElement(By.id("pass")).sendKeys(password);

        // Click Login
        driver.findElement(By.name("login")).click();

        Thread.sleep(5000); // wait for result
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
