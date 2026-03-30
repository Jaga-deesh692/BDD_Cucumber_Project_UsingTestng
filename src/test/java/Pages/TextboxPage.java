package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import javax.swing.*;


import java.time.Duration;
import java.util.List;

import static Base.BaseClass.driver;

public class TextboxPage {

    WebDriver driver;

    //constructor

    public TextboxPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    //locators
    @FindBy(id = "menuform:j_idt40") private WebElement ElementBtn;
    @FindBy(xpath="//li[@id='menuform:m_input']") private WebElement TextBoxBtn;
    @FindBy(xpath="//input[@id='j_idt88:name']") private WebElement yourName;
    @FindBy(xpath="//input[@id='j_idt88:j_idt91']") private WebElement appendCountry;
    @FindBy(xpath="//input[@id='j_idt88:j_idt93']") private WebElement disable;
    @FindBy(xpath="//input[@id='j_idt88:j_idt95']") private WebElement clearText;
    @FindBy(xpath="//input[@id='j_idt88:j_idt97']") private WebElement retrieveText;
    @FindBy(xpath="//input[@id='j_idt88:j_idt99']") private WebElement typeEmailTab;
    @FindBy(xpath="//textarea[@id='j_idt88:j_idt101']") private WebElement typeYourself;
    @FindBy(xpath="//div[@id='j_idt88:j_idt103_editor']/div[1]") private WebElement textEditor;
    @FindBy(xpath="//input[@id='j_idt106:thisform:age']") private WebElement pressEnter;
    @FindBy(xpath="//span[@id='j_idt106:thisform:j_idt110_error-detail']") private WebElement errorMsg;
    @FindBy(xpath="//label[@id='j_idt106:j_idt113']") private WebElement labelPosition;
    @FindBy(id="j_idt106:float-input") private WebElement clickOnInputField;
    @FindBy(xpath="//input[@id='j_idt106:auto-complete_input']") private WebElement chooseThirdOption;
    @FindBy(xpath="//span[@class='ui-autocomplete-query']") private List<WebElement> options;
    @FindBy(xpath="//input[@id='j_idt106:auto-complete_input']/parent::li/preceding-sibling::li") private WebElement selectedText;
    @FindBy(xpath="//input[@id='j_idt106:j_idt116_input']") private WebElement typeYourDOB;
    @FindBy(xpath="//input[@id='j_idt106:j_idt118_input']") private WebElement typeNumberAndSpin;
    @FindBy(xpath="//span[@class='ui-icon ui-c ui-icon-triangle-1-n']") private WebElement increaseNumber;
    @FindBy(xpath="//span[@class='ui-icon ui-c ui-icon-triangle-1-s']") private WebElement decreaseNumber;
    @FindBy(xpath="//input[@id='j_idt106:slider']") private WebElement randomNumber;
    @FindBy(xpath="//span[@class='ui-slider-handle ui-corner-all ui-state-default']") private WebElement pointer;
    @FindBy(xpath="//input[@id='j_idt106:j_idt122']") private WebElement keyboardAppears;
    @FindBy(xpath="//div[@data-placeholder='Enter your content']") private WebElement toolbar;
    @FindBy(xpath="(//button[@class='ql-strike'])[2]") private WebElement Strike;




    //Action Methods

    public void clickOn_ElementBtn()
    {
        ElementBtn.click();
        System.out.println("ElementBtn is clicked success");
    }

    public void clickOn_TextBoxBtn()
    {
        TextBoxBtn.click();
        System.out.println("TextBoxBtn is clicked success");
    }

    public void enterNameIntoInputField()
    {
        yourName.sendKeys("JAGADEESH");
        System.out.println("enterNameIntoInputField is Success");

    }

