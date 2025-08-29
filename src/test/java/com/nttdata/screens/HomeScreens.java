package com.nttdata.screens;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import org.openqa.selenium.By;

public class HomeScreens {

    private AppiumDriver driver;

    public HomeScreens(AppiumDriver driver) {
        this.driver = driver;
    }

    private By productList = By.id("com.saucelabs.mydemoapp.android:id/productRV");
    private By cartBadge = By.id("com.saucelabs.mydemoapp.android:id/cartTV");

    public boolean productosVisibles() {
        return driver.findElement(productList).isDisplayed();
    }

    public void agregarProducto(String producto, int unidades) {
        for (int i = 0; i < unidades; i++) {
            MobileElement item = (MobileElement) driver.findElement(
                    By.xpath("//android.widget.TextView[@text='" + producto + "']")
            );
            item.click();
            driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/cartBt")).click();
            driver.navigate().back(); // volver a galería
        }
    }

    public String getCantidadCarrito() {
        return driver.findElement(cartBadge).getText();
    }
}