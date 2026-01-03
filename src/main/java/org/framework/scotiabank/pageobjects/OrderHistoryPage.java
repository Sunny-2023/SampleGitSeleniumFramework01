package org.framework.scotiabank.pageobjects;

import org.framework.scotiabank.abstractcomponent.UtilityClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;
import java.util.List;

public class OrderHistoryPage extends UtilityClass {

    @FindBy(xpath = "//tr[@class='ng-star-inserted']/td[2]")
    List<WebElement> orderedList;
    public OrderHistoryPage(WebDriver driver) {
        super(driver);
    }

    public List<String> listOfProductOrdered(){
        List<String> allOrderedList = new ArrayList<String>();
        orderedList.forEach(ele->allOrderedList.add(ele.getText().toLowerCase()));
        return allOrderedList;
    }
}
