package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginAndAddProductsPage extends BasePage{

    //elements
    //with pageFactor +
    @FindBy(xpath = "//span[contains(text(),'ავტორიზაცია')]")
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

    @FindBy(xpath = "//div[@class='site-header-secondary']//button[@type='button']//span[3]//*[name()='svg']")
    WebElement clickBookCatalogue;

    @FindBy(xpath = "//a[contains(text(),'პოემა')]")
    WebElement clickPoems;


    //constuctor

    public LoginAndAddProductsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void login(String email, String password) {
        click(clickSignInBtn);

        emailField.clear();
        sendKeys(emailField, email);

        passwordField.clear();
        sendKeys(passwordField, password);

        click(rememberCheckBox);

        click(submitLogin);

    }
    public String getMyAccountText() {
        return getText(myAccountText);
    }

   //click on catalogue and poems
    public void clickCatalogueAndPoems() {
        click(clickBookCatalogue);
        click(clickPoems);
    }
}
