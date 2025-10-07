package org.example.runners;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = {"src/test/resources/Test2.feature","src/test/resources/Test3.feature"},
        glue = {"org.example.stepDefinitions","org/example/configs"},
        plugin = {"pretty"},
        monochrome = false, // False console-daki output-u daha oxunaqli edir
        tags = "@Smoke" // Qeyd olunan tag-lere uygun feature file-lar run olur
)
public class TestRunner {
}
