package com.demoblaze.tests;

import com.demoblaze.base.BaseTest;
import com.demoblaze.pages.SignupModal;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PruebasDeRegistro extends BaseTest {
    @Test(description = "Caso 4: Un usuario no registrado crea una cuenta exitosamente.")
    public void testCreacionDeCuentaExitosa() {
        SignupModal signupModal = new SignupModal(driver, wait);
        String alertMessage = signupModal.signUpConUsuarioDinamico("password123");
        Assert.assertEquals(alertMessage, "Sign up successful.", "El mensaje de registro exitoso no fue el esperado.");
    }

    @Test(description = "Caso 5: Un usuario no puede crear una cuenta porque ya existe.")
    public void testCreacionDeCuentaConUsuarioExistente() {
        SignupModal signupModal = new SignupModal(driver, wait);
        String alertMessage = signupModal.signUp("marlondepaz", "password123");
        Assert.assertEquals(alertMessage, "This user already exist.", "El mensaje de error de usuario existente no fue el esperado.");
    }

}
