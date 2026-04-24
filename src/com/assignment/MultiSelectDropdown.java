package com.assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelectDropdown {
public static void main(String[] args) throws InterruptedException {
	System.setProperty("webdriver.chrome.driver", "D:\\selenium\\chromedriver-win64\\chromedriver.exe");
	WebDriver driver=new ChromeDriver();
	driver.get("https://the-internet.herokuapp.com/");
	Thread.sleep(2000);
	driver.manage().window().maximize();
	WebElement dropdownElement = driver.findElement(By.id("dropdown"));

    Select select = new Select(dropdownElement);

   
    if (select.isMultiple()) {

        select.selectByVisibleText("Option 1");
        select.selectByVisibleText("Option 2");
        List<WebElement> selected = select.getAllSelectedOptions();
        for (WebElement option : selected) {
            System.out.println(option.getText());
        }
        select.deselectAll();

    } else {
        System.out.println("Dropdown is not multi-select");
    }

    driver.quit();
}
}
