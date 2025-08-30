package com.nttdata.steps;

import com.nttdata.screens.MainScreen;
import com.nttdata.screens.ProductDescScreen;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static net.serenitybdd.core.Serenity.getDriver;

public class CartSteps {

    MainScreen mainScreen;
    ProductDescScreen productDescScreen;

    public void isTitleDisplayed() {
        mainScreen.titleIsDisplayed();
    }

    public void areThereProducts() {
        Assert.assertTrue(mainScreen.getProductCount() > 0);
    }

    public void goToProduct(String nameProduct) {
        WebElement element = mainScreen.getProductByName(nameProduct);
        WebDriver driver = getDriver();
        WebDriverWait wait = new WebDriverWait(driver, 5); // 5 segundos

        try {
            wait.until(ExpectedConditions.visibilityOf(element));
            Thread.sleep(1000);
            element.click();
        } catch (NoSuchElementException e) {
            System.out.println("Elemento no encontrado: " + e.getMessage());
        } catch (TimeoutException e) {
            System.out.println("El elemento no se volvió visible a tiempo.");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void addNProducts(int nbUnits) {
        if (productDescScreen.getAmount() < nbUnits) {
            while (productDescScreen.getAmount() < nbUnits) {
                productDescScreen.getIncreaseQuantityBtn().click();
            }
        }
        productDescScreen.getAddProductBtn().click();
    }

    public void cartIsWorking() {
        Assert.assertEquals(productDescScreen.getAmount(), productDescScreen.getNbProductsInCart());
    }
}
