package com.demoblaze.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PlaceOrderModal extends BasePage {
    // Selectores del formulario
    private By nameField = By.id("name");
    private By countryField = By.id("country");
    private By cityField = By.id("city");
    private By cardField = By.id("card");
    private By monthField = By.id("month");
    private By yearField = By.id("year");
    private By purchaseButton = By.xpath("//button[text()='Purchase']");

    public PlaceOrderModal(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    /**
     * Rellena todos los campos del formulario de la orden y hace clic en "Purchase".
     * @return una instancia del ConfirmationDialog que aparece después de la compra.
     */
    public ConfirmationDialog fillFormAndPurchase(String name, String country, String city, String card, String month, String year) {
        System.out.println("Rellenando el formulario de la orden...");
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField)).sendKeys(name);
        driver.findElement(countryField).sendKeys(country);
        driver.findElement(cityField).sendKeys(city);
        driver.findElement(cardField).sendKeys(card);
        driver.findElement(monthField).sendKeys(month);
        driver.findElement(yearField).sendKeys(year);

        System.out.println("Haciendo clic en 'Purchase'...");
        driver.findElement(purchaseButton).click();

        return new ConfirmationDialog(driver, wait);
    }

}
