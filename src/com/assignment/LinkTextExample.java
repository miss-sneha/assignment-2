package com.assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkTextExample {
public static void main(String[] args) throws InterruptedException {
	System.setProperty("webdriver.chrome.driver", "D:\\selenium\\chromedriver-win64\\chromedriver.exe");
	WebDriver driver=new ChromeDriver();
	driver.get("https://the-internet.herokuapp.com/");
	Thread.sleep(2000);
	 driver.manage().window().maximize();
	 WebElement link1 = driver.findElement(By.linkText("Form Authentication"));
     link1.click();
     driver.navigate().back();
     WebElement link2 = driver.findElement(By.partialLinkText("Form"));
     link2.click();

     // Close browser
     driver.quit();
 
}
}
