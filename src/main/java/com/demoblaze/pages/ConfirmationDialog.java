package com.demoblaze.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ConfirmationDialog extends BasePage {
    // --- SELECTORES CORREGIDOS Y MÁS ESPECÍFICOS ---

    // Selector para el contenedor principal del diálogo de confirmación
    private By confirmationDialog = By.cssSelector(".sweet-alert");

    // Selector para el TÍTULO DENTRO del diálogo
    private By confirmationTitle = By.cssSelector(".sweet-alert h2");

    // Selector para el PÁRRAFO con los detalles DENTRO del diálogo
    private By confirmationDetailsText = By.cssSelector(".sweet-alert p");

    // Selector para el botón "OK"
    private By okButton = By.cssSelector("button.confirm");

    public ConfirmationDialog(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    /**
     * Espera a que el diálogo sea visible y obtiene el título "Thank you...".
     * @return El texto del título del diálogo.
     */
    public String getConfirmationTitle() {
        System.out.println("Esperando el diálogo de confirmación y obteniendo TÍTULO...");
        // Primero, esperamos a que el diálogo en sí sea visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationDialog));
        // Ahora, con seguridad, obtenemos el título de su interior
        return driver.findElement(confirmationTitle).getText();
    }

    /**
     * Obtiene el texto que contiene los detalles de la compra (ID, Amount, etc.).
     * @return El texto del párrafo de detalles.
     */
    public String getConfirmationDetails() {
        System.out.println("Obteniendo DETALLES del diálogo de confirmación...");
        // No necesita una espera extra si ya se esperó por el título
        return driver.findElement(confirmationDetailsText).getText();
    }

    /**
     * Hace clic en el botón "OK" para cerrar el diálogo de confirmación.
     */
    public void clickOk() {
        System.out.println("Haciendo clic en el botón OK del diálogo de confirmación.");
        wait.until(ExpectedConditions.elementToBeClickable(okButton)).click();
    }
}
