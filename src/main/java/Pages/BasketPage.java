package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BasketPage extends BasePage{

    //Elements
    @FindBy(xpath = "//a[contains(text(),'დოგმენი - რწყილთა ბატონი (წიგნი მეხუთე)')]")
    WebElement dogmenItemName;

    @FindBy(xpath = "//a[contains(text(),'მცირე ანდერძი, დიდი ანდერძი')]")
    WebElement  firstItemNameFromCart;

    @FindBy(xpath = "//a[contains(text(),'არსთა მესნევი (წიგნი მეორე)')]")
    WebElement secondItemNameFromBasket;

    @FindBy(xpath = "//tbody/tr[1]/td[2]/span[1]/div[1]/div[1]/button[2]//*[name()='svg']")
    WebElement clickPlusBtnOnFirstItem;

    @FindBy(xpath = "//tbody/tr[2]/td[3]/span[1]/a[1]//*[name()='svg']")
    WebElement clickDeleteBtn;

    @FindBy(xpath = "//a[contains(text(),'შეკვეთის გაფორმება')]")
    WebElement clickOrderAccept;



    //constuctor

    public BasketPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);

    }
     //item name
    public String getFirstItemNameFromBasket(){
        return getText(firstItemNameFromCart);
    }

    // item name
    public String getSecondItemNameFromBasket() {
        return getText(secondItemNameFromBasket);
    }

    //increase
    public void  increaseNumberOfFirstItem(){
        click(clickPlusBtnOnFirstItem);
    }

    //delete item
    public void deleteSecondItem(){
        click(clickDeleteBtn);

    }
    //click order accept
    public void orderAccept(){
        click(clickOrderAccept);
    }


}
