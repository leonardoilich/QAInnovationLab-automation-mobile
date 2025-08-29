package com.nttdata.steps;

import com.nttdata.screens.HomeScreens;
import com.nttdata.stepsdefinitions.CarritoStepsDef;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.Assert.*;

public class CarritoSteps {

    private HomeScreens homeScreens;
    private int unidadesAgregadas;

    public CarritoSteps() {
        this.homeScreens = new HomeScreens(CarritoStepsDef.getDriver());
    }

    @Given("estoy en la aplicación de SauceLabs")
    public void abrirAplicacion() {
        assertNotNull(CarritoStepsDef.getDriver());
    }

    @And("valido que carguen correctamente los productos en la galeria")
    public void validarProductos() {
        WebDriverWait wait = new WebDriverWait(CarritoStepsDef.getDriver(), 10);
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("com.saucelabs.mydemoapp.android:id/productRV")
        ));
        assertTrue(homeScreens.productosVisibles());
    }

    @When("agrego {int} del siguiente producto {string}")
    public void agregarProducto(int unidades, String producto) {
        unidadesAgregadas = unidades;
        homeScreens.agregarProducto(producto, unidades);
    }

    @Then("valido el carrito de compra actualice correctamente")
    public void validarCarrito() {
        assertEquals(String.valueOf(unidadesAgregadas), homeScreens.getCantidadCarrito());
    }
}