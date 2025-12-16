package com.automationpractice.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

/**
 * Page Object pour la page d'inventaire SauceDemo
 * URL: https://www.saucedemo.com/inventory.html
 * 
 * Cette classe encapsule tous les éléments et actions de la page des produits
 */
public class HomePage extends BasePage {

    // ========================================
    // LOCALISATEURS (FindBy)
    // ========================================

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartLink;

    @FindBy(className = "shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuButton;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;

    @FindBy(className = "product_sort_container")
    private WebElement sortDropdown;

    @FindBy(className = "inventory_item")
    private List<WebElement> products;

    // Localisateurs By pour méthodes personnalisées
    private By pageTitleLocator = By.className("title");
    private By cartLinkLocator = By.className("shopping_cart_link");
    private By cartBadgeLocator = By.className("shopping_cart_badge");
    private By productsLocator = By.className("inventory_item");

    // ========================================
    // CONSTRUCTEUR
    // ========================================

    /**
     * Constructeur de la page d'accueil (inventaire)
     * 
     * @param driver Instance du WebDriver
     */
    public HomePage(WebDriver driver) {
        super(driver);
    }

    // ========================================
    // ACTIONS DE LA PAGE
    // ========================================

    /**
     * Ajoute le premier produit au panier (Sauce Labs Backpack)
     * 
     * @return nom du produit ajouté
     */
    public String addFirstProductToCart() {
        waitForElementVisible(productsLocator);

        // Utiliser l'ID spécifique du premier produit (Sauce Labs Backpack)
        By addButtonLocator = By.id("add-to-cart-sauce-labs-backpack");
        By removeButtonLocator = By.id("remove-sauce-labs-backpack");

        // Récupérer le nom du produit
        WebElement firstProduct = products.get(0);
        String productName = firstProduct.findElement(By.className("inventory_item_name")).getText();

        // Attendre que le bouton soit visible et cliquable
        waitForElementVisible(addButtonLocator);
        waitForElementClickable(addButtonLocator);
        WebElement addButton = driver.findElement(addButtonLocator);

        // Utiliser JavaScript click pour plus de fiabilité
        javascriptClick(addButton);
        sleep(1000);

        // Vérifier que le bouton a changé en "Remove" (confirmation d'ajout)
        waitForElementVisible(removeButtonLocator);
        sleep(500);

        return productName;
    }

    /**
     * Ajoute un produit spécifique au panier par son nom
     * 
     * @param productName Nom du produit (format: sauce-labs-backpack)
     */
    public void addProductToCart(String productName) {
        String buttonId = "add-to-cart-" + productName.toLowerCase().replace(" ", "-");
        By addButtonLocator = By.id(buttonId);

        waitForElementClickable(addButtonLocator);
        WebElement addButton = driver.findElement(addButtonLocator);
        javascriptClick(addButton);

        // Vérifier que le bouton a changé en "Remove"
        String removeButtonId = "remove-" + productName.toLowerCase().replace(" ", "-");
        By removeButtonLocator = By.id(removeButtonId);
        waitForElementVisible(removeButtonLocator);
        sleep(300);
    }

    /**
     * Récupère le nombre de produits dans le panier
     * 
     * @return nombre d'articles
     */
    public int getCartItemCount() {
        try {
            sleep(300); // Attendre que le badge se mette à jour
            WebElement badge = driver.findElement(cartBadgeLocator);
            return Integer.parseInt(badge.getText());
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * Clique sur le panier
     * 
     * @return Instance de CartPage
     */
    public CartPage clickCart() {
        waitForElementClickable(cartLinkLocator);
        WebElement cartElement = driver.findElement(cartLinkLocator);
        javascriptClick(cartElement);
        sleep(1000);
        return new CartPage(driver);
    }

    /**
     * Ouvre le menu
     */
    public void openMenu() {
        clickElement(By.id("react-burger-menu-btn"));
        sleep(500);
    }

    /**
     * Se déconnecte
     */
    public void logout() {
        openMenu();
        clickElement(By.id("logout_sidebar_link"));
    }

    // ========================================
    // VÉRIFICATIONS
    // ========================================

    /**
     * Vérifie si la page d'inventaire est affichée
     * 
     * @return true si affichée, false sinon
     */
    public boolean isInventoryPageDisplayed() {
        return isElementDisplayed(pageTitleLocator) &&
                pageTitle.getText().equals("Products");
    }

    /**
     * Récupère le nombre de produits affichés
     * 
     * @return nombre de produits
     */
    public int getProductCount() {
        waitForElementVisible(productsLocator);
        return products.size();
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
