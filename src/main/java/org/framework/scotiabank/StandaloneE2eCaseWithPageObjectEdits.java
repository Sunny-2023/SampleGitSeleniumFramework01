package org.framework.scotiabank;

import org.framework.scotiabank.pageobjects.*;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class StandaloneE2eCaseWithPageObjectEdits {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        ArrayList<String> shoppingList=new ArrayList<>();
        shoppingList.add("ZARA COAT 3");
        shoppingList.add("IPHONE 13 PRO");
        shoppingList.add("ADIDAS ORIGINAL");

        LandingPage landingPage=new LandingPage(driver);
        landingPage.goToLandingPage("https://rahulshettyacademy.com/client/");
        ProductsCatalogPage productsCatalogPage=landingPage.loginIntoApplication("kishan@gmail.com","Jinal@123");


        productsCatalogPage.waitFor5SecUntilElementAppears(driver.findElement(By.xpath("//div[@class='card-body']")));
        productsCatalogPage.addProductsToCart(shoppingList);

        OrderPage orderpage=productsCatalogPage.gotoCart();
        Assert.assertEquals(orderpage.orderedItemFoundOnOrderPage().size(),shoppingList.size());
        for (String prod:
             shoppingList) {
            Assert.assertTrue(orderpage.orderedItemFoundOnOrderPage().contains(prod));
        }


        CheckOutPage checkOutPage=orderpage.gotoCheckout();
        checkOutPage.enterCountry("india");
        checkOutPage.selectCorrectCountry("india");
        ConfirmationPage confirmationPage=checkOutPage.placeOrder();

        Assert.assertEquals(confirmationPage.getConfirmationMessage().toLowerCase(),"Thankyou for the order.".toLowerCase());

    }
}