    public void waitFor30Sec()
    {
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='j_idt88:name']")));
    }

    public void addedCountry()
    {
        appendCountry.sendKeys(" INDIA");
        System.out.println("addedCountry is Success");
    }

    public void waitFor20sec()
    {
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='j_idt88:j_idt91']")));
    }

    public void checkTextIsDisable()
    {
       boolean status= disable.isEnabled();
        if(!status) {
            System.out.println("Element is disabled");
        } else {
            System.out.println("Element is enabled");
        }
    }

    public void clearText()
    {
        clearText.clear();
        System.out.println("Text is Clear successfully");
    }

    public void emptyTextField()
    {
        WebElement input = driver.findElement(By.id("j_idt88:j_idt95"));
        String value = input.getAttribute("value");

        if(value.isEmpty()) {
            System.out.println("Text field is empty - PASS");
        } else {
            System.out.println("Text field is not empty - FAIL");
        }

    }

    public void retrieveTextFromInputField()
    {
       String text= retrieveText.getAttribute("value");
       System.out.println("The retrieve Text ="+text);
    }

    public void seeTheText()
    {
        WebElement input = driver.findElement(By.xpath("//input[@id='j_idt88:j_idt97']"));

        String actualText = input.getAttribute("value");

        if(actualText.equals("My learning is superb so far.")) {
            System.out.println("Text matched: " + actualText);
        } else {
            System.out.println("Text is Not Matched");
        }
    }

    public void enterEmailInsideInputField()  {
        typeEmailTab.sendKeys("bjagadeesh87902@gmail.com");
        Actions act=new Actions(driver);
        act.sendKeys(Keys.TAB).build().perform();
        System.out.println("enterEmailInsideInputField and press Tab is Success");
    }

    public void cursorMovesIntoNextField()
    {
        WebElement nextField = driver.findElement(By.xpath("//textarea[@id='j_idt88:j_idt101']"));

        String activeId = driver.switchTo().activeElement().getAttribute("id");
        String expectedId = nextField.getAttribute("id");

        System.out.println("Active Element ID: " + activeId);
        System.out.println("Expected Element ID: " + expectedId);

        if(activeId.equals(expectedId)) {
            System.out.println("Cursor moved to next field - PASS");
        } else {
            System.out.println("Cursor not moved - FAIL");
        }
    }

    public void userEnterAboutYou()
    {
        typeYourself.sendKeys("I Am Learning BDD");
        System.out.println("userEnterAboutYou is success");
    }

    public void seeTheUserEnteredText()
    {
      WebElement text= driver.findElement(By.xpath("//textarea[@id='j_idt88:j_idt101']"));
      String enteredText=text.getAttribute("value");
      System.out.println("Entered Text inside Text field is="+enteredText);
    }

    public void userEnterTextInsideTextEditor()
    {
        textEditor.sendKeys("This is a sample text for testing the textarea field.");
        System.out.println("userEnterTextInsideTextEditor is Success");
    }

    public void textChangesInTextEditorField()
    {
       WebElement move= driver.findElement(By.xpath("(//button[@class='ql-indent'])[2]"));
        move.click();
        System.out.println("textChangesInTextEditorField is Success");
    }

    public void clickEnterCheckErrorMsg()
    {
        pressEnter.sendKeys(Keys.ENTER);
        System.out.println("clickEnterCheckErrorMsg is success");
    }

    public void errorMsg(){
        String ErrorMessage=errorMsg.getText();
        System.out.println("The Error Message ="+ErrorMessage);
    }

    public void userClickInputField()
    {
        clickOnInputField.click();
    }

    public void checkLabelPositionChangeOrNot()
    {
        Point before=labelPosition.getLocation();
        clickOnInputField.click();
        Point after= labelPosition.getLocation();
        if(!before.equals(after))
        {
            System.out.println("The Label Position is Changed");
        }
        else
        {
            System.out.println("The Label Position is Not Changed");
        }

    }

    public void userEnterNameAndSelectThirdOption()
    {
        chooseThirdOption.sendKeys("JAGA");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        System.out.println(options.size());
        options.get(2).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        System.out.println("userEnterNameAndSelectThirdOption is success");
    }

    public void SelectedText()
    {
      String thirdOption= selectedText.getText();
      System.out.println("The Third option user Selected="+thirdOption);
      System.out.println("SelectedText is Success");
    }

    public void userEnterNumberAndSpins()
    {
        typeNumberAndSpin.sendKeys("50");
        System.out.println("typeNumberAndSpin is success");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }

    public void spinsTheEnterNumber()  {
        increaseNumber.click();
        decreaseNumber.click();
        System.out.println("Spinning the Number is Success");
    }

    public void userEnterNumberBetween1to100()
    {
       Point before= pointer.getLocation();
       System.out.println("before position="+before);
        randomNumber.sendKeys("50");
        System.out.println("userEnterNumberBetween1to100 is success");
    }

    public void changesOfPointerPosition()
    {

        Point after= pointer.getLocation();
       System.out.println("After position="+after);

    }

    public void userClickInputFieldArea()
    {
        keyboardAppears.click();
        System.out.println("userClickInputFieldArea is success");
    }

    public void checksKeyboardDisplayOrNot()
    {
       boolean status= keyboardAppears.isDisplayed();
       System.out.println("The status ="+status);
       if(status)
       {
           System.out.println("The Keyboard is Displayed");
       }
       else {
           System.out.println("The Keyboard is Not Displayed");
       }
    }

    public void userEnterTextInsideToolBar()  {
        toolbar.sendKeys("Learn Java with simple explanations, practical examples, exercises, and challenges that help you build real skills step by step. Theory Examples Exercises");
        System.out.println("userEnterTextInsideToolBar is Success");
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }

    public void ChangeOfTextInsideCustomToolBarByUsingTools() throws InterruptedException {
        toolbar.sendKeys(Keys.CONTROL+"A");
        Strike.click();
        Thread.sleep(2000);
    }















}
