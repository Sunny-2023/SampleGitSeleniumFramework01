package org.bns.testcomponents;

import org.framework.scotiabank.pageobjects.OrderPage;
import org.framework.scotiabank.pageobjects.ProductsCatalogPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;

public class ErrorValidationTest extends BaseTest{

    @Test(retryAnalyzer = RetriesTestCases.class)
    public void invalidCredential(){
        landingPage.loginIntoApplication("kishan11@gmail.com","Hiala@123");
        String errorMessage=landingPage.getErrorMessage();
        Assert.assertEquals(errorMessage,"Incorrect email or password.");
    }

    @Test
    public void validateCarts(){
        ArrayList<String> shoppingList=new ArrayList<>();
        shoppingList.add("ZARA COAT 3");
        shoppingList.add("IPHONE 13 PRO");
        shoppingList.add("ADIDAS ORIGINAL Any");

        ProductsCatalogPage productsCatalogPage=landingPage.loginIntoApplication("kishan@gmail.com","Jinal@123");


        productsCatalogPage.waitFor5SecUntilElementAppears(driver.findElement(By.xpath("//div[@class='card-body']")));
        productsCatalogPage.addProductsToCart(shoppingList);

        OrderPage orderpage=productsCatalogPage.gotoCart();
        Assert.assertNotEquals(orderpage.orderedItemFoundOnOrderPage().size(),shoppingList.size());
//        Assert.assertEquals(orderpage.orderedItemFoundOnOrderPage().size(),shoppingList.size());
    }
}
