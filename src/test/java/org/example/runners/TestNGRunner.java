package org.example.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import org.testng.annotations.DataProvider;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/resources/Test4.feature"},
        glue = {"org.example.stepDefinitions","org/example/configs"},
        plugin = {"pretty", "html:target/cucumber-report.html"},
        monochrome = false,
        tags = "@Smoke"
)
public class TestNGRunner extends AbstractTestNGCucumberTests {
    @Override
    @DataProvider(parallel = true)
    public  Object[][]scenarios(){
        return super.scenarios();
    }
}
