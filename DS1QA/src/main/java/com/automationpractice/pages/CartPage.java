package com.automationpractice.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * Page Object pour la page du panier SauceDemo
 * URL: https://www.saucedemo.com/cart.html
 */
public class CartPage extends BasePage {

    // ========================================
    // LOCALISATEURS
    // ========================================

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(id = "continue-shopping")
    private WebElement continueShoppingButton;

    @FindBy(css = "[data-test='remove-sauce-labs-backpack']")
    private WebElement removeButton;

    // Localisateurs By
    private By pageTitleLocator = By.className("title");
    private By cartItemsLocator = By.className("cart_item");
    private By checkoutButtonLocator = By.id("checkout");
    private By continueShoppingLocator = By.id("continue-shopping");

    // ========================================
    // CONSTRUCTEUR
    // ========================================

    public CartPage(WebDriver driver) {
        super(driver);
    }

    // ========================================
    // ACTIONS
    // ========================================

    /**
     * Clique sur "Checkout"
     * 
     * @return Instance de CheckoutPage
     */
    public CheckoutPage proceedToCheckout() {
        waitForElementClickable(checkoutButtonLocator);
        clickElement(checkoutButtonLocator);
        return new CheckoutPage(driver);
    }

    /**
     * Retourne à la page de produits
     * 
     * @return Instance de HomePage
     */
    public HomePage continueShopping() {
        clickElement(continueShoppingLocator);
        return new HomePage(driver);
    }

    /**
     * Supprime un produit du panier par son nom
     * 
     * @param productName Nom du produit
     */
    public void removeProduct(String productName) {
        String buttonId = "remove-" + productName.toLowerCase().replace(" ", "-");
        By removeButtonLocator = By.id(buttonId);
        clickElement(removeButtonLocator);
        sleep(500);
    }

    /**
     * Supprime le premier produit du panier
     */
    public void removeFirstProduct() {
        if (!cartItems.isEmpty()) {
            WebElement firstItem = cartItems.get(0);
            WebElement removeBtn = firstItem.findElement(By.cssSelector("button[id^='remove']"));
            removeBtn.click();
            sleep(500);
        }
    }

    // ========================================
    // VÉRIFICATIONS
    // ========================================

    /**
     * Récupère le nombre de produits dans le panier
     * 
     * @return Nombre de produits
     */
    public int getCartItemsCount() {
        try {
            waitForElementVisible(cartItemsLocator);
            return cartItems.size();
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * Vérifie si le panier est vide
     * 
     * @return true si vide, false sinon
     */
    public boolean isCartEmpty() {
        return cartItems.isEmpty();
    }

    /**
     * Récupère le nom du premier produit dans le panier
     * 
     * @return Nom du produit
     */
    public String getFirstProductName() {
        if (!cartItems.isEmpty()) {
            return cartItems.get(0).findElement(By.className("inventory_item_name")).getText();
        }
        return "";
    }

    /**
     * Vérifie si un produit spécifique est dans le panier
     * 
     * @param productName Nom du produit
     * @return true si présent, false sinon
     */
    public boolean isProductInCart(String productName) {
        for (WebElement item : cartItems) {
            String itemName = item.findElement(By.className("inventory_item_name")).getText();
            if (itemName.equals(productName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Vérifie si la page du panier est affichée
     * 
     * @return true si affichée, false sinon
     */
    public boolean isCartPageDisplayed() {
        try {
            sleep(2000);

            // Vérifier l'URL d'abord
            String currentUrl = driver.getCurrentUrl();

            // Attendre que le titre soit visible
            waitForElementVisible(pageTitleLocator, 10);
            String title = pageTitle.getText();

            return currentUrl.contains("cart") &&
                    (title.contains("Cart") || title.contains("Your Cart"));
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Récupère le titre de la page
     * 
     * @return titre
     */
    public String getPageTitle() {
        return pageTitle.getText();
    }
}
