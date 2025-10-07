package org.example.test;

import org.example.configs.ConfigSetup;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Test {

    public static void main(String[] args) throws InterruptedException {


        WebDriver driver = ConfigSetup.start("https://www.youtube.com/");

        String a1 = "/html/body/ytd-app/div[1]/div[2]/ytd-masthead/div[4]/div[2]/yt-searchbox/div[1]/form/input";
        String a2 = "/html/body/ytd-app/div[1]/div[2]/ytd-masthead/div[4]/div[2]/yt-searchbox/button";


       WebElement element = driver.findElement(By.xpath(a1));
       element.sendKeys("Masha i medved");
        element = driver.findElement(By.xpath(a2));
        element.click();


    }



}
