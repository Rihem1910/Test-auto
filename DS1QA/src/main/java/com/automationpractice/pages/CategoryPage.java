package com.automationpractice.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * Page Object pour une page de catégorie de produits
 * S'applique aux catégories Women, Dresses, T-shirts, etc.
 */
public class CategoryPage extends BasePage {

    // ========================================
    // LOCALISATEURS
    // ========================================

    @FindBy(className = "cat-name")
    private WebElement categoryName;

    @FindBy(xpath = "//ul[contains(@class,'product_list')]/li")
    private List<WebElement> productList;

    @FindBy(className = "heading-counter")
    private WebElement productCounter;

    @FindBy(id = "selectProductSort")
    private WebElement sortDropdown;

    // Localisateurs dynamiques
    private By productListLocator = By.xpath("//ul[contains(@class,'product_list')]/li");
    private By firstProductLocator = By
            .xpath("(//ul[contains(@class,'product_list')]/li)[1]//a[@class='product-name']");
    private By addToCartButtonLocator = By.xpath("(//a[contains(@class,'ajax_add_to_cart_button')])[1]");

    // ========================================
    // CONSTRUCTEUR
    // ========================================

    public CategoryPage(WebDriver driver) {
        super(driver);
    }

    // ========================================
    // ACTIONS
    // ========================================

    /**
     * Clique sur le premier produit de la catégorie
     * 
     * @return Instance de ProductPage
     */
    public ProductPage clickFirstProduct() {
        waitForElementClickable(firstProductLocator);
        clickElement(firstProductLocator);
        return new ProductPage(driver);
    }

    /**
     * Clique sur un produit spécifique par son nom
     * 
     * @param productName Nom du produit
     * @return Instance de ProductPage
     */
    public ProductPage clickProductByName(String productName) {
        By productLocator = By.xpath("//a[@class='product-name' and contains(text(),'" + productName + "')]");
        scrollToElement(productLocator);
        clickElement(productLocator);
        return new ProductPage(driver);
    }

    /**
     * Survole le premier produit (pour afficher le bouton "Add to cart")
     */
    public void hoverFirstProduct() {
        WebElement firstProduct = waitForElementVisible(productListLocator);
        org.openqa.selenium.interactions.Actions actions = new org.openqa.selenium.interactions.Actions(driver);
        actions.moveToElement(firstProduct).perform();
        sleep(500);
    }

    // ========================================
    // VÉRIFICATIONS
    // ========================================

    /**
     * Récupère le nom de la catégorie
     * 
     * @return Nom de la catégorie
     */
    public String getCategoryName() {
        waitForElementVisible(By.className("cat-name"));
        return categoryName.getText();
    }

    /**
     * Récupère le nombre de produits dans la catégorie
     * 
     * @return Nombre de produits
     */
    public int getProductCount() {
        waitForElementVisible(productListLocator);
        return productList.size();
    }

    /**
     * Récupère le texte du compteur de produits
     * 
     * @return Texte du compteur (ex: "There are 7 products.")
     */
    public String getProductCounterText() {
        waitForElementVisible(By.className("heading-counter"));
        return productCounter.getText();
    }

    /**
     * Vérifie si des produits sont affichés
     * 
     * @return true si des produits existent, false sinon
     */
    public boolean areProductsDisplayed() {
        return isElementDisplayed(productListLocator) && getProductCount() > 0;
    }

    /**
     * Récupère le nom du premier produit
     * 
     * @return Nom du premier produit
     */
    public String getFirstProductName() {
        return getElementText(firstProductLocator);
    }
}
