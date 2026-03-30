package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class DropDownPage {



    WebDriver driver;
    String selectedOption;
    String selectedCities;
    String Selectedcourse;
    String SelectedLanguage;
    String SelectedValue;
    //Constructor

    public DropDownPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    //Locators

    @FindBy(xpath = "//li[@id='menuform:j_idt40']") private WebElement element;
    @FindBy(xpath="//li[@id='menuform:m_dropdown']") private WebElement DropDown;
    @FindBy(xpath="//select[@class='ui-selectonemenu']") private WebElement favouriteTool;
    @FindBy(xpath="(//span[@class='ui-icon ui-icon-triangle-1-s ui-c'])[1]") private WebElement dropBtn;
    @FindBy(xpath="//ul[@id='j_idt87:country_items']//li") private List<WebElement> Country;
    @FindBy(xpath="(//span[@class='ui-icon ui-icon-triangle-1-s ui-c'])[2]") private WebElement dropBtn2;
    @FindBy(xpath="//ul[@id='j_idt87:city_items']//li") private List<WebElement> cities;
    @FindBy(xpath="//span[@class='ui-button-icon-primary ui-icon ui-icon-triangle-1-s']") private WebElement courseDropBtn;
    @FindBy(xpath="//ul[contains(@class,'ui-autocomplete-items')]//li") private List<WebElement> chooseCourse;
    @FindBy(xpath="(//span[@class='ui-icon ui-icon-triangle-1-s ui-c'])[3]") private WebElement dropBtn3;
    @FindBy(xpath="//ul[@id='j_idt87:lang_items']//li") private List<WebElement> Language;
    @FindBy(xpath="(//span[@class='ui-icon ui-icon-triangle-1-s ui-c'])[4]") private WebElement dropBtn4;
    @FindBy(xpath="//ul[@id='j_idt87:value_items']//li") private List<WebElement> SelectValues;

    //ActionMethods

    public void clickOn_element()
    {
        element.click();
        System.out.println("clickOn_element is Success");
    }

    public void clickOn_DropDown()
    {
        DropDown.click();
        System.out.println("clickOn_DropDown is Success");
    }

    public void checkTitle()
    {
        String title=driver.getTitle();
        if(title.equals("Select Components"))
        {
            System.out.println("Title is matched");
        }
        else {
            System.out.println("Title is not Matched");
        }
    }

    public void selectFavouriteTool(String tool) {
        Select select= new Select(favouriteTool);
        select.selectByVisibleText(tool);
        //Thread.sleep(2000);
        System.out.println("selectFavouriteTool is passed");
    }

    public void getSelectedTool() {
        Select select = new Select(favouriteTool);
        String value= select.getFirstSelectedOption().getText();
        System.out.println("Selected value="+value);
    }


    public void Select_country(String country)  {
        dropBtn.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // Click country dropdown
        wait.until(ExpectedConditions.elementToBeClickable(dropBtn)).click();

        for(WebElement option:Country)
        {
            if(option.getText().equals(country))
            {
                option.click();
                selectedOption= option.getText();
                break;
            }
        }
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//ul[@id='j_idt87:country_items']")));

        System.out.println("Select_country is Passed");
    }

    public void getSelectedCountry()
    {
        System.out.println("Selected Country="+selectedOption);
    }

    public void userSelectCitiesBelongToCountryLoaded(String city)
    {
        dropBtn2.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait until city dropdown is clickable
        wait.until(ExpectedConditions.elementToBeClickable(dropBtn2)).click();
        // wait for cities to load
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath("//ul[@id='j_idt87:city_items']//li"), 0));


        for(WebElement options:cities)
        {
            if(options.getText().equals(city))
            {
                options.click();
               selectedCities= options.getText();
               break;
            }
        }
        System.out.println("Selected city is Passed");

    }

    public void getSelectedCities()
    {
        System.out.println("Selected cities="+selectedCities);
    }


    public void SelectedCourseFromDropDown(String course)
    {
        //courseDropBtn.click();
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(courseDropBtn)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[contains(@class,'ui-autocomplete-items')]//li")));
        for(WebElement options:chooseCourse )
        {
            if(options.getText().equals(course))
            {
                options.click();
              Selectedcourse=  options.getText();
              break;
            }
        }
        System.out.println("SelectedCourseFromDropDown is passed");
    }

    public void getSelectedCourse()
    {
        System.out.println("Selected Course="+Selectedcourse);
    }

    public void choosingLanguage(String language)
    {
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(dropBtn3)).click();
        wait.until(ExpectedConditions.visibilityOfAllElements(Language));

        for(WebElement lang:Language)
        {
            if(lang.getText().equals(language))
            {
                lang.click();
               SelectedLanguage= lang.getText();
               break;
            }
        }
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//ul[@id='j_idt87:lang_items']//li")));
        System.out.println("choosingLanguage is Passed");
    }

    public void getSelectedLanguage()
    {
        System.out.println("The Selected Language="+SelectedLanguage);
    }

    public void selectLanguage(String value)
    {
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(dropBtn4)).click();
        wait.until(ExpectedConditions.visibilityOfAllElements(SelectValues));

        for(WebElement values:SelectValues)
        {
            if(values.getText().equals(value))
            {
                values.click();
                SelectedValue=values.getText();
                break;
            }
        }
        System.out.println("selectLanguage is Passed");
    }

    public void getSelectedValue()
    {
        System.out.println("Selected Value="+SelectedValue);
    }























}
