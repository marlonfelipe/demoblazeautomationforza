package com.demoblaze.tests;

import com.demoblaze.base.BaseTest;
import com.demoblaze.pages.LoginModal;
import com.demoblaze.pages.NavigationBar;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PruebasDeLogin extends BaseTest {
    @Test(description = "Caso 6: Un usuario inicia sesión exitosamente.")
    public void testInicioDeSesionExitoso() {
        String username = "marlondepaz";
        LoginModal loginModal = new LoginModal(driver, wait);
        loginModal.login(username, "Bladimir$2025");

        NavigationBar navigationBar = new NavigationBar(driver, wait);
        String welcomeMessage = navigationBar.getWelcomeMessageText();
        Assert.assertTrue(welcomeMessage.contains(username), "El mensaje de bienvenida no contiene el nombre de usuario.");
    }

    @Test(description = "Caso 7: Un usuario no puede iniciar sesión por contraseña inválida.")
    public void testLoginConContrasenaInvalida() {
        LoginModal loginModal = new LoginModal(driver, wait);
        String alertMessage = loginModal.loginConError("marlondepaz", "passwordincorrecto");
        Assert.assertEquals(alertMessage, "Wrong password.", "El mensaje de error de contraseña incorrecta no fue el esperado.");
    }

}
