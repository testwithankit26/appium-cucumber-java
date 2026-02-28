package stepDefinition;


import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;

import java.io.IOException;

public class MyStepdefs {
    public static AndroidDriver<AndroidElement> driver =null;
    @Given("Open WASFAT application on suitable platform")
    public void openWASFATApplicationOnSuitablePlatform() throws IOException {
        driver =Base.openApp();
            }

    @When("User enter {string} and {string} and click on Login")
    public void userEnterAndAndClickOnLogin(String userName, String password) {
        System.out.println("UserName: "+userName+" password: "+password);
    }

    @Then("User should successfully login into WASFAT")
    public void userShouldSuccessfullyLoginIntoWASFAT() {
        System.out.println("User should successfully login into WASFAT");
    }
}
