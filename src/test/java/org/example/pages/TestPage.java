package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class TestPage {
    static By a1 = By.xpath("/html/body/ytd-app/div[1]/div[2]/ytd-masthead/div[4]/div[2]/yt-searchbox/div[1]/form/input");


    static By a2 = By.xpath("/html/body/ytd-app/div[1]/div[2]/ytd-masthead/div[4]/div[2]/yt-searchbox/button");

    static By s3 = By.id("slider");

    static WebDriver driver;
    public TestPage(WebDriver driver){
        this.driver = driver;
    }



    public static void start(String url){
        //driver.get("https://jqueryui.com/droppable/");
        driver.get(url);
    }


    public static void sendText(){
        driver.findElement(a1).sendKeys("Sabir");
    }

    public static void sendText2(String text){
        driver.findElement(a1).sendKeys(text);
    }

    public static void clickText(){
        driver.findElement(a2).click();
    }

    public static void printText(String firstName){
        System.out.println(firstName);
    }

    public static void scroll(int x, int y){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(" + x +"," + y +")");
    }




}
