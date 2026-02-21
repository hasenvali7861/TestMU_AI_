package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.testng.annotations.Parameters;

@Parameters({"Browser"})
public class DragAndDropSlider extends BasePage{

    public DragAndDropSlider(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//div[@id='slider3']//input")
    private WebElement slider;


    @FindBy(xpath = "//div[@id='slider3']//output")
    private WebElement sliderOutput;



    public void setSliderValue(int targetValue) {
        waitForElementToBeVisible(slider);

        //  Drag the slider to 95
        Actions actions = new Actions(driver);
        actions.dragAndDropBy(slider, slider.getLocation().getX()+145, 0).perform();

    }

    public String getSliderOutput(){
        return  sliderOutput.getText();
    }
}
