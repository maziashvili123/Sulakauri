package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchPage extends BasePage{

    //elements
    @FindBy(xpath = "//div[@class='site-header-search']//input[@placeholder='მოძებნე']")
    WebElement searchField;

    @FindBy(xpath = "//div[@class='site-header-search']//button[@value='search']")
    WebElement clickSearchBtn;



    //constuctor
    public SearchPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

   //search products
    public void search(String products){
        sendKeys(searchField,products);
        click(clickSearchBtn);
    }
}
