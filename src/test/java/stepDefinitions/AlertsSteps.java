package stepDefinitions;

import Base.BaseClass;
import Pages.AlertsPage;
import io.cucumber.java.en.*;
import org.testng.Assert;

import static Base.BaseClass.driver;

public class AlertsSteps {

    AlertsPage page=new AlertsPage(driver);

    @Given("user is on Dashboard Page")
    public void user_is_on_Dashboard_page() {
        String title = BaseClass.driver.getTitle();
        Assert.assertTrue(title.contains("Dashboard"));

    }

    @When("user clicks on Browser")
    public void user_clicks_on_browser() {
        page.clickOn_browserBtn();
    }

    @And("user clicks on Alert a new alerts page is displayed")
    public void user_clicks_on_alert_a_new_alerts_page_is_displayed() {
        page.clickOn_AlertBtn();
    }

    @And("user clicks on simple Alert btn")
    public void user_clicks_on_simple_alert_btn() {
        page.clickOn_simpleDialogBtn();
    }

    @Then("user got  You have successfully clicked an alert text")
    public void user_got_you_have_successfully_clicked_an_alert_text() {
        page.simpleDialogBtnText();
    }

    @And("user clicks on confirm dialog and handle that alert")
    public void user_clicks_on_confirm_dialog_and_handle_that_alert() {
        page.clickOn_ConfirmDialogBtn();
    }

    @Then("user got User Clicked : OK text")
    public void user_got_user_clicked_ok_text() {
        page.ConfirmDialogBtnText();
    }

    @And("user clicks on simple dialog btn")
    public void user_clicks_on_simple_dialog_btn() {
        page.SweetAlertSimpleDialogBtn();
    }

    @Then("user get dialog pop up and accept successfully")
    public void user_get_dialog_pop_up_and_accept_successfully() {
        page.handlePopUp();
    }

    @And("user clicks on sweet modal dialog btn")
    public void user_clicks_on_sweet_modal_dialog_btn() {
        page.clickOn_SweetModalDialogBtn();
    }

    @Then("user got Modal dialog sweet alert pop successfully")
    public void user_got_modal_dialog_sweet_alert_pop_successfully() {
        page.handleSweetModalDialoguePOpUp();
    }

    @And("user clicks on prompt Dialog btn")
    public void user_clicks_on_prompt_dialog_btn() {
        page.clickOn_AlertPromptDialogBtn();
    }

    @And("user sends text inside the prompt box")
    public void user_sends_text_inside_the_prompt_box() {
        page.sendingText();
    }

    @And("user clicks on ok btn")
    public void user_clicks_on_ok_btn() {
        page.clickOnOkBtn();
    }

    @Then("user got text  User entered name as:")
    public void user_got_text_user_entered_name_as() {
        page.AlertPromptDialogBtnText();
    }

    @And("user clicks on Sweet alert confirmation btn")
    public void user_clicks_on_sweet_alert_confirmation_btn() {
        page.clickOn_SweetAlertConfirmationBtn();
    }

    @And("user handle pop up by clicking yes btn")
    public void user_handle_pop_up_by_clicking_yes_btn() {
        page.handleSweetAlertConfirmationPopUp();
    }

    @And("user clicks on Minimize and Maximize btn")
    public void user_clicks_on_minimize_and_maximize_btn() {
        page.clickOn_MinimizeAndMaximizeBtn();
    }

    @And("user handle pop up by clicking on Minimize btn")
    public void user_handle_pop_up_by_clicking_on_minimize_btn() {
        page.minimize();
    }


}
