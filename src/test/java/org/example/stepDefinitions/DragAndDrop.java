package org.example.stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.configs.DriverFactory;
import org.example.pages.TestPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {



    WebDriver driver = DriverFactory.getDriver();
    TestPage page = new TestPage(driver);
    @Given("User opens site")
    public void User_opens_site() throws InterruptedException {
        //driver = ConfigSetup.start("https://www.youtube.com/");
        TestPage.start("https://www.youtube.com/");
        Thread.sleep(3000);

    }

    @When("User drags")
    public void user_drags() throws InterruptedException {

        driver.switchTo().frame(0);
        WebElement source = driver.findElement(By.id("draggable"));
        WebElement target = driver.findElement(By.id("droppable"));

        Thread.sleep(2000);
        Actions actions = new Actions(driver);
        actions.dragAndDrop(source, target).build().perform();
    }

    @Then("User drops {int}")
    public void user_drops(int a) throws InterruptedException {

        System.out.println("Success!");
    }
}
