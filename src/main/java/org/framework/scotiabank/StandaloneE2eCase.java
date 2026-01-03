package org.framework.scotiabank;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class StandaloneE2eCase {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://rahulshettyacademy.com/client/");
        WebDriverWait wait5sec=new WebDriverWait(driver,Duration.ofSeconds(5));
        Actions actions= new Actions(driver);
        ArrayList<String> shopingList=new ArrayList<>();
        shopingList.add("ZARA COAT 3");
        shopingList.add("IPHONE 13 PRO");
        //Email ID
        driver.findElement(By.id("userEmail")).sendKeys("kishan@gmail.com");
        //Password
        driver.findElement(By.id("userPassword")).sendKeys("Jinal@123");
        //Login Form
        driver.findElement(By.id("login")).click();

        //card-body  Cart Bodies  // Adding product mentioned in ArrayList
        wait5sec.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//div[@class='card-body']"))));
        List<WebElement> cartsList=driver.findElements(By.xpath("//div[@class='card-body']"));
        for (WebElement ele: cartsList ) {
            if(shopingList.contains(ele.findElement(By.tagName("h5")).getText())){

                ele.findElement(By.xpath("./button[@class='btn w-10 rounded']")).click();
                WebElement alert=driver.findElement(By.id("toast-container")).findElement(By.xpath("./div/div[@role='alert']"));
                wait5sec.until(ExpectedConditions.visibilityOf(alert));
                Assert.assertEquals(alert.getText().trim(),"Product Added To Cart");
//                wait5sec.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));


            }
        }

        // Go to Cart Page.
        wait5sec.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
//        actions.moveToElement(driver.findElement(By.cssSelector("button[routerlink='/dashboard/cart']")),1026,27).click().build().perform();
        driver.findElement(By.cssSelector("button[routerlink='/dashboard/cart']")).click();

        //Verify the products present on the cart.
        driver.findElements(By.xpath("//div[@class='cartSection']/h3")).forEach(ele->{
            String prodPresent=ele.getText();
            System.out.println(prodPresent);
            Assert.assertTrue(shopingList.contains(prodPresent));
        });


        //Clicking on check out if above assertion pass
//        wait5sec.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Checkout']")));
//        WebElement el = driver.findElement(By.xpath("//button[text()='Checkout']"));
//        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", el);
//        el.click();
        JavascriptExecutor driver1 = (JavascriptExecutor) driver;
        driver1.executeScript("window.scrollby=10000");
        wait5sec.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//li[@class='totalRow']/button"))));

        actions.moveToElement(driver.findElement(By.xpath("//li[@class='totalRow']/button"))).click().build().perform();
//        driver.findElement(By.xpath("//li[@class='totalRow']/button")).click();(1040, 786)


        //entering country Name
        driver.findElement(By.cssSelector("input[placeholder='Select Country']")).sendKeys("India");

        //Selecting Country After Wait
        wait5sec.until(ExpectedConditions.visibilityOf(driver.findElement(By.className("ta-results"))));
//        System.out.println(driver.findElements(By.xpath("//button[contains(@class,'ta-item')]")).size());
        driver.findElements(By.xpath("//button[contains(@class,'ta-item')]")).forEach(ele->{
//            System.out.println(ele.getText());
            if (ele.getText().equalsIgnoreCase("india")) {
                ele.click();
            }
        });

        //Placeing Order
        driver.findElement(By.xpath("//a[contains(@class,'action__submit')]")).click();

        //Confirming the Order
        Assert.assertEquals(driver.findElement(By.tagName("h1")).getText().trim().toLowerCase(),"Thankyou for the order.".toLowerCase());


        /*
        Page Object Design Pattern - Each Page acts as a Object and whenever we require to interact with any page then we can use that page object and use all the interaction with that pages.
        ===========================
        Login Page -
        Product List Page -
        Cart Page
        Checkout Page
        Confirmation Page



         */

    }
}
