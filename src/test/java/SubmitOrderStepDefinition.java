import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.bns.testcomponents.BaseTest;
import org.framework.scotiabank.pageobjects.CheckOutPage;
import org.framework.scotiabank.pageobjects.ConfirmationPage;
import org.framework.scotiabank.pageobjects.OrderPage;
import org.framework.scotiabank.pageobjects.ProductsCatalogPage;
import org.openqa.selenium.By;
import org.testng.Assert;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class SubmitOrderStepDefinition extends BaseTest {

        ProductsCatalogPage productsCatalogPage;
        OrderPage orderpage;
        ConfirmationPage confirmationPage;

        @Given("I landed on the Landing page of e-commerce")
        public void iLandedOnTheLandingPageOfECommerce() throws IOException {
            launchApplication("https://rahulshettyacademy.com/client/");
        }

        @Given("^Logged in with username (.+) and password (.+)$")
        public void loggedInWithUsernameUsernameAndPasswordPassword(String username,String password) {
                 productsCatalogPage=landingPage.loginIntoApplication(username,password);
        }

        @When("^I add the products (.+) list$")
        public void iAddTheProductsProductsList(String products) {
                System.out.println(products);
                productsCatalogPage.waitFor5SecUntilElementAppears(driver.findElement(By.xpath("//div[@class='card-body']")));

                List<String> itemList = Arrays.asList(products.split(","));

                productsCatalogPage.addProductsToCart(itemList);

                orderpage=productsCatalogPage.gotoCart();
                Assert.assertEquals(orderpage.orderedItemFoundOnOrderPage().size(),itemList.size());
                for (String prod:
                        itemList) {
                        Assert.assertTrue(orderpage.orderedItemFoundOnOrderPage().contains(prod));
                }

        }

        @And("Checkout the products and submit the order")
        public void checkoutTheProductsAndSubmitTheOrder() {
                CheckOutPage checkOutPage=orderpage.gotoCheckout();
                checkOutPage.enterCountry("india");
                checkOutPage.selectCorrectCountry("india");
                confirmationPage=checkOutPage.placeOrder();

        }

        @Then("I verify the status of the order with message {string}")
        public void iVerifyTheStatusOfTheOrderWithMessage(String successMessage) {
                Assert.assertEquals(confirmationPage.getConfirmationMessage().toLowerCase(),successMessage.toLowerCase());

        }


        @Then("I verify the error Message with message {string}")
        public void iVerifyTheErrorMessageWithMessage(String errorMessage) {
                String error=landingPage.getErrorMessage();
                Assert.assertEquals(error,errorMessage);
        }
}
