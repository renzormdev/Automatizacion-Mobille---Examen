package com.nttdata.screens;

import io.appium.java_client.pagefactory.AndroidFindBy;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class MainScreen extends PageObject {

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.saucelabs.mydemoapp.android:id/productTV\"]")
    private WebElement title;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='com.saucelabs.mydemoapp.android:id/titleTV' and @text='%s']")
    private WebElement nameProduct;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.saucelabs.mydemoapp.android:id/noTV\"]")
    private WebElement nbProducts;


    public boolean titleIsDisplayed() {
        return title.isDisplayed();
    }

    public int getProductCount() {
        String dynamicXpath = "//androidx.recyclerview.widget.RecyclerView[@content-desc='Displays all products of catalog']/android.view.ViewGroup";
        List<WebElement> products = getDriver().findElements(By.xpath(dynamicXpath));
        return products.size();
    }

    public WebElement getProductByName(String productName) {
        String dynamicXpath = String.format("//android.widget.ImageView[@content-desc='%s']", productName);
        return getDriver().findElement(By.xpath(dynamicXpath));
    }
}
