package com.automationpractice.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object pour la page d'authentification SauceDemo
 * URL: https://www.saucedemo.com/
 */
public class LoginPage extends BasePage {

    // ========================================
    // LOCALISATEURS
    // ========================================

    @FindBy(id = "user-name")
    private WebElement usernameInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;

    // Localisateurs By
    private By usernameLocator = By.id("user-name");
    private By passwordLocator = By.id("password");
    private By loginButtonLocator = By.id("login-button");
    private By errorMessageLocator = By.cssSelector("[data-test='error']");

    // ========================================
    // CONSTRUCTEUR
    // ========================================

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // ========================================
    // ACTIONS
    // ========================================

    /**
     * Se connecte avec username et mot de passe
     * 
     * @param username Nom d'utilisateur
     * @param password Mot de passe
     * @return Instance de HomePage après connexion
     */
    public HomePage login(String username, String password) {
        waitForElementVisible(usernameLocator);
        typeText(usernameLocator, username);
        typeText(passwordLocator, password);
        clickElement(loginButtonLocator);
        return new HomePage(driver);
    }

    // ========================================
    // VÉRIFICATIONS
    // ========================================

    /**
     * Vérifie si la page de connexion est affichée
     * 
     * @return true si affichée, false sinon
     */
    public boolean isLoginPageDisplayed() {
        return isElementDisplayed(usernameLocator);
    }

    /**
     * Vérifie si un message d'erreur est affiché
     * 
     * @return true si erreur affichée, false sinon
     */
    public boolean isErrorMessageDisplayed() {
        return isElementDisplayed(errorMessageLocator);
    }

    /**
     * Récupère le message d'erreur
     * 
     * @return Texte du message d'erreur
     */
    public String getErrorMessage() {
        if (isErrorMessageDisplayed()) {
            return errorMessage.getText();
        }
        return "";
    }
}
