package org.example.stepDefinitions;


import org.testng.annotations.Test;

public class TestClass {


    @Test(
            enabled = true,
            priority = 1,
            groups = {"smoke", "regression"}
    )
    public void start(){
        System.out.println("start");
    }

    @Test(priority = 4)
    public static void test1(){
        System.out.println("Test 1 runs");
    }
    @Test(priority = 3, dependsOnMethods = {"test3","test1"})
    public static void test2(){
        System.out.println("Test 2 runs");
    }
    @Test(enabled = true, priority = 2)
    public static void test3(){
        System.out.println("Test 3 runs");
    }

}
