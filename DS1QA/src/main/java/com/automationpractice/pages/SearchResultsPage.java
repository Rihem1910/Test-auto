package com.automationpractice.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * Page Object pour la page des résultats de recherche
 * Cette page s'affiche après une recherche de produit
 */
public class SearchResultsPage extends BasePage {

    // ========================================
    // LOCALISATEURS
    // ========================================

    @FindBy(className = "product-count")
    private WebElement productCountLabel;

    @FindBy(xpath = "//ul[contains(@class,'product_list')]/li")
    private List<WebElement> productList;

    @FindBy(xpath = "//h1[contains(text(),'Search')]")
    private WebElement searchHeading;

    @FindBy(className = "lighter")
    private WebElement searchQuery;

    // Localisateurs dynamiques
    private By productListLocator = By.xpath("//ul[contains(@class,'product_list')]/li");
    private By firstProductLocator = By
            .xpath("(//ul[contains(@class,'product_list')]/li)[1]//a[@class='product-name']");
    private By productNameLocator = By.className("product-name");
    private By noResultsLocator = By.xpath("//p[contains(@class,'alert') and contains(text(),'No results')]");

    // ========================================
    // CONSTRUCTEUR
    // ========================================

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    // ========================================
    // ACTIONS
    // ========================================

    /**
     * Clique sur le premier produit des résultats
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
     * Clique sur un produit par son index (commence à 1)
     * 
     * @param index Index du produit
     * @return Instance de ProductPage
     */
    public ProductPage clickProductByIndex(int index) {
        By productLocator = By.xpath("(//a[@class='product-name'])[" + index + "]");
        scrollToElement(productLocator);
        clickElement(productLocator);
        return new ProductPage(driver);
    }

    // ========================================
    // VÉRIFICATIONS ET RÉCUPÉRATION DE DONNÉES
    // ========================================

    /**
     * Récupère le nombre de produits trouvés
     * 
     * @return Nombre de produits
     */
    public int getProductCount() {
        waitForElementVisible(productListLocator);
        return productList.size();
    }

    /**
     * Vérifie si des résultats sont affichés
     * 
     * @return true si des produits sont affichés, false sinon
     */
    public boolean areResultsDisplayed() {
        return isElementDisplayed(productListLocator);
    }

    /**
     * Vérifie si le message "No results" est affiché
     * 
     * @return true si aucun résultat, false sinon
     */
    public boolean isNoResultsDisplayed() {
        return isElementDisplayed(noResultsLocator);
    }

    /**
     * Récupère le texte du compteur de produits
     * 
     * @return Texte du compteur
     */
    public String getProductCountText() {
        waitForElementVisible(By.className("product-count"));
        return productCountLabel.getText();
    }

    /**
     * Récupère la requête de recherche affichée
     * 
     * @return Requête de recherche
     */
    public String getSearchQuery() {
        return searchQuery.getText().replace("\"", "").trim();
    }

    /**
     * Récupère le nom du premier produit
     * 
     * @return Nom du premier produit
     */
    public String getFirstProductName() {
        return getElementText(firstProductLocator);
    }

    /**
     * Vérifie si un produit spécifique est dans les résultats
     * 
     * @param productName Nom du produit
     * @return true si le produit est présent, false sinon
     */
    public boolean isProductInResults(String productName) {
        By productLocator = By.xpath("//a[@class='product-name' and contains(text(),'" + productName + "')]");
        return isElementDisplayed(productLocator);
    }
}
