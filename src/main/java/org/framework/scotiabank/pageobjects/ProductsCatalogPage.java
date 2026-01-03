package org.framework.scotiabank.pageobjects;

import org.framework.scotiabank.abstractcomponent.UtilityClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import java.util.List;

public class ProductsCatalogPage extends UtilityClass {

    public ProductsCatalogPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//div[@class='card-body']")
    List<WebElement> cartsList;
    @FindBy(xpath = "//div[contains(@class,'ngx-spinner-overlay')]")
    WebElement overlay;

    public void addProductsToCart(List<String> shoppingList) {
        for (WebElement ele : cartsList) {
            if (shoppingList.contains(ele.findElement(By.tagName("h5")).getText())) {
                waitFor5SecUntilElementBecomeClickable(ele.findElement(By.xpath("./button[@class='btn w-10 rounded']")));
                ele.findElement(By.xpath("./button[@class='btn w-10 rounded']")).click();
                WebElement alert = driver.findElement(By.id("toast-container")).findElement(By.xpath("./div/div[@role='alert']"));
                wait5sec.until(ExpectedConditions.visibilityOf(alert));
                waitFor5SecUntilElementDisappears(overlay);
            }
        }
    }
}
