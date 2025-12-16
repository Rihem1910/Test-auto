package com.automationpractice.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

/**
 * Classe utilitaire pour gérer les instances de WebDriver
 * Utilise WebDriverManager pour la gestion automatique des drivers
 * 
 * @author Automation Practice Team
 * @version 1.0
 */
public class DriverManager {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    /**
     * Initialise le WebDriver selon le navigateur spécifié
     * 
     * @param browser Nom du navigateur (chrome, firefox, edge)
     * @return Instance de WebDriver
     */
    public static WebDriver getDriver(String browser) {
        if (driver.get() == null) {
            driver.set(createDriver(browser));
        }
        return driver.get();
    }

    /**
     * Crée une nouvelle instance de WebDriver
     * 
     * @param browser Nom du navigateur
     * @return Instance de WebDriver configurée
     */
    private static WebDriver createDriver(String browser) {
        WebDriver webDriver;

        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--start-maximized");
                chromeOptions.addArguments("--disable-notifications");
                chromeOptions.addArguments("--disable-popup-blocking");
                chromeOptions.addArguments("--disable-save-password-bubble");
                chromeOptions.setExperimentalOption("prefs",
                        java.util.Map.of("credentials_enable_service", false,
                                "profile.password_manager_enabled", false));
                // Décommenter pour mode headless
                // chromeOptions.addArguments("--headless");
                webDriver = new ChromeDriver(chromeOptions);
                break;

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                firefoxOptions.addArguments("--start-maximized");
                webDriver = new FirefoxDriver(firefoxOptions);
                break;

            case "edge":
                WebDriverManager.edgedriver().setup();
                EdgeOptions edgeOptions = new EdgeOptions();
                edgeOptions.addArguments("--start-maximized");
                webDriver = new EdgeDriver(edgeOptions);
                break;

            default:
                // Par défaut: Chrome
                WebDriverManager.chromedriver().setup();
                ChromeOptions defaultOptions = new ChromeOptions();
                defaultOptions.addArguments("--start-maximized");
                defaultOptions.addArguments("--disable-notifications");
                webDriver = new ChromeDriver(defaultOptions);
                break;
        }

        // Configuration des timeouts
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        webDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        webDriver.manage().deleteAllCookies();

        return webDriver;
    }

    /**
     * Récupère le driver actuel du thread
     * 
     * @return Instance de WebDriver
     */
    public static WebDriver getCurrentDriver() {
        return driver.get();
    }

    /**
     * Ferme le navigateur et nettoie le driver
     */
    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
