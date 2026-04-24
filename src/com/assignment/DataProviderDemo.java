package com.assignment;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDemo {
	// Step 1: Create DataProvider
    @DataProvider(name = "loginData")
    public Object[][] getData() {

        return new Object[][] {
            {"user1", "pass1"},
            {"user2", "pass2"},
            {"user3", "pass3"}
        };
    }

    // Step 2: Use DataProvider in Test
    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password) {

        System.out.println("Username: " + username + " | Password: " + password);
    }
}
