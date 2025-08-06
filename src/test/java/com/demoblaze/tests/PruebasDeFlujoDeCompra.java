package com.demoblaze.tests;

import com.demoblaze.base.BaseTest;
import com.demoblaze.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PruebasDeFlujoDeCompra extends BaseTest {
    @Test(description = "Caso 1: Un usuario no registrado compra un teléfono.")
    public void testCompraDeTelefonoComoInvitado() {
        // --- Datos de Prueba ---
        String categoria = "Phones";
        String producto = "Nokia lumia 1520";
        String nombre = "Alex Perez";
        String pais = "Guatemala";
        String ciudad = "Ciudad de Guatemala";
        String tarjeta = "4242424242424242";
        String mes = "Agosto";
        String anio = "2025";

        // --- Flujo de la Prueba ---
        HomePage homePage = new HomePage(driver, wait);
        NavigationBar navigationBar = new NavigationBar(driver, wait);

        homePage.selectCategory(categoria);
        ProductPage productPage = homePage.selectProduct(producto);
        productPage.addProductToCart();

        CartPage cartPage = navigationBar.goToCart();
        PlaceOrderModal orderModal = cartPage.clickPlaceOrder();
        ConfirmationDialog confirmationDialog = orderModal.fillFormAndPurchase(nombre, pais, ciudad, tarjeta, mes, anio);

        // --- Aserciones CORREGIDAS ---
        String confirmationTitle = confirmationDialog.getConfirmationTitle();
        String confirmationDetails = confirmationDialog.getConfirmationDetails();

        Assert.assertEquals(confirmationTitle, "Thank you for your purchase!", "El TÍTULO de la confirmación no es el esperado.");
        Assert.assertTrue(confirmationDetails.contains("Name: " + nombre), "El nombre en los detalles de la confirmación es incorrecto.");
        Assert.assertTrue(confirmationDetails.contains("Card Number: " + tarjeta), "El número de tarjeta en los detalles es incorrecto.");

        confirmationDialog.clickOk();
    }

    @Test(description = "Caso 2: Un usuario no registrado compra una laptop.")
    public void testCompraDeLaptopComoInvitado() {
        // --- Datos de Prueba ---
        String categoria = "Laptops";
        String producto = "Sony vaio i7";
        String nombre = "Maria Rodriguez";
        String pais = "Guatemala";
        String ciudad = "Antigua";
        String tarjeta = "5555444433332222";
        String mes = "Septiembre";
        String anio = "2026";

        // --- Flujo de la Prueba ---
        HomePage homePage = new HomePage(driver, wait);
        NavigationBar navigationBar = new NavigationBar(driver, wait);

        homePage.selectCategory(categoria);
        ProductPage productPage = homePage.selectProduct(producto);
        productPage.addProductToCart();

        CartPage cartPage = navigationBar.goToCart();
        PlaceOrderModal orderModal = cartPage.clickPlaceOrder();
        ConfirmationDialog confirmationDialog = orderModal.fillFormAndPurchase(nombre, pais, ciudad, tarjeta, mes, anio);

        // --- Aserciones CORREGIDAS ---
        String confirmationTitle = confirmationDialog.getConfirmationTitle();
        String confirmationDetails = confirmationDialog.getConfirmationDetails();

        Assert.assertEquals(confirmationTitle, "Thank you for your purchase!", "El TÍTULO de la confirmación no es el esperado.");
        Assert.assertTrue(confirmationDetails.contains("Name: " + nombre), "El nombre en los detalles de la confirmación es incorrecto.");
        Assert.assertTrue(confirmationDetails.contains("Card Number: " + tarjeta), "El número de tarjeta en los detalles es incorrecto.");

        confirmationDialog.clickOk();
    }

    @Test(description = "Caso 3: Comprar teléfono y laptop en la misma sesión.")
    public void testCompraDeVariosProductosComoInvitado() {
        // --- Datos de Prueba ---
        String producto1 = "Nokia lumia 1520";
        String producto2 = "Sony vaio i7";
        String nombre = "Cliente Varios";
        String tarjeta = "1111222233334444";

        // --- Flujo de la Prueba ---
        HomePage homePage = new HomePage(driver, wait);
        NavigationBar navigationBar = new NavigationBar(driver, wait);

        homePage.selectCategory("Phones");
        ProductPage phonePage = homePage.selectProduct(producto1);
        phonePage.addProductToCart();

        navigationBar.goToHome();
        homePage.selectCategory("Laptops");
        ProductPage laptopPage = homePage.selectProduct(producto2);
        laptopPage.addProductToCart();

        CartPage cartPage = navigationBar.goToCart();
        Assert.assertTrue(cartPage.isProductInCart(producto1), "El teléfono no fue encontrado en el carrito.");
        Assert.assertTrue(cartPage.isProductInCart(producto2), "La laptop no fue encontrada en el carrito.");

        PlaceOrderModal orderModal = cartPage.clickPlaceOrder();
        ConfirmationDialog confirmationDialog = orderModal.fillFormAndPurchase(nombre, "Guatemala", "Xela", tarjeta, "Octubre", "2027");

        // --- Aserciones CORREGIDAS ---
        String confirmationTitle = confirmationDialog.getConfirmationTitle();
        String confirmationDetails = confirmationDialog.getConfirmationDetails();

        Assert.assertEquals(confirmationTitle, "Thank you for your purchase!", "El TÍTULO de la confirmación no es el esperado.");
        Assert.assertTrue(confirmationDetails.contains("Name: " + nombre), "El nombre en los detalles es incorrecto.");

        confirmationDialog.clickOk();
    }

    @Test(description = "Caso 8: Un usuario registrado compra un monitor.")
    public void testCompraDeMonitorComoUsuarioRegistrado() {
        // --- Datos de Prueba ---
        String username = "marlondepaz";
        String password = "Bladimir$2025";
        String categoria = "Monitors";
        String producto = "Apple monitor 24";

        // --- Flujo de la Prueba ---
        LoginModal loginModal = new LoginModal(driver, wait);
        NavigationBar navigationBar = new NavigationBar(driver, wait);
        HomePage homePage = new HomePage(driver, wait);

        loginModal.login(username, password);
        Assert.assertTrue(navigationBar.getWelcomeMessageText().contains(username), "El inicio de sesión falló.");

        homePage.selectCategory(categoria);
        ProductPage productPage = homePage.selectProduct(producto);
        productPage.addProductToCart();

        CartPage cartPage = navigationBar.goToCart();
        Assert.assertTrue(cartPage.isProductInCart(producto), "El monitor no fue encontrado en el carrito.");

        PlaceOrderModal orderModal = cartPage.clickPlaceOrder();
        ConfirmationDialog confirmationDialog = orderModal.fillFormAndPurchase(username, "Guatemala", "Mixco", "9876543210987654", "Diciembre", "2028");

        // --- Aserciones CORREGIDAS ---
        String confirmationTitle = confirmationDialog.getConfirmationTitle();
        String confirmationDetails = confirmationDialog.getConfirmationDetails();

        Assert.assertEquals(confirmationTitle, "Thank you for your purchase!", "El TÍTULO de la confirmación no es el esperado.");
        Assert.assertTrue(confirmationDetails.contains("Name: " + username), "El nombre en la confirmación no coincide con el del usuario logueado.");

        confirmationDialog.clickOk();
    }
}
