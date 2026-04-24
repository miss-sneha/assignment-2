package com.assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownDemo {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\selenium\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Register.html");
		Thread.sleep(2000);
		 WebElement skills = driver.findElement(By.id("Skills"));

	        // Create Select class object
	        Select s = new Select(skills);

	        // Select by visible text
	        s.selectByVisibleText("Java");

	        System.out.println("Dropdown selected successfully");

	        driver.quit();
	    }
}
