package org.example.stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.configs.DriverFactory;
import org.example.configs.Hooks;
import org.example.pages.TestPage;
import org.openqa.selenium.WebDriver;

import java.util.Map;

public class TestStepDefinitions {

    WebDriver driver = DriverFactory.getDriver();
    TestPage page = new TestPage(driver);
    @Given("User opens youtube")
    public void user_opens_youtube() throws InterruptedException {
        Hooks.scenarioTest.info("User opens youtube");
        //driver = ConfigSetup.start("https://www.youtube.com/");
        page.start("https://www.youtube.com/");
        //Assert.fail();
        Thread.sleep(2000);

    }

    @Given("User opens demoqa")
    public void user_opens_demoqa() throws InterruptedException {
        Hooks.scenarioTest.info("User opens demoqa");
        //driver = ConfigSetup.start("https://www.youtube.com/");
        TestPage.start("https://demoqa.com/automation-practice-form");
        //Assert.fail();
        Thread.sleep(5000);

    }






    @When("User search any text")
    public void user_search_any_text(Map<String, String> formData) throws InterruptedException {
        Hooks.scenarioTest.info("User search any text");

        System.out.println(formData.get("First Name"));
        System.out.println(formData.get("Last Name"));
        System.out.println(formData.get("Email"));
        System.out.println(formData.get("Description"));


        TestPage.printText(formData.get("First Name"));
        TestPage.printText(formData.get("Last Name"));
        TestPage.printText(formData.get("Email"));
        TestPage.printText(formData.get("Description"));



        TestPage.sendText();
        TestPage.sendText2(formData.get("First Name"));
        Thread.sleep(2000);
//        element = driver.findElement(By.xpath(TestPage.a1));
//        element.sendKeys("Masha i medved");

    }

    @When("User search any text2")
    public void user_search_any_text2() throws InterruptedException {
        Hooks.scenarioTest.info("User search any text2");


        TestPage.sendText();
        Thread.sleep(2000);
//        element = driver.findElement(By.xpath(TestPage.a1));
//        element.sendKeys("Masha i medved");

    }
    @Then("User clicks on search button")
    public void user_clicks_on_search_button() throws InterruptedException {
        Hooks.scenarioTest.info("User clicks on search button");
        TestPage.clickText();
        Thread.sleep(2000);

        TestPage.scroll(0, 500);

//        element = driver.findElement(By.xpath(TestPage.a2));
//        element.click();
//        driver.quit();
    }
}
