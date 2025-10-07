package org.example.reports;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ScreenshootUtil {

    public static String captureScreenshot(WebDriver driver, String scenarioName){

        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);

        String screenShotPath = System.getProperty("user.dir") + "/screenshots/" + scenarioName + ".png";

        try{
            Files.createDirectories(Paths.get("screenshots"));
            Files.copy(src.toPath(), Paths.get(screenShotPath));
        } catch (IOException e) {
            e.printStackTrace();
        }


        return screenShotPath;
    }
}























