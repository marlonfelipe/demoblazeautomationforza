package com.demoblaze.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage extends BasePage {
    private By addToCartButton = By.cssSelector("a.btn-success");

    public ProductPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void addProductToCart() {
        System.out.println("Añadiendo producto al carrito...");
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();

        System.out.println("Aceptando alerta de producto añadido...");
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
    }

}
