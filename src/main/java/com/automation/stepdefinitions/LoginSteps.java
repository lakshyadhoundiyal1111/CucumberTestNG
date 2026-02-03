package com.automation.stepdefinitions;

import org.openqa.selenium.By;
import org.testng.Assert;

import com.automation.base.BaseTest;

import io.cucumber.java.en.*;

public class LoginSteps extends BaseTest {

    @Given("user opens the SauceDemo website")
    public void user_opens_the_sauce_demo_website() {
        launchBrowser();
    }

    @When("user logs in with username {string} and password {string}")
    public void user_logs_in_with_username_and_password(String username, String password) {
        driver.findElement(By.id("user-name")).clear();
        driver.findElement(By.id("user-name")).sendKeys(username);

        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("password")).sendKeys(password);

        driver.findElement(By.id("login-button")).click();
    }

    @Then("user should see home page")
    public void user_should_see_home_page() {
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
        closeBrowser();
    }

    @Then("error message should be displayed")
    public void error_message_should_be_displayed() {
        Assert.assertTrue(
            driver.findElement(By.cssSelector("h3[data-test='error']")).isDisplayed()
        );
        closeBrowser();
    }

    @Then("locked out message should be displayed")
    public void locked_out_message_should_be_displayed() {
        String errorText = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
        Assert.assertTrue(errorText.contains("locked out"));
        closeBrowser();
    }

    @And("user logs out")
    public void user_logs_out() {
        driver.findElement(By.id("react-burger-menu-btn")).click();
        driver.findElement(By.id("logout_sidebar_link")).click();
    }

    @Then("user should see login page")
    public void user_should_see_login_page() {
        Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo"));
        closeBrowser();
    }
}
