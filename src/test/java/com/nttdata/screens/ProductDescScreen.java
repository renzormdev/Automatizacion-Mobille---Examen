package com.nttdata.screens;

import io.appium.java_client.pagefactory.AndroidFindBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.WebElement;

public class ProductDescScreen extends PageObject {

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.saucelabs.mydemoapp.android:id/noTV\"]")
    private WebElement amount;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Tap to add product to cart\"]")
    private WebElement addProductBtn;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Increase item quantity\"]")
    private WebElement increaseQuantityBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.saucelabs.mydemoapp.android:id/cartTV\"]")
    private WebElement nbProductsInCart;

    public int getAmount() {
        return Integer.parseInt(amount.getText());
    }

    public WebElement getAddProductBtn() {
        return addProductBtn;
    }

    public WebElement getIncreaseQuantityBtn() {
        return increaseQuantityBtn;
    }

    public int getNbProductsInCart() {
        return Integer.parseInt(nbProductsInCart.getText());
    }

}