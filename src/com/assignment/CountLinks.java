package com.assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CountLinks {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\selenium\\chromedriver-win64\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://qavbox.github.io/demo/webtable/");
    	Thread.sleep(2000);
    	
        List<WebElement> links = driver.findElements(By.tagName("a"));

        // Print total count
        System.out.println("Total hyperlinks: " + links.size());

        driver.quit();
    }
}
