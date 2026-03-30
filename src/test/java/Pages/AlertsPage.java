package Pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AlertsPage {

    WebDriver driver;
    Alert alert;

    //Constructor

    public AlertsPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    //Locators
    @FindBy(xpath = "//li[@id='menuform:j_idt39']") private WebElement browser;
    @FindBy(xpath="//li[@id='menuform:m_overlay']") private WebElement Alert;
    @FindBy(xpath = "//button[@id='j_idt88:j_idt91']") private WebElement simpleDialogBtn;
    @FindBy(xpath = "//span[@id='simple_result']") private WebElement simpleDialogBtnText;
    @FindBy(xpath="//button[@id='j_idt88:j_idt93']") private WebElement ConfirmDialogBtn;
    @FindBy(xpath = "//span[@id='result']") private WebElement ConfirmDialogBtnText;
    @FindBy(xpath="//button[@id='j_idt88:j_idt95']") private WebElement SweetAlertSimpleDialogBtn;
    @FindBy(xpath="//button[@id='j_idt88:j_idt98']") private WebElement DismissBtn;
    @FindBy(xpath="//button[@id='j_idt88:j_idt100']") private WebElement SweetModalDialogBtn;
    @FindBy(xpath="(//a[@href='#'])[14]") private WebElement DismissX;
    @FindBy(xpath="//button[@id='j_idt88:j_idt104']") private WebElement AlertPromptDialogBtn;
    @FindBy(xpath="//span[@id='confirm_result']") private WebElement AlertPromptDialogBtnText;
    @FindBy(xpath="//button[@id='j_idt88:j_idt106']") private WebElement SweetAlertConfirmationBtn;
    @FindBy(xpath="//button[@id='j_idt88:j_idt108']") private WebElement yesBtn;
    @FindBy(xpath="//button[@id='j_idt88:j_idt111']") private WebElement MinimizeAndMaximizeBtn;
    @FindBy(xpath="//span[@class='ui-icon ui-icon-minus']") private WebElement minimize;
    @FindBy(xpath="(//span[@class='ui-icon ui-icon-closethick'])[3]") private WebElement DismissX2;

    //Action Methods

    public void clickOn_browserBtn()
    {
        browser.click();
        System.out.println("browser btn is clicked successfully");
    }

    public void clickOn_AlertBtn()
    {
        Alert.click();
        System.out.println("Alert btn is clicked successfully");
    }

    public void clickOn_simpleDialogBtn()
    {
        simpleDialogBtn.click();
        System.out.println("simpleDialog btn is clicked successfully");
        alert=driver.switchTo().alert();
        alert.accept();
        WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@id='simple_result']")));
    }

    public void simpleDialogBtnText()
    {
       System.out.println(simpleDialogBtnText.getText());
    }

    public void clickOn_ConfirmDialogBtn()
    {
        ConfirmDialogBtn.click();
        System.out.println("ConfirmDialogBtn is clicked successfully");
        alert=driver.switchTo().alert();
        alert.accept();
        WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@id='result']")));
    }

    public void ConfirmDialogBtnText()
    {
        System.out.println(ConfirmDialogBtnText.getText());
    }

    public void SweetAlertSimpleDialogBtn()
    {
        SweetAlertSimpleDialogBtn.click();
        System.out.println("SweetAlertSimpleDialogBtn is clicked successfully");

    }

    public void handlePopUp()
    {
        DismissBtn.click();
        System.out.println("handlePopUp is success");
    }

    public void clickOn_SweetModalDialogBtn()
    {
        SweetModalDialogBtn.click();
        System.out.println("SweetModalDialogBtn is clicked Successfully");
    }

    public void handleSweetModalDialoguePOpUp()
    {
        DismissX.click();
        System.out.println("handleSweetModalDialoguePOpUp is success");
    }

    public void clickOn_AlertPromptDialogBtn()
    {
        AlertPromptDialogBtn.click();
        System.out.println("AlertPromptDialogBtn is clicked successfully");
    }

    public void sendingText()
    {
        alert=driver.switchTo().alert();
        alert.sendKeys("jagadeesh");
        System.out.println("Sending Text is success");
    }

    public void clickOnOkBtn()
    {
        alert=driver.switchTo().alert();
        alert.accept();
    }

    public void AlertPromptDialogBtnText()
    {
       System.out.println( AlertPromptDialogBtnText);
    }

    public void clickOn_SweetAlertConfirmationBtn()
    {
        SweetAlertConfirmationBtn.click();
        System.out.println("SweetAlertConfirmationBtn is clicked successfully");
    }

     public void handleSweetAlertConfirmationPopUp()
     {
         yesBtn.click();
     }

     public void clickOn_MinimizeAndMaximizeBtn()
     {
         MinimizeAndMaximizeBtn.click();
         System.out.println("MinimizeAndMaximizeBtn is clicked Successfully");
     }

     public void minimize()
     {

         minimize.click();
         DismissX2.click();
     }


}
