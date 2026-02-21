package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//li[@class='pt-10']//a[text()='Simple Form Demo']")
    WebElement simpleDemoForm;

    @FindBy(xpath = "//li[@class='pt-10']//a[text()='Drag & Drop Sliders']")
    WebElement dragAndDropSlider;

    @FindBy(xpath = "//li[@class='pt-10']//a[text()='Input Form Submit']")
    WebElement inputFormSubmission;


    public void clickSimpleDemoForm(){
        simpleDemoForm.click();
    }
    public void clickDragAndDDropSliders(){
        dragAndDropSlider.click();
    }

    public void clickInputFormSubmission(){
        inputFormSubmission.click();
    }
}
