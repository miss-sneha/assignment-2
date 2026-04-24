package com.assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButtonLoop {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\selenium\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/");
		Thread.sleep(2000);
		 List<WebElement> radios = driver.findElements(By.xpath("//input[@type='radio']"));

	        // Loop through each radio button
	        for (WebElement radio : radios) {

	            // Check if enabled (Button 2 is disabled on this page)
	            if (radio.isEnabled()) {

	                radio.click();

	                // Print selected option
	                System.out.println("Selected: " + radio.getAttribute("id"));

	                Thread.sleep(2000);
	            } else {
	                System.out.println("Skipped (Disabled): " + radio.getAttribute("id"));
	            }
	        }

	        driver.quit();
	    }
}
