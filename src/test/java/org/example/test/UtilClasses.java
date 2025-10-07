package org.example.test;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.PointerInput;

public class UtilClasses {

    public static void main(String[] args) throws InterruptedException {

        String driverPath = "C:/Users/pc/Desktop/chromedriver-win64/chromedriver-win64/chromedriver.exe";

        System.setProperty("webdriver.chrome.driver", driverPath);

        ChromeOptions options1 = new ChromeOptions();
        options1.addArguments(
                "--start-maximized",
                "lang=en-US"
                ,"--headless"
        );

        WebDriver driver = new ChromeDriver(options1);
        Actions actions = new Actions(driver);

        // buttonu clickliyib saxliyir
        //actions.keyDown(Keys.SHIFT).sendKeys("HELLO").keyUp(Keys.SHIFT).perform();
        // Ctrl+A
        //actions.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
        // Ctrl+S
        //actions.keyDown(Keys.CONTROL).sendKeys("s").keyUp(Keys.CONTROL).perform();

        driver.get("https://doubleclicktest.com/");

        String path1 = "/html/body/ytd-app/div[1]/div[2]/ytd-masthead/div[4]/div[2]/yt-searchbox/div[1]/form/input";
        String a2 = "/html/body/ytd-app/div[1]/div[2]/ytd-masthead/div[4]/div[2]/yt-searchbox/button";

        String id = "count";

        WebElement element = driver.findElement(By.id(id));
        Thread.sleep(3000);

        actions.doubleClick(element).perform();

//        element.sendKeys("Masha i medved");
//        element = driver.findElement(By.xpath(a2));
//        element.click();

        keyboardMethods(driver,path1);




//        Thread.sleep(4000);
//        driver.quit();

    }



    public static void keyboardMethods(WebDriver driver, String path1) throws InterruptedException {

        // Keys.Enter
        WebElement element = driver.findElement(By.xpath(path1));





//        element.sendKeys("Masha i medved");
//        Thread.sleep(2000);
//
//        element.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
//        Thread.sleep(2000);
//
//        element.sendKeys("TOM AND JERRY");
//        element.sendKeys(Keys.ENTER);





        // Keys.TAB

        // Keys.SPACE

        // Keys.BACK_SPACE

        // Keys.DELETE

        // Keys.ESCAPE

        // Keys.CONTROL

        // Keys.SHIFT

        // Keys.ALT

        // Keys.F1  .... Keys.F12

        // Keys.ARROW_DOWN    Keys.ARROW_UP    Keys.ARROW_LEFT    Keys.ARROW_RIGHT

        // Keys.HOME

        // Keys.END

        // Keys.PAGE_DOWN    Keys.PAGE_UP

        // Keys.INSERT

        // Keys.PAUSE


        //************** Combinations      Actions


        // Keys.chord(Keys.Control, "c")        Ctrl+C

        // Keys.chord(Keys.Control, "v")        Ctrl+V

        // Keys.chord(Keys.Control, "x")        Ctrl+X

        // Keys.chord(Keys.Control, Keys.TAB)        Ctrl+Tab

        // Keys.chord(Keys.ALT, Keys.TAB)        Alt+Tab



        //************* MouseActions

        // click();

        // contextClick();   sag click

        // doubleClick();    2 defe click

        // clickAndHold();   sol mouse clickliyir vesaxlayir

        // moveToElement();  mouse-u elementin uzerine aparir

        // moveByOffset(x,y) mouse-u verilen kordinata aparir

        // dragAndDrop();

        // dragAndDropBy(x,y)

        // scrollByAmount(x,y)

        // scrollToElement()




    }


}
