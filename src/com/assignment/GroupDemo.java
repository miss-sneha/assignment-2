package com.assignment;

import org.testng.annotations.Test;

public class GroupDemo {
	@Test(groups = {"smoke"})
    public void test1() {
        System.out.println("Smoke Test 1");
    }

    @Test(groups = {"smoke"})
    public void test2() {
        System.out.println("Smoke Test 2");
    }

    @Test(groups = {"regression"})
    public void test3() {
        System.out.println("Regression Test 1");
    }

    @Test(groups = {"regression"})
    public void test4() {
        System.out.println("Regression Test 2");
    }

    @Test(groups = {"smoke", "regression"})
    public void test5() {
        System.out.println("Smoke + Regression Test");
    }
}
