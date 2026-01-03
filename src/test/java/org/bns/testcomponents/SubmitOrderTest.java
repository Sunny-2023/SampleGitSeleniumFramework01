package org.bns.testcomponents;

import org.framework.scotiabank.pageobjects.*;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SubmitOrderTest extends BaseTest{

    @Test(groups = {"Purchase"},dataProvider = "dataProviderForPurchase", retryAnalyzer = RetriesTestCases.class)
    public void orderItems(HashMap<String, Object> map) {
        ArrayList<String> shoppingList;
        shoppingList = (ArrayList<String>) map.get("prodListToPurchase");

        ProductsCatalogPage productsCatalogPage=landingPage.loginIntoApplication((String) map.get("email"),(String) map.get("password"));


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

    @Test(dependsOnMethods = {"orderItems"})
    public void orderHistoryTest(){
        ArrayList<String> shoppingList=new ArrayList<>();
        shoppingList.add("ZARA COAT 3");
        shoppingList.add("IPHONE 13 PRO");
        shoppingList.add("ADIDAS ORIGINAL");

        ProductsCatalogPage productsCatalogPage=landingPage.loginIntoApplication("kishan@gmail.com","Jinal@123");
        OrderHistoryPage orderHistoryPage=productsCatalogPage.gotoOrderHistory();
        java.util.List<String> prodList=orderHistoryPage.listOfProductOrdered();
        for (String s : shoppingList) {
            Assert.assertTrue(prodList.contains(s.toLowerCase()));
        }
    }

    @DataProvider
    public Object[][] dataProviderForPurchase() throws IOException {
        List<Map<String, Object>> testdata=convertToMapFromJson(System.getProperty("user.dir")+"/src/main/java/org/framework/scotiabank/data/testdata.json");
        return new Object[][]{{testdata.get(0)},{testdata.get(1)}};

    }
}
