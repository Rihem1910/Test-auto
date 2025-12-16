package com.automationpractice.tests;

import com.automationpractice.pages.*;
import com.automationpractice.utils.ConfigReader;
import com.automationpractice.utils.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Classe de test E2E pour SauceDemo
 * Tests du parcours complet d'achat sur https://www.saucedemo.com/
 * 
 * @author Automation Practice Team
 * @version 2.0
 */
public class SauceDemoE2ETests extends BaseTest {

    /**
     * Test E2E complet: Login → Ajout produit → Checkout
     * 
     * Étapes:
     * 1. Connexion à SauceDemo
     * 2. Vérification de la page d'inventaire
     * 3. Ajout d'un produit au panier
     * 4. Vérification du panier
     * 5. Checkout avec informations
     * 6. Confirmation de la commande
     */
    @Test(priority = 1, description = "Test E2E - Login et achat complet")
    public void testCompleteE2EPurchaseFlow() {
        ExtentReportManager.createTest("Test E2E - Achat Complet SauceDemo", "E2E Tests");
        ExtentReportManager.logInfo("Démarrage du test E2E complet");

        // 1. Connexion
        ExtentReportManager.logInfo("Étape 1: Connexion à SauceDemo");
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Page de login devrait être visible");

        String username = ConfigReader.getProperty("username");
        String password = ConfigReader.getProperty("password");
        HomePage homePage = loginPage.login(username, password);
        waitFor(2000);
        ExtentReportManager.logPass("Connexion réussie");

        // 2. Vérification de la page d'inventaire
        ExtentReportManager.logInfo("Étape 2: Vérification de la page d'inventaire");
        Assert.assertTrue(homePage.isInventoryPageDisplayed(), "Page d'inventaire devrait être affichée");
        int productCount = homePage.getProductCount();
        Assert.assertTrue(productCount > 0, "Des produits devraient être disponibles");
        ExtentReportManager.logPass("Page d'inventaire chargée: " + productCount + " produits disponibles");

        // 3. Ajout d'un produit au panier
        ExtentReportManager.logInfo("Étape 3: Ajout d'un produit au panier");
        String productName = homePage.addFirstProductToCart();
        waitFor(1000);
        ExtentReportManager.logPass("Produit ajouté: " + productName);

        // 4. Vérification du panier
        ExtentReportManager.logInfo("Étape 4: Vérification du panier");
        CartPage cartPage = homePage.clickCart();
        waitFor(2000);

        Assert.assertTrue(cartPage.isCartPageDisplayed(), "Page du panier devrait être affichée");
        Assert.assertFalse(cartPage.isCartEmpty(), "Le panier ne devrait pas être vide");
        Assert.assertEquals(cartPage.getCartItemsCount(), 1, "Le panier devrait contenir 1 article");
        ExtentReportManager.logPass("Panier vérifié avec succès");

        // 5. Checkout
        ExtentReportManager.logInfo("Étape 5: Processus de checkout");
        CheckoutPage checkoutPage = cartPage.proceedToCheckout();
        waitFor(2000);

        Assert.assertTrue(checkoutPage.isCheckoutPageDisplayed(), "Page de checkout devrait être affichée");
        checkoutPage.completeCheckout("John", "Doe", "12345");
        waitFor(3000);
        ExtentReportManager.logPass("Informations de checkout remplies");

        // 6. Vérification de la confirmation
        ExtentReportManager.logInfo("Étape 6: Vérification de la confirmation");
        Assert.assertTrue(checkoutPage.isOrderConfirmed(), "La commande devrait être confirmée");
        String confirmationMsg = checkoutPage.getConfirmationMessage();
        Assert.assertTrue(confirmationMsg.contains("Thank you"), "Message de confirmation attendu");
        ExtentReportManager.logPass("Commande confirmée avec succès: " + confirmationMsg);

        ExtentReportManager.logPass("Test E2E complet terminé avec succès");
    }

