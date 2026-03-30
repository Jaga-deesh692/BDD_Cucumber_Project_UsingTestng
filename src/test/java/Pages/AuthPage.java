package Pages;

import Base.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;

public class AuthPage {

    WebDriver driver;

    //constructor

    public AuthPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    //Locators

    @FindBy(id = "menuform:j_idt38") private WebElement Home;
    @FindBy(id = "menuform:m_auth") private WebElement Auth;
    @FindBy(xpath="//button[@id='j_idt88:j_idt90']") private WebElement BasicAuthBtn;



    //ActionMethods

    public void clickOn_Home()
    {
        Home.click();
        System.out.println("clicking on home btn is success");
    }

    public void clickOn_Auth()
    {
        Auth.click();
        System.out.println("Clicking on Auth btn is Success");
    }

    public void clickOn_BasicAuthBtn()
    {
        BasicAuthBtn.click();
        System.out.println("clicking on BasicAuthBtn is success");
    }

    public void waitFor20Sec()
    {
        driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(1));
        System.out.println("wait For 20sec is success");
    }





















}
