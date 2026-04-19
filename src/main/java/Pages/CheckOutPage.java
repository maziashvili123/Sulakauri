package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOutPage extends BasePage{



    //Elements
    @FindBy(xpath = "//button[@id='ywpar_apply_discounts']")
    WebElement clickDiscounts;

    //constuctor
    public CheckOutPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    //click on use discount
    public void useDiscount(){
        click(clickDiscounts);
    }
}
