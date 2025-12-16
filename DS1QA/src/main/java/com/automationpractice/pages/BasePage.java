package com.automationpractice.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Classe de base pour tous les Page Objects
 * Contient les méthodes communes utilisées par toutes les pages
 * 
 * @author Automation Practice Team
 * @version 1.0
 */
public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    // Durée d'attente par défaut
    private static final int DEFAULT_TIMEOUT = 20;

    /**
     * Constructeur - Initialise le driver et les éléments de la page
     * 
     * @param driver Instance du WebDriver
     */
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
        PageFactory.initElements(driver, this);
    }

    /**
     * Attend qu'un élément soit visible
     * 
     * @param locator Localisateur de l'élément
     * @return WebElement visible
     */
    protected WebElement waitForElementVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Attend qu'un élément soit visible avec timeout personnalisé
     * 
     * @param locator        Localisateur de l'élément
     * @param timeoutSeconds Timeout en secondes
     * @return WebElement visible
     */
    protected WebElement waitForElementVisible(By locator, int timeoutSeconds) {
        WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        return customWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Attend qu'un élément soit cliquable
     * 
     * @param locator Localisateur de l'élément
     * @return WebElement cliquable
     */
    protected WebElement waitForElementClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Attend qu'un élément soit présent dans le DOM
     * 
     * @param locator Localisateur de l'élément
     * @return WebElement présent
     */
    protected WebElement waitForElementPresent(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    /**
     * Clique sur un élément après avoir attendu qu'il soit cliquable
     * 
     * @param locator Localisateur de l'élément
     */
    protected void clickElement(By locator) {
        waitForElementClickable(locator).click();
    }

    /**
     * Saisit du texte dans un champ après avoir attendu qu'il soit visible
     * 
     * @param locator Localisateur de l'élément
     * @param text    Texte à saisir
     */
    protected void typeText(By locator, String text) {
        WebElement element = waitForElementVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Récupère le texte d'un élément
     * 
     * @param locator Localisateur de l'élément
     * @return Texte de l'élément
     */
    protected String getElementText(By locator) {
        return waitForElementVisible(locator).getText();
    }

    /**
     * Vérifie si un élément est affiché
     * 
     * @param locator Localisateur de l'élément
     * @return true si l'élément est affiché, false sinon
     */
    protected boolean isElementDisplayed(By locator) {
        try {
            return waitForElementVisible(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Scroll jusqu'à un élément
     * 
     * @param locator Localisateur de l'élément
     */
    protected void scrollToElement(By locator) {
        WebElement element = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        sleep(500); // Petit délai pour la stabilisation
    }

    /**
     * Clique sur un élément avec JavaScript (plus fiable que click() standard)
     * 
     * @param element WebElement à cliquer
     */
    protected void javascriptClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    /**
     * Attend un délai en millisecondes
     * 
     * @param milliseconds Durée en millisecondes
     */
    protected void sleep(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Récupère le titre de la page courante
     * 
     * @return Titre de la page
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Récupère l'URL de la page courante
     * 
     * @return URL courante
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
