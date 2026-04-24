package com.assignment;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertHandling2 {
public static void main(String[] args) throws InterruptedException {
	System.setProperty("webdriver.chrome.driver", "D:\\selenium\\chromedriver-win64\\chromedriver.exe");
	WebDriver driver=new ChromeDriver();
	driver.get("https://demo.automationtesting.in/Alerts.html");
	Thread.sleep(2000);
		
		WebDriver driver2 = new ChromeDriver();
		driver.manage().window().maximize();
		
		try {

			driver.get("https://demo.automationtesting.in/Alerts.html");

			//SCENARIO 1: ALERT WITH OK
			driver.findElement(By.xpath("//a[contains(text(),'Alert with OK ')]")).click();
			driver.findElement(By.cssSelector("button.btn-danger")).click();
			
			Alert simpleAlert = driver.switchTo().alert();
			System.out.println("Simple Alert Text: " + simpleAlert.getText());
			simpleAlert.accept(); // Clicks OK
			
			Thread.sleep(1000); // Small pause to see the action

			// SCENARIO 2: ALERT WITH OK & CANCEL (Your Screenshot)
			driver.findElement(By.xpath("//a[contains(text(),'Alert with OK & Cancel')]")).click();
			driver.findElement(By.cssSelector("button.btn-primary")).click();
			
			Alert confirmAlert = driver.switchTo().alert();
			System.out.println("Confirm Alert Text: " + confirmAlert.getText());
			confirmAlert.dismiss(); // Clicks Cancel
		
			String result = driver.findElement(By.id("confirmdemo")).getText();
			System.out.println("Page Result: " + result);

// SCENARIO 3: ALERT WITH TEXTBOX (PROMPT) 
			driver.findElement(By.xpath("//a[contains(text(),'Alert with Textbox')]")).click();
			driver.findElement(By.cssSelector("button.btn-info")).click();
			
			Alert promptAlert = driver.switchTo().alert();
			promptAlert.sendKeys("Sneha"); // Entering text into alert
			promptAlert.accept();
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			Thread.sleep(3000);
			driver.quit();
		}
	}
}
