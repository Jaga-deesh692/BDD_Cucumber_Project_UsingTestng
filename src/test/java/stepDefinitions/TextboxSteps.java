package stepDefinitions;

import Base.BaseClass;
import Pages.TextboxPage;
import io.cucumber.java.en.*;
import org.testng.Assert;

import java.time.Duration;

import static Base.BaseClass.driver;

public class TextboxSteps {

    TextboxPage page=new TextboxPage(driver);

    @Given("user present on Dashboard Page")
    public void user_present_on_dashboard_page() {
        String Title= driver.getTitle();
        Assert.assertTrue(Title.contains("Dashboard"));
    }

    @When("user clicks on Element")
    public void user_clicks_on_element() {
        page.clickOn_ElementBtn();
    }

    @When("user clicks on textbox")
    public void user_clicks_on_textbox() {
        page.clickOn_TextBoxBtn();
    }

    @When("user enters name in name field")
    public void user_enters_name_in_name_field() {
        page.enterNameIntoInputField();
    }

    @Then("user should see the entered name in the input field")
    public void user_should_see_the_entered_name_in_the_input_field() {
        page.waitFor30Sec();
    }

    @When("user append country to the city field")
    public void user_append_country_to_the_city_field() {
        page.addedCountry();
    }

    @Then("user should see the city append with country")
    public void user_should_see_the_city_append_with_country() {
       page.waitFor20sec();
    }

    @Then("user should see the textbox is disabled")
    public void user_should_see_the_textbox_is_disabled() {
        page.checkTextIsDisable();
    }

    @When("user clears the text field")
    public void user_clears_the_text_field() {
        page.clearText();
    }

    @Then("user should see empty text field")
    public void user_should_see_empty_text_field() {
        page.emptyTextField();
    }

    @When("user gets the text from input field")
    public void user_gets_the_text_from_input_field() {
       page.retrieveTextFromInputField();
    }

    @Then("user should see the text {string}")
    public void user_should_see_the_text(String string) {
        page.seeTheText();
    }

    @When("user enter email in input field and presses tab")
    public void user_enter_email_in_input_field_and_presses_tab(){
        page.enterEmailInsideInputField();
    }

    @Then("user should see the cursor moves into next field")
    public void user_should_see_the_cursor_moves_into_next_field() {
        page.cursorMovesIntoNextField();
    }

    @When("user enter some text in about field")
    public void user_enter_some_text_in_about_field() {
        page.userEnterAboutYou();
    }

    @Then("user should see the entered text in about field")
    public void user_should_see_the_entered_text_in_about_field() {
        page.seeTheUserEnteredText();
    }

    @When("user enter text in text field")
    public void user_enter_text_in_text_field() {
        page.userEnterTextInsideTextEditor();
    }

    @Then("user should see the text in text field")
    public void user_should_see_the_text_in_text_field() {
        page.textChangesInTextEditorField();
    }

    @When("user clicks on enter button in input field")
    public void user_clicks_on_enter_button_in_input_field() {
        page.clickEnterCheckErrorMsg();
    }

    @Then("user Should see the error message")
    public void user_should_see_the_error_message() {
        page.errorMsg();
    }

    @When("user is clicking on the input field")
    public void user_is_clicking_on_the_input_field() {
        page.userClickInputField();
    }

    @Then("user should see the changes of label position")
    public void user_should_see_the_changes_of_label_position() {
        page.checkLabelPositionChangeOrNot();
    }

    @When("user enter the name in input field and selects the third option")
    public void user_enter_the_name_in_input_field_and_selects_the_third_option() {
        page.userEnterNameAndSelectThirdOption();
    }

    @Then("user should see the selected option in the input field")
    public void user_should_see_the_selected_option_in_the_input_field() {
        page.SelectedText();
    }

    @When("user enter number in input field and spins the number")
    public void user_enter_number_in_input_field_and_spins_the_number() {
        page.userEnterNumberAndSpins();
    }

    @Then("user should see the changed number in the input field")
    public void user_should_see_the_changed_number_in_the_input_field() {
        page.spinsTheEnterNumber();
    }

    @When("user enter the random number between 1to100 inside input field")
    public void user_enter_the_random_number_between_1to100_inside_input_field() {
        page.userEnterNumberBetween1to100();
    }

    @Then("user should see the position of the slider changes")
    public void user_should_see_the_position_of_the_slider_changes() {
        page.changesOfPointerPosition();
    }

    @When("user click on input field")
    public void user_click_on_input_field() {
        page.userClickInputFieldArea();
    }

    @Then("user should see the appearance of keyboard")
    public void user_should_see_the_appearance_of_keyboard() {
        page.checksKeyboardDisplayOrNot();
    }

    @When("user enters text inside custom toolbar and check the text changed by clicking on toolbar options")
    public void user_enters_text_inside_custom_toolbar_and_check_the_text_changed_by_clicking_on_toolbar_options()  {
        page.userEnterTextInsideToolBar();
    }

    @Then("user should see the changes of text inside custom toolbar")
    public void user_should_see_the_changes_of_text_inside_custom_toolbar() throws InterruptedException {
        page.ChangeOfTextInsideCustomToolBarByUsingTools();
    }


}
