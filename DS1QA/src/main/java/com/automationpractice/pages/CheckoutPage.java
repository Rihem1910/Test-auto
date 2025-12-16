package com.automationpractice.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object pour le processus de checkout SauceDemo
 * URL: https://www.saucedemo.com/checkout-step-one.html
 */
public class CheckoutPage extends BasePage {

    // ========================================
    // LOCALISATEURS - Step 1 (Information)
    // ========================================

    @FindBy(id = "first-name")
    private WebElement firstNameInput;

    @FindBy(id = "last-name")
    private WebElement lastNameInput;

    @FindBy(id = "postal-code")
    private WebElement postalCodeInput;

    @FindBy(id = "continue")
    private WebElement continueButton;

    @FindBy(id = "cancel")
    private WebElement cancelButton;

    // Step 2 (Overview)
    @FindBy(id = "finish")
    private WebElement finishButton;

    @FindBy(className = "summary_total_label")
    private WebElement totalPrice;

    // Step 3 (Complete)
    @FindBy(className = "complete-header")
    private WebElement completeHeader;

    @FindBy(className = "complete-text")
    private WebElement completeText;

    @FindBy(id = "back-to-products")
    private WebElement backToProductsButton;

    // Localisateurs By
    private By firstNameLocator = By.id("first-name");
    private By lastNameLocator = By.id("last-name");
    private By postalCodeLocator = By.id("postal-code");
    private By continueButtonLocator = By.id("continue");
    private By finishButtonLocator = By.id("finish");
    private By completeHeaderLocator = By.className("complete-header");

    // ========================================
    // CONSTRUCTEUR
    // ========================================

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    // ========================================
    // ACTIONS
    // ========================================

    /**
     * Remplit les informations de checkout (Step 1)
     * 
     * @param firstName  Prénom
     * @param lastName   Nom
     * @param postalCode Code postal
     */
    public void fillCheckoutInformation(String firstName, String lastName, String postalCode) {
        waitForElementVisible(firstNameLocator);
        typeText(firstNameLocator, firstName);
        typeText(lastNameLocator, lastName);
        typeText(postalCodeLocator, postalCode);
    }

    /**
     * Clique sur Continue (Step 1)
     */
    public void clickContinue() {
        clickElement(continueButtonLocator);
        sleep(500);
    }

    /**
     * Clique sur Finish (Step 2)
     */
    public void clickFinish() {
        waitForElementClickable(finishButtonLocator);
        clickElement(finishButtonLocator);
        sleep(1000);
    }

    /**
     * Complète tout le processus de checkout
     * 
     * @param firstName  Prénom
     * @param lastName   Nom
     * @param postalCode Code postal
     */
    public void completeCheckout(String firstName, String lastName, String postalCode) {
        fillCheckoutInformation(firstName, lastName, postalCode);
        clickContinue();
        clickFinish();
    }

    /**
     * Retourne à la page des produits après commande
     * 
     * @return Instance de HomePage
     */
    public HomePage backToProducts() {
        waitForElementClickable(By.id("back-to-products"));
        clickElement(By.id("back-to-products"));
        return new HomePage(driver);
    }

    // ========================================
    // VÉRIFICATIONS
    // ========================================

    /**
     * Vérifie si la commande a été confirmée avec succès
     * 
     * @return true si confirmée, false sinon
     */
    public boolean isOrderConfirmed() {
        return isElementDisplayed(completeHeaderLocator);
    }

    /**
     * Récupère le message de confirmation
     * 
     * @return Texte du message de confirmation
     */
    public String getConfirmationMessage() {
        waitForElementVisible(completeHeaderLocator);
        return completeHeader.getText();
    }

    /**
     * Récupère le texte de remerciement
     * 
     * @return Texte complet
     */
    public String getCompleteText() {
        return completeText.getText();
    }

    /**
     * Vérifie si on est sur la page de checkout
     * 
     * @return true si sur la page, false sinon
     */
    public boolean isCheckoutPageDisplayed() {
        return isElementDisplayed(firstNameLocator);
    }
}
