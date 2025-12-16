package com.automationpractice.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

/**
 * Page Object pour la page de détail d'un produit
 * Cette page permet de visualiser les détails et d'ajouter le produit au panier
 */
public class ProductPage extends BasePage {

    // ========================================
    // LOCALISATEURS
    // ========================================

    @FindBy(xpath = "//h1[@itemprop='name']")
    private WebElement productName;

    @FindBy(id = "quantity_wanted")
    private WebElement quantityInput;

    @FindBy(id = "group_1")
    private WebElement sizeDropdown;

    @FindBy(xpath = "//button[@name='Submit']")
    private WebElement addToCartButton;

    @FindBy(id = "our_price_display")
    private WebElement productPrice;

    @FindBy(id = "availability_value")
    private WebElement availabilityStatus;

    @FindBy(xpath = "//a[@title='Proceed to checkout']")
    private WebElement proceedToCheckoutButton;

    @FindBy(xpath = "//h2[contains(text(),'Product successfully added')]")
    private WebElement successMessage;

    @FindBy(xpath = "//span[@title='Continue shopping']")
    private WebElement continueShoppingButton;

    // Localisateurs By
    private By productNameLocator = By.xpath("//h1[@itemprop='name']");
    private By addToCartLocator = By.xpath("//button[@name='Submit']");
    private By successMessageLocator = By.xpath("//h2[contains(text(),'Product successfully added')]");
    private By proceedToCheckoutLocator = By.xpath("//a[@title='Proceed to checkout']");
    private By outOfStockLocator = By
            .xpath("//span[@id='availability_value' and contains(text(),'no longer in stock')]");
    private By availabilityLocator = By.id("availability_value");

    // ========================================
    // CONSTRUCTEUR
    // ========================================

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    // ========================================
    // ACTIONS
    // ========================================

    /**
     * Sélectionne la taille du produit
     * 
     * @param size Taille (S, M, L, etc.)
     */
    public void selectSize(String size) {
        waitForElementVisible(By.id("group_1"));
        Select select = new Select(sizeDropdown);
        select.selectByVisibleText(size);
        sleep(500);
    }

    /**
     * Définit la quantité de produit
     * 
     * @param quantity Quantité désirée
     */
    public void setQuantity(int quantity) {
        waitForElementVisible(By.id("quantity_wanted"));
        quantityInput.clear();
        quantityInput.sendKeys(String.valueOf(quantity));
    }

    /**
     * Augmente la quantité avec le bouton +
     */
    public void increaseQuantity() {
        By increaseButton = By.xpath("//i[@class='icon-plus']");
        clickElement(increaseButton);
        sleep(300);
    }

    /**
     * Diminue la quantité avec le bouton -
     */
    public void decreaseQuantity() {
        By decreaseButton = By.xpath("//i[@class='icon-minus']");
        clickElement(decreaseButton);
        sleep(300);
    }

    /**
     * Clique sur le bouton "Add to cart"
     */
    public void clickAddToCart() {
        scrollToElement(addToCartLocator);
        waitForElementClickable(addToCartLocator);
        clickElement(addToCartLocator);
    }

    /**
     * Ajoute le produit au panier avec les paramètres par défaut
     */
    public void addProductToCart() {
        clickAddToCart();
        waitForElementVisible(successMessageLocator);
    }

    /**
     * Ajoute le produit au panier avec taille et quantité spécifiques
     * 
     * @param size     Taille du produit
     * @param quantity Quantité
     */
    public void addProductToCart(String size, int quantity) {
        selectSize(size);
        setQuantity(quantity);
        clickAddToCart();
        waitForElementVisible(successMessageLocator);
    }

    /**
     * Clique sur "Proceed to checkout" après ajout au panier
     * 
     * @return Instance de CartPage
     */
    public CartPage proceedToCheckout() {
        waitForElementClickable(proceedToCheckoutLocator);
        clickElement(proceedToCheckoutLocator);
        return new CartPage(driver);
    }

    /**
     * Clique sur "Continue shopping" après ajout au panier
     * 
     * @return Instance de HomePage
     */
    public HomePage continueShopping() {
        waitForElementClickable(By.xpath("//span[@title='Continue shopping']"));
        continueShoppingButton.click();
        return new HomePage(driver);
    }

    // ========================================
    // VÉRIFICATIONS
    // ========================================

    /**
     * Récupère le nom du produit
     * 
     * @return Nom du produit
     */
    public String getProductName() {
        return getElementText(productNameLocator);
    }

    /**
     * Récupère le prix du produit
     * 
     * @return Prix du produit
     */
    public String getProductPrice() {
        waitForElementVisible(By.id("our_price_display"));
        return productPrice.getText();
    }

    /**
     * Récupère la quantité actuelle
     * 
     * @return Quantité
     */
    public int getQuantity() {
        return Integer.parseInt(quantityInput.getAttribute("value"));
    }

    /**
     * Vérifie si le produit est disponible
     * 
     * @return true si disponible, false sinon
     */
    public boolean isProductAvailable() {
        try {
            waitForElementVisible(availabilityLocator);
            String status = availabilityStatus.getText().toLowerCase();
            return status.contains("in stock") && !status.contains("no longer");
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Vérifie si le produit est en rupture de stock
     * 
     * @return true si en rupture, false sinon
     */
    public boolean isOutOfStock() {
        return isElementDisplayed(outOfStockLocator);
    }

    /**
     * Récupère le statut de disponibilité du produit
     * 
     * @return Texte du statut
     */
    public String getAvailabilityStatus() {
        try {
            waitForElementVisible(availabilityLocator);
            return availabilityStatus.getText();
        } catch (Exception e) {
            return "Unknown";
        }
    }

    /**
     * Vérifie si le message de succès est affiché
     * 
     * @return true si affiché, false sinon
     */
    public boolean isSuccessMessageDisplayed() {
        return isElementDisplayed(successMessageLocator);
    }

    /**
     * Vérifie si le bouton "Proceed to checkout" est affiché
     * 
     * @return true si affiché, false sinon
     */
    public boolean isProceedToCheckoutDisplayed() {
        return isElementDisplayed(proceedToCheckoutLocator);
    }

    /**
     * Récupère le texte du message de succès
     * 
     * @return Texte du message
     */
    public String getSuccessMessage() {
        return getElementText(successMessageLocator);
    }
}
