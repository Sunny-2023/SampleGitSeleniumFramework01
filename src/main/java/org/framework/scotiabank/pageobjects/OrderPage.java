package org.framework.scotiabank.pageobjects;

import org.framework.scotiabank.abstractcomponent.UtilityClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;

public class OrderPage extends UtilityClass {

    public OrderPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver,this);
    }
    @FindBy(xpath = "//div[@class='cartSection']/h3")
    List<WebElement> headingOfOrderedProducts;

    @FindBy(xpath = "//li[@class='totalRow']/button")
    WebElement checkoutButton;


    public CheckOutPage gotoCheckout(){
        jsExecutor.executeScript("window.scrollby=8000");
        waitFor5SecUntilElementBecomeClickable(checkoutButton);
        actions.moveToElement(checkoutButton).click().build().perform();
        return new CheckOutPage(driver);
    }

    public List<String> orderedItemFoundOnOrderPage(){
        List<String> list=new ArrayList<String>();
        for (WebElement headingOfOrderedProduct : headingOfOrderedProducts) {
            list.add(headingOfOrderedProduct.getText());
        }
        return list;
    }

}
