package com.demoblaze.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class NavigationBar extends BasePage {
    private By homeLink = By.xpath("//a[contains(text(),'Home')]");
    private By cartLink = By.id("cartur");
    private By loginLink = By.id("login2");
    private By signupLink = By.id("signin2");
    private By welcomeMessage = By.id("nameofuser");

    public NavigationBar(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public HomePage goToHome() {
        wait.until(ExpectedConditions.elementToBeClickable(homeLink)).click();
        return new HomePage(driver, wait);
    }

    public CartPage goToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
        return new CartPage(driver, wait);
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
    }

    public void clickSignUp() {
        wait.until(ExpectedConditions.elementToBeClickable(signupLink)).click();
    }

    public String getWelcomeMessageText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeMessage)).getText();
    }

}
