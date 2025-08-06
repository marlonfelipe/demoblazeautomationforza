package com.demoblaze.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class CartPage extends BasePage {
    // Selector para el botón que abre el formulario de la orden
    private By placeOrderButton = By.xpath("//button[text()='Place Order']");

    // Selector para las filas de productos en la tabla del carrito
    private By productRowsInCart = By.xpath("//tbody[@id='tbodyid']/tr");

    public CartPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    /**
     * Hace clic en el botón "Place Order" para abrir el modal del formulario.
     * @return una instancia del PlaceOrderModal.
     */
    public PlaceOrderModal clickPlaceOrder() {
        System.out.println("Haciendo clic en 'Place Order'...");
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderButton)).click();
        return new PlaceOrderModal(driver, wait);
    }

    /**
     * Verifica si un producto específico está presente en el carrito.
     * @param productName El nombre del producto a buscar.
     * @return true si el producto está en el carrito, false en caso contrario.
     */
    public boolean isProductInCart(String productName) {
        System.out.println("Verificando si el producto '" + productName + "' está en el carrito...");
        List<WebElement> rows = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productRowsInCart));
        for (WebElement row : rows) {
            // El nombre del producto está en la segunda celda (td[2]) de la fila
            if (row.findElement(By.xpath("./td[2]")).getText().equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }

}
