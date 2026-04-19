package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PoemPage extends BasePage{


    //elements
    @FindBy(xpath = "//a[@aria-label='Add to cart: “მცირე ანდერძი, დიდი ანდერძი”']//span")
    WebElement addToCartFirstItem;

    @FindBy(xpath = "//a[@aria-label='Add to cart: “არსთა მესნევი (წიგნი მეორე)”']")
    WebElement addToCartSecondItem;

    @FindBy(xpath = "//a[@class='site-header-extended-link site-header-minicart-link']")
    WebElement clickBasketIcon;

    @FindBy(xpath = "//a[@class='button button-large button-secondary-bright']")
    WebElement enterBasket;

    @FindBy(xpath = "//a[contains(text(),'მცირე ანდერძი, დიდი ანდერძი')]")
    WebElement firstItemTitle;

    @FindBy(xpath = "//a[contains(text(),'არსთა მესნევი (წიგნი მეორე)')]")
    WebElement secondItemName;


    //constuctor
    public PoemPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    //add product
    public void addFirstItem() {
        click(addToCartFirstItem);
    }

    //add product
    public void addSecondItem() {
        click(addToCartSecondItem);

    }
    //open basket
    public void openBasket() {
        click(clickBasketIcon);
        click(enterBasket);

    }

    //get first item name
    public String getFirstItemName() {
        return getText(firstItemTitle);
    }

    //get second item name
    public String getSecondItemName(){
        return getText(secondItemName);
    }

}
