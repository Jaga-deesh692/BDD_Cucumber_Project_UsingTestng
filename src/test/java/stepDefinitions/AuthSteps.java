package stepDefinitions;


import Base.BaseClass;
import Pages.AuthPage;
import io.cucumber.java.en.*;
import org.testng.Assert;

import static Base.BaseClass.driver;

public class AuthSteps  {

    AuthPage page;


    @Given("user is on LeafGround Dashboard Page")
    public void user_is_on_leaf_ground_dashboard_page() {
        String title = BaseClass.driver.getTitle();
        Assert.assertTrue(title.contains("Dashboard"));

    }

    @When("user clicks on HomePage")
    public void user_clicks_on_home_page() {
        page=new AuthPage(driver);
        page.clickOn_Home();
    }

    @And("user clicks on Auth")
    public void user_clicks_on_auth() {
        page=new AuthPage(driver);
        page.clickOn_Auth();
    }

    @And("user enters basic authentication new window and clicks BasicAuth btn")
    public void user_enters_basic_authentication_new_window_and_clicks_basic_auth_btn() {
        page=new AuthPage(driver);
        page.clickOn_BasicAuthBtn();

    }

    @And("user enters valid username and password")
    public void user_enters_valid_username_and_password() {
        driver.get("http://admin:testleaf@leafground.com:8090/login");

    }

    @And("user clicks on Submit button")
    public void user_clicks_on_submit_button() {
        page=new AuthPage(driver);
        page.waitFor20Sec();
    }

    @Then("user should see Your authentication is successful")
    public void user_should_see_your_authentication_is_successful() {

    }


}
