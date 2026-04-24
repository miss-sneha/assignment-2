package com.assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\selenium\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Register.html");
		Thread.sleep(2000);
		WebElement widgetsMenu = driver.findElement(By.xpath("//a[contains(text(),'Widgets')]"));

		// Create an object of Actions class
		Actions action = new Actions(driver);

		// moveToElement() is used for Mouse Hover
		action.moveToElement(widgetsMenu).perform();

		// Now you can click a sub-menu item, like 'Accordion'
		WebElement accordion = driver.findElement(By.xpath("//a[contains(text(),'Accordion')]"));
		accordion.click();
}
}
