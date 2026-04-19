package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BestSellerPage extends BasePage {


    //elements

    @FindBy(xpath = "//ul[@class='wpc-filter-chips-list wpc-filter-chips-55800-1 wpc-filter-chips-55800']//li[@class='wpc-filter-chip wpc-chip-reset-all']//span[@class='wpc-chip-content']")
    WebElement filterText;

    @FindBy(xpath = "//a[@aria-label='Add to cart: “დოგმენი - რწყილთა ბატონი (წიგნი მეხუთე)”']")
    WebElement clickAddtoCart;


    //constuctor
    public BestSellerPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    //filter text
    public String getFilterTextFromBestsellerPage() {
        return getText(filterText);

    }
    //add product
    public void addDogmenToBasket() {
        click(clickAddtoCart);
    }
}

