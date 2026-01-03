package org.framework.scotiabank.pageobjects;

import org.framework.scotiabank.abstractcomponent.UtilityClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class LandingPage extends UtilityClass {

    public LandingPage(WebDriver driver){
        super(driver);
        PageFactory.initElements(driver,this);
    }
    @FindBy(id = "userEmail")
    WebElement userEmailInputBox;
    @FindBy(id = "userPassword")
    WebElement passwordInputBox;
    @FindBy(id = "login")
    WebElement loginButton;

    @FindBy(css = "div[class*='ng-star-inserted']")
    WebElement divMessage;

    //Action Methods
    public ProductsCatalogPage loginIntoApplication(String email, String password){
        userEmailInputBox.sendKeys(email);
        passwordInputBox.sendKeys(password);
        loginButton.click();
        return new ProductsCatalogPage(driver);
        //page object should not contain any data. it should contain only elements and actions using those elements. Data should come from test.
    }
    public void goToLandingPage(String url){
        driver.get(url);
    }


    public String getErrorMessage() {
        waitFor5SecUntilElementAppears(divMessage);
        return divMessage.getText();
    }
}