    /**
     * Test: Ajout de plusieurs produits au panier
     * 
     * Étapes:
     * 1. Connexion
     * 2. Ajout de 3 produits
     * 3. Vérification du compteur panier
     * 4. Vérification du panier
     */
    @Test(priority = 2, description = "Test ajout multiple de produits")
    public void testMultipleProductsAddToCart() {
        ExtentReportManager.createTest("Test Ajout Multiple - SauceDemo", "E2E Tests");
        ExtentReportManager.logInfo("Démarrage du test d'ajout multiple");

        // 1. Connexion
        LoginPage loginPage = new LoginPage(driver);
        String username = ConfigReader.getProperty("username");
        String password = ConfigReader.getProperty("password");
        HomePage homePage = loginPage.login(username, password);
        waitFor(1000);

        // 2. Ajout de produits
        ExtentReportManager.logInfo("Ajout de produits spécifiques au panier");

        homePage.addProductToCart("sauce-labs-backpack");
        waitFor(500);
        Assert.assertEquals(homePage.getCartItemCount(), 1, "Panier devrait contenir 1 article");

        homePage.addProductToCart("sauce-labs-bike-light");
        waitFor(500);
        Assert.assertEquals(homePage.getCartItemCount(), 2, "Panier devrait contenir 2 articles");

        homePage.addProductToCart("sauce-labs-bolt-t-shirt");
        waitFor(500);
        Assert.assertEquals(homePage.getCartItemCount(), 3, "Panier devrait contenir 3 articles");

        ExtentReportManager.logPass("3 produits ajoutés avec succès");

        // 3. Vérification du panier
        CartPage cartPage = homePage.clickCart();
        waitFor(1000);

        int itemsInCart = cartPage.getCartItemsCount();
        Assert.assertEquals(itemsInCart, 3, "Le panier devrait contenir 3 articles");
        ExtentReportManager.logPass("Panier vérifié: " + itemsInCart + " articles");

        ExtentReportManager.logPass("Test d'ajout multiple terminé");
    }

    /**
     * Test: Modification du panier (suppression)
     * 
     * Étapes:
     * 1. Connexion
     * 2. Ajout de 2 produits
     * 3. Accès au panier
     * 4. Suppression d'un produit
     * 5. Vérification
     */
    @Test(priority = 3, description = "Test modification du panier")
    public void testCartModifications() {
        ExtentReportManager.createTest("Test Modification Panier - SauceDemo", "E2E Tests");
        ExtentReportManager.logInfo("Démarrage du test de modification");

        // 1. Connexion
        LoginPage loginPage = new LoginPage(driver);
        String username = ConfigReader.getProperty("username");
        String password = ConfigReader.getProperty("password");
        HomePage homePage = loginPage.login(username, password);
        waitFor(1000);

        // 2. Ajout de 2 produits
        ExtentReportManager.logInfo("Ajout de 2 produits");
        homePage.addProductToCart("sauce-labs-backpack");
        waitFor(500);
        homePage.addProductToCart("sauce-labs-bike-light");
        waitFor(500);
        Assert.assertEquals(homePage.getCartItemCount(), 2, "Panier devrait contenir 2 articles");

        // 3. Accès au panier
        CartPage cartPage = homePage.clickCart();
        waitFor(1000);
        Assert.assertEquals(cartPage.getCartItemsCount(), 2, "Panier devrait avoir 2 articles");
        ExtentReportManager.logPass("2 articles dans le panier");

        // 4. Suppression d'un produit
        ExtentReportManager.logInfo("Suppression d'un produit");
        cartPage.removeFirstProduct();
        waitFor(1000);

        // 5. Vérification
        int remainingItems = cartPage.getCartItemsCount();
        Assert.assertEquals(remainingItems, 1, "Il devrait rester 1 article");
        ExtentReportManager.logPass("Produit supprimé, reste: " + remainingItems + " article");

        ExtentReportManager.logPass("Test de modification terminé");
    }

    /**
     * Test: Workflow shopping complet avec retour
     * 
     * Étapes:
     * 1. Connexion
     * 2. Ajout produit
     * 3. Continuer shopping
     * 4. Ajout second produit
     * 5. Checkout
     */
    @Test(priority = 4, description = "Test workflow shopping complet")
    public void testContinueShoppingWorkflow() {
        ExtentReportManager.createTest("Test Continue Shopping - SauceDemo", "E2E Tests");
        ExtentReportManager.logInfo("Démarrage du test de workflow shopping");

        // 1. Connexion
        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = loginPage.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password"));
        waitFor(1000);

        // 2. Ajout premier produit
        ExtentReportManager.logInfo("Ajout du premier produit");
        homePage.addProductToCart("sauce-labs-backpack");

        // 3. Aller au panier
        CartPage cartPage = homePage.clickCart();
        waitFor(1000);
        Assert.assertEquals(cartPage.getCartItemsCount(), 1);

        // 4. Continuer shopping
        ExtentReportManager.logInfo("Retour au shopping");
        HomePage homePage2 = cartPage.continueShopping();
        waitFor(1000);

        // 5. Ajout second produit
        ExtentReportManager.logInfo("Ajout du deuxième produit");
        homePage2.addProductToCart("sauce-labs-bike-light");
        Assert.assertEquals(homePage2.getCartItemCount(), 2);

        // 6. Checkout final
        CartPage cartPage2 = homePage2.clickCart();
        waitFor(1000);
        Assert.assertEquals(cartPage2.getCartItemsCount(), 2);
        ExtentReportManager.logPass("2 produits dans le panier après continue shopping");

        CheckoutPage checkoutPage = cartPage2.proceedToCheckout();
        checkoutPage.completeCheckout("Jane", "Smith", "54321");
        waitFor(2000);

        Assert.assertTrue(checkoutPage.isOrderConfirmed());
        ExtentReportManager.logPass("Workflow complet terminé avec succès");
    }
}
