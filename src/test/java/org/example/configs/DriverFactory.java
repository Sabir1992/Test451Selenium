package org.example.configs;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {
    private static WebDriver driver;

    public static  WebDriver getDriver(){
        if(driver == null) {
            //WebDriverManager.chromedriver().setup();
            WebDriverManager.chromedriver().driverVersion("139.0.0").setup();
            driver = new ChromeDriver();
        }
        return driver;
    }

    public static void quitDriver(){
        if(driver != null){
            driver.quit();
            driver = null;
        }
    }
}