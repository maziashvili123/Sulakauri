package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends  BasePage{

    //elements
    //with pageFactor +
    @FindBy(xpath ="//span[contains(text(),'ავტორიზაცია')]")
    WebElement clickSignInBtn;

    @FindBy(xpath = "//input[@id='username']")
    WebElement emailField;

    @FindBy(xpath = "//input[@id='password']")
    WebElement passwordField;

    @FindBy(xpath = "//input[@id='rememberme']")
    WebElement rememberCheckBox;

    @FindBy(xpath = "//button[@name='login']")
    WebElement submitLogin;

    @FindBy(xpath = "//span[contains(text(),'ჩემი ანგარიში')]")
    WebElement myAccountText;

    @FindBy(xpath ="//div[@role='alert']" )
    WebElement errorMessageOninccorectdata;



    //constuctor
    public LoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void login(String email,String password) {
        click(clickSignInBtn);

        emailField.clear();
        sendKeys(emailField,email);

        passwordField.clear();
        sendKeys(passwordField,password);

        click(rememberCheckBox);

        click(submitLogin);

    }
   //my account text
    public String getMyAccountText() {
        return getText(myAccountText);

    }
    //error message text
    public String getAuthErrorMassage(){
        return getText(errorMessageOninccorectdata);
    }
}
