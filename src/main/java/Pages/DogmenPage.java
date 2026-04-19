package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DogmenPage extends BasePage{

    //elements
    @FindBy(xpath = "//h1[contains(text(),'ძიების შედეგი: დოგმენი')]")
    WebElement searchResult;

    @FindBy(xpath = "//input[@id='wpc-checkbox-taxonomy-product-custom-labels-3664']")
    WebElement clickCheckBox;

    //constuctor
    public DogmenPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);

    }

    //item name
    public String getSearchItemName() {
        return getText(searchResult);
    }

    //click on checkbox
    public void  clickToBestsellerCehckBox(){
        click(clickCheckBox);
    }
}

