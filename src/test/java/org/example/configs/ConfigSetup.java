package org.example.configs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ConfigSetup {

    public static WebDriver start(String url) throws InterruptedException {

        String driverPath = "C:/Users/pc/Desktop/chromedriver-win64/chromedriver-win64/chromedriver.exe";

        System.setProperty("webdriver.chrome.driver", driverPath);

        ChromeOptions options = new ChromeOptions();

        ChromeOptions options1 = new ChromeOptions();
        options1.addArguments(
                "--start-maximized",
                "lang=en-US"
                //,"--headless"
        );

        WebDriver driver = new ChromeDriver(options1);
        driver.get(url);


        return driver;
    }



}
