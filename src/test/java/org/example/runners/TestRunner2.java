package org.example.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = {"src/test/resources/Test4.feature"},
        glue = "org.example.stepDefinitions",
        plugin = {"pretty", "html:target/cucumber-report.html"},
        monochrome = false, // False console-daki output-u daha oxunaqli edir
        tags = "@Smoke" // Qeyd olunan tag-lere uygun feature file-lar run olur
)
public class TestRunner2 {
}
