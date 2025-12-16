package com.automationpractice.tests;

import com.automationpractice.utils.ConfigReader;
import com.automationpractice.utils.DriverManager;
import com.automationpractice.utils.ExtentReportManager;
import com.automationpractice.utils.ScreenshotUtil;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

/**
 * Classe de base pour tous les tests
 * Gère l'initialisation et la fermeture du WebDriver
 * Gère également les rapports ExtentReports
 * 
 * @author Automation Practice Team
 * @version 1.0
 */
public class BaseTest {

    protected WebDriver driver;
    protected String baseUrl;

    /**
     * Configuration initiale avant toute la suite de tests
     */
    @BeforeSuite
    public void setupSuite() {
        System.out.println("========================================");
        System.out.println("Démarrage de la suite de tests");
        System.out.println("========================================");

        // Initialiser le rapport ExtentReports
        ExtentReportManager.createReport();
    }

    /**
     * Configuration avant chaque classe de test
     */
    @BeforeClass
    public void setupClass() {
        System.out.println("Initialisation de la classe de test: " + this.getClass().getSimpleName());
    }

    /**
     * Configuration avant chaque méthode de test
     * Initialise le WebDriver et ouvre l'URL de base
     */
    @BeforeMethod
    public void setup() {
        System.out.println("----------------------------------------");
        System.out.println("Initialisation du test...");

        // Récupérer le navigateur depuis les propriétés système ou config
        String browser = System.getProperty("browser");
        if (browser == null || browser.isEmpty()) {
            browser = ConfigReader.getBrowser();
        }

        System.out.println("Navigateur: " + browser);

        // Initialiser le driver
        driver = DriverManager.getDriver(browser);

        // Récupérer l'URL de base
        baseUrl = ConfigReader.getBaseUrl();

        // Naviguer vers l'URL de base
        driver.get(baseUrl);
        System.out.println("Navigation vers: " + baseUrl);
    }

    /**
     * Nettoyage après chaque méthode de test
     * Capture un screenshot en cas d'échec
     * 
     * @param result Résultat du test
     */
    @AfterMethod
    public void tearDown(ITestResult result) {
        System.out.println("Nettoyage après le test...");

        // Capture screenshot en cas d'échec
        if (result.getStatus() == ITestResult.FAILURE) {
            System.out.println("Test ÉCHOUÉ: " + result.getName());
            String screenshotPath = ScreenshotUtil.captureFailedTestScreenshot(driver, result.getName());

            // Attacher le screenshot au rapport
            if (screenshotPath != null) {
                ExtentReportManager.attachScreenshot(screenshotPath);
            }

            // Logger l'échec
            ExtentReportManager.logFail("Test échoué: " + result.getThrowable().getMessage());
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            System.out.println("Test RÉUSSI: " + result.getName());
            ExtentReportManager.logPass("Test réussi avec succès");
        } else if (result.getStatus() == ITestResult.SKIP) {
            System.out.println("Test IGNORÉ: " + result.getName());
            ExtentReportManager.logWarning("Test ignoré");
        }

        // Fermer le navigateur
        DriverManager.quitDriver();
        System.out.println("Navigateur fermé");
        System.out.println("----------------------------------------");
    }

    /**
     * Nettoyage après la classe de test
     */
    @AfterClass
    public void tearDownClass() {
        System.out.println("Fin de la classe de test: " + this.getClass().getSimpleName());
    }

    /**
     * Nettoyage final après toute la suite de tests
     */
    @AfterSuite
    public void tearDownSuite() {
        System.out.println("========================================");
        System.out.println("Fin de la suite de tests");
        System.out.println("========================================");

        // Finaliser le rapport
        ExtentReportManager.flushReport();
        System.out.println("Rapport généré avec succès");
    }

    /**
     * Méthode utilitaire pour attendre
     * 
     * @param milliseconds Durée en millisecondes
     */
    protected void waitFor(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
