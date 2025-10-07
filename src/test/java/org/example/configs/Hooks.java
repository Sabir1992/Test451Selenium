package org.example.configs;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import io.cucumber.java.*;
import org.example.reports.ExtentManager;
import org.example.reports.ScreenshootUtil;
import org.openqa.selenium.WebDriver;

import java.io.IOException;

public class Hooks {

    public static ExtentReports extent;
    public static ExtentTest scenarioTest;
    public static WebDriver driver;

    // Runs once before ALL scenarios
    @BeforeAll
    public static void before_all() throws IOException {
        extent = ExtentManager.getInstance();
        driver = DriverFactory.getDriver();
    }

    // Runs before EACH scenario
    @Before
    public void beforeEachScenario(Scenario scenario) {
        scenarioTest = extent.createTest(scenario.getName());
    }

    // Runs after EACH scenario
    @After
    public void afterEachScenario(Scenario scenario) {
        if (scenario.isFailed()) {
            String screenshotPath = ScreenshootUtil.captureScreenshot(driver,
                    scenario.getName()).replaceAll(" ", "_");
            scenarioTest.log(Status.FAIL, "Scenario failed: " + scenario.getName());
            try{
                scenarioTest.addScreenCaptureFromPath(screenshotPath);
            }catch (Exception e){
                scenarioTest.warning("Screenshot failed! " + e.getMessage());
            }
        } else {
            scenarioTest.log(Status.PASS, "Scenario passed: " + scenario.getName());
        }
    }

    // Runs once after ALL scenarios
    @AfterAll
    public static void after_all() {
        extent.flush();
        ExtentManager.renameReport("C:/Users/pc/IdeaProjects/Test451Selenium/reports/SeleniumReportDark.html");
        DriverFactory.quitDriver();
    }
}

