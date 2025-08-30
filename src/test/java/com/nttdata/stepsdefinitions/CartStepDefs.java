package com.nttdata.stepsdefinitions;

import com.nttdata.steps.CartSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;

public class CartStepDefs {

    @Steps
    CartSteps cartSteps;

    @Given("estoy en la aplicación de SauceLabs")
    public void estoyEnLaAplicaciónDeSauceLabs() {
        cartSteps.isTitleDisplayed();
    }

    @And("valido que carguen correctamente los productos en la galeria")
    public void validoQueCarguenCorrectamenteLosProductosEnLaGaleria() {
        cartSteps.areThereProducts();
    }

    @When("agrego {int} unidad\\(es) del siguiente producto {string}")
    public void agregoUnidadEsDelSiguienteProducto(int nbUnits, String nameProduct) {
        cartSteps.goToProduct(nameProduct);
        cartSteps.addNProducts(nbUnits);
    }

    @Then("valido el carrito de compra actualice correctamente")
    public void validoElCarritoDeCompraActualiceCorrectamente() {
        cartSteps.cartIsWorking();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
