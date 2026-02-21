package PageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class InputFormSubmitPage extends BasePage{
    public InputFormSubmitPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//button[text()='Submit']")
    WebElement submitButton;

    @FindBy(name = "name")
    WebElement name;

    @FindBy(id = "inputEmail4")
    WebElement email;

    @FindBy(name = "password")
    WebElement password;

    @FindBy(name = "company")
    WebElement company;

    @FindBy(name = "website")
    WebElement website;

    @FindBy(name = "city")
    WebElement city;

    @FindBy(xpath = "//input[@name='address_line1']")
    WebElement address_line1;

    @FindBy(xpath = "//input[@name='address_line2']")
    WebElement address_line2;

    @FindBy(id = "inputState")
    WebElement inputState;

    @FindBy(xpath = "//input[@name='zip']")
    WebElement zip;

    @FindBy(xpath = "//select[@name='country']")
    WebElement country;

    @FindBy(xpath = "//p[@class='success-msg hidden']")
    WebElement success;




    public void enterName(String name1){
        name.sendKeys(name1);
    }

    public void enterEmail(String email1){
        email.sendKeys(email1);
    }

    public void enterPassword(String password1){
        password.sendKeys(password1);
    }

    public void enterCompany(String company1){
        company.sendKeys(company1);
    }

    public void enterWebsite(String website1){
        website.sendKeys(website1);
    }

    public void selectCountry(String country1){
        Select select=new Select(country);
        select.selectByVisibleText(country1);
    }

    public void enterCity(String city1){
        city.sendKeys(city1);
    }

    public void enterAddress1(String address1){
        address_line1.sendKeys(address1);
    }

    public void enterAddress2(String address2){
        address_line2.sendKeys(address2);
    }

    public void enterState(String state1){
        inputState.sendKeys(state1);
    }

    public void enterZip(String zipcode){
        zip.sendKeys(zipcode);
    }

    public void clickSubmit(){
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submitButton);

    }

    public String getSuccessMessage(){
        return success.getText();
    }
}
