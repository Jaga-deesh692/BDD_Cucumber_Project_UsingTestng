package stepDefinitions;

import Base.BaseClass;
import Pages.DropDownPage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.*;
import org.testng.Assert;

import static Base.BaseClass.driver;

public class DropDownSteps {

    DropDownPage dp=new DropDownPage(driver);

    @Given("user is on the Dashboard page")
    public void user_is_on_the_dashboard_page() {
        String title = driver.getTitle();
        Assert.assertTrue(title.contains("Dashboard"));
    }

    @When("user clicks on Elements")
    public void user_clicks_on_elements() {
        dp.clickOn_element();
    }

    @When("user clicks on Dropdown")
    public void user_clicks_on_dropdown() {
        dp.clickOn_DropDown();
    }

    @When("user navigates to the Select component page")
    public void user_navigates_to_the_select_component_page() {
        dp.checkTitle();
    }

    @When("user selects {string} from automation tools dropdown")
    public void user_selects_from_automation_tools_dropdown(String tool) {
        dp.selectFavouriteTool(tool);
    }

    @Then("the selected tool should be displayed")
    public void the_selected_tool_should_be_displayed() {
        dp.getSelectedTool();
    }

    @When("user selects {string} from preferred country dropdown")
    public void user_selects_from_preferred_country_dropdown(String country) {
        dp.Select_country(country);
    }

    @Then("the selected country should be displayed")
    public void the_selected_country_should_be_displayed() {
        dp.getSelectedCountry();
    }

    @When("user selects {string} from cities dropdown")
    public void user_selects_from_cities_dropdown(String city) {
        dp.userSelectCitiesBelongToCountryLoaded(city);
    }

    @Then("the selected country and city should be displayed")
    public void theSelectedCountryAndCityShouldBeDisplayed() {
        dp.getSelectedCities();
    }

    @When("user selects {string} from course dropdown")
    public void user_selects_from_course_dropdown(String course) {
        dp.SelectedCourseFromDropDown(course);
    }

    @Then("the selected course should be displayed")
    public void the_selected_course_should_be_displayed() {
        dp.getSelectedCourse();
    }

    @When("user selects {string} from language dropdown")
    public void user_selects_from_language_dropdown(String language) {
        dp.choosingLanguage(language);
    }

    @Then("the selected language should be displayed")
    public void the_selected_language_should_be_displayed() {
        dp.getSelectedLanguage();
    }

    @When("user selects {string} from multi-select dropdown")
    public void user_selects_from_multi_select_dropdown(String value) {
        dp.selectLanguage(value);
    }

    @Then("the selected values should be displayed")
    public void the_selected_values_should_be_displayed() {
        dp.getSelectedValue();
    }


}
