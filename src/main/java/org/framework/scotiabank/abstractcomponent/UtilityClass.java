package org.framework.scotiabank.abstractcomponent;

import org.framework.scotiabank.pageobjects.OrderHistoryPage;
import org.framework.scotiabank.pageobjects.OrderPage;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class UtilityClass {
    public WebDriver driver;
    public Actions actions;
    public WebDriverWait wait5sec;
    public JavascriptExecutor jsExecutor;
    public UtilityClass(WebDriver driver){
        this.driver=driver;
        this.driver.manage().window().maximize();
        this.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        actions=new Actions(driver);
        wait5sec=new WebDriverWait(driver, Duration.ofSeconds(5));
        jsExecutor= (JavascriptExecutor) driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(css = "button[routerlink='/dashboard/cart']")
    WebElement cartButton;

    @FindBy(css = "button[routerlink='/dashboard/myorders']")
    WebElement orderHistoryButton;
    public void waitFor5SecUntilElementAppears(WebElement element){
        wait5sec.until(ExpectedConditions.visibilityOf(element));
    }
    public  void waitFor5SecUntilElementDisappears(WebElement element){
        wait5sec.until(ExpectedConditions.invisibilityOf(element));
    }
    public  void waitFor5SecUntilElementBecomeClickable(WebElement element){
        wait5sec.until(ExpectedConditions.elementToBeClickable(element));
    }

    public OrderPage gotoCart(){
//        waitFor5SecUntilElementDisappears(driver.findElement(By.cssSelector(".ng-animating")));
        cartButton.click();
        return new OrderPage(driver);
    }

    public OrderHistoryPage gotoOrderHistory(){
        orderHistoryButton.click();
        return new OrderHistoryPage(driver);
    }
}
