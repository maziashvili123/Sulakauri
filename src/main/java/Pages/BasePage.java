package Pages;

import Utils.ConfigReader;
import Utils.Utils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    //constructor
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getLond("wait")));
        PageFactory.initElements(driver, this);

    }
    //refresh
    public void refreshPage() {
        driver.navigate().refresh();
    }

    //get current url
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    //wait to visible
    public void waitForElementToBeVisible(WebElement locator) {
        wait.until(ExpectedConditions.visibilityOf(locator));
    }

    //wait to click
    public void waitForElementToBeClickable(WebElement locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator));

    }
    //sendkey on locator
    public void sendKeys(WebElement locator, String text) {
        waitForElementToBeVisible(locator);
        locator.sendKeys(text);
        Utils.logInfo("send key was  :" + text);
    }

   //click on locator
    public void click(WebElement locator) {
        waitForElementToBeClickable(locator);
        locator.click();
        Utils.logInfo("clicked on  :" + locator);
    }

    //get text
    public String getText(WebElement locator) {
        waitForElementToBeVisible(locator);
        Utils.logInfo("get text from  :" + locator.getText());
        return locator.getText();



    }

}
