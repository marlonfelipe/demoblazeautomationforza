package com.demoblaze.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.text.SimpleDateFormat;
import java.util.Date;

public class SignupModal extends BasePage {
    private By usernameField = By.id("sign-username");
    private By passwordField = By.id("sign-password");
    private By signupButton = By.xpath("//button[text()='Sign up']");

    public SignupModal(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public String signUp(String username, String password) {
        System.out.println("Intentando registrar con usuario: " + username);
        new NavigationBar(driver, wait).clickSignUp();
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField)).sendKeys(username);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(signupButton).click();

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String alertText = alert.getText();
        alert.accept();
        return alertText;
    }

    public String signUpConUsuarioDinamico(String password) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String usernameUnico = "testuser_" + timestamp;
        return this.signUp(usernameUnico, password);
    }

}
