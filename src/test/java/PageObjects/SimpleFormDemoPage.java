package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SimpleFormDemoPage extends BasePage{

    public SimpleFormDemoPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "user-message")
    WebElement userMessage;

    @FindBy(id = "showInput")
    WebElement getCheckedValue;

    @FindBy(xpath = "//div[@id='user-message']//p[@id='message']")
    WebElement textConfirmation;

    public void enterUserMessage(String message){
        WebElement input=waitForElementToBeVisible(userMessage);
        input.sendKeys(message);
    }
    public void clickGetCheckedValue(){
        getCheckedValue.click();
    }

    public String getYourMessage(){
        return textConfirmation.getText();
    }
}
