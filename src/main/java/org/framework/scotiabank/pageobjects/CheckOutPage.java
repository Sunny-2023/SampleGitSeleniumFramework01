package org.framework.scotiabank.pageobjects;

import org.framework.scotiabank.abstractcomponent.UtilityClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class CheckOutPage extends UtilityClass {
    public CheckOutPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver,this);
    }
    @FindBy(css = "input[placeholder='Select Country']")
    WebElement countryInputBox;
    @FindBy(className = "ta-results")
    WebElement countrySection;

    @FindBy(xpath = "//button[contains(@class,'ta-item')]")
    List<WebElement> countriesButton;

    @FindBy(xpath = "//div[@class='actions']/a[contains(@class,'action__submit')]")
    WebElement placeOrderButton;
    public void enterCountry(String countryName){
        countryInputBox.sendKeys(countryName);
    }
    public void selectCorrectCountry(String countryName){
        waitFor5SecUntilElementAppears(countrySection);
        countriesButton.forEach(ele->{
            if (ele.getText().equalsIgnoreCase("india")) {
                ele.click();
            }
        });
    }

    public ConfirmationPage placeOrder(){
        jsExecutor.executeScript("window.scrollBy=8000");
        waitFor5SecUntilElementBecomeClickable(placeOrderButton);
        actions.moveToElement(placeOrderButton).click().build().perform();
        placeOrderButton.click();
        return new ConfirmationPage(driver);
    }

}
