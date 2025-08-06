package com.demoblaze.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage extends BasePage {
    public HomePage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void selectCategory(String categoryName) {
        System.out.println("Seleccionando categoría: " + categoryName);
        By categoryLink = By.linkText(categoryName);
        wait.until(ExpectedConditions.elementToBeClickable(categoryLink)).click();

        // --- LÍNEA CLAVE AÑADIDA ---
        // Después de hacer clic, añadimos una pequeña espera para que la parrilla de productos se recargue.
        // Esperamos a que el primer producto de la lista (cualquiera) sea visible de nuevo.
        // Esto estabiliza la página antes de que el siguiente comando se ejecute.
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".hrefch")));
    }

    public ProductPage selectProduct(String productName) {
        System.out.println("Seleccionando producto: " + productName);
        By productLink = By.linkText(productName);
        // Esta espera ahora será mucho más fiable
        wait.until(ExpectedConditions.elementToBeClickable(productLink)).click();
        return new ProductPage(driver, wait);
    }

}
