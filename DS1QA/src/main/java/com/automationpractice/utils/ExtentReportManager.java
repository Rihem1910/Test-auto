package com.automationpractice.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Classe utilitaire pour gérer les rapports ExtentReports
 * Génère des rapports HTML détaillés des résultats de tests
 * 
 * @author Automation Practice Team
 * @version 1.0
 */
public class ExtentReportManager {

    private static ExtentReports extentReports;
    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    /**
     * Initialise le rapport ExtentReports
     * 
     * @return Instance de ExtentReports
     */
    public static ExtentReports createReport() {
        if (extentReports == null) {
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String reportPath = System.getProperty("user.dir") + "/test-output/ExtentReport_" + timestamp + ".html";

            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);

            // Configuration du rapport
            sparkReporter.config().setDocumentTitle("Automation Practice - Test Report");
            sparkReporter.config().setReportName("E-Commerce Functional Test Report");
            sparkReporter.config().setTheme(Theme.STANDARD);
            sparkReporter.config().setEncoding("UTF-8");

            extentReports = new ExtentReports();
            extentReports.attachReporter(sparkReporter);

            // Informations système
            extentReports.setSystemInfo("Application", "SauceDemo E-Commerce");
            extentReports.setSystemInfo("Environment", "Test");
            extentReports.setSystemInfo("User", System.getProperty("user.name"));
            extentReports.setSystemInfo("OS", System.getProperty("os.name"));
            extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));
        }

        return extentReports;
    }

    /**
     * Crée un nouveau test dans le rapport
     * 
     * @param testName Nom du test
     * @return Instance de ExtentTest
     */
    public static ExtentTest createTest(String testName) {
        ExtentTest test = extentReports.createTest(testName);
        extentTest.set(test);
        return test;
    }

    /**
     * Crée un nouveau test avec catégorie
     * 
     * @param testName Nom du test
     * @param category Catégorie du test
     * @return Instance de ExtentTest
     */
    public static ExtentTest createTest(String testName, String category) {
        ExtentTest test = extentReports.createTest(testName).assignCategory(category);
        extentTest.set(test);
        return test;
    }

    /**
     * Récupère le test actuel
     * 
     * @return Instance de ExtentTest
     */
    public static ExtentTest getTest() {
        return extentTest.get();
    }

    /**
     * Log une information dans le rapport
     * 
     * @param message Message à logger
     */
    public static void logInfo(String message) {
        getTest().log(Status.INFO, message);
    }

    /**
     * Log un succès dans le rapport
     * 
     * @param message Message à logger
     */
    public static void logPass(String message) {
        getTest().log(Status.PASS, message);
    }

    /**
     * Log un échec dans le rapport
     * 
     * @param message Message à logger
     */
    public static void logFail(String message) {
        getTest().log(Status.FAIL, message);
    }

    /**
     * Log un avertissement dans le rapport
     * 
     * @param message Message à logger
     */
    public static void logWarning(String message) {
        getTest().log(Status.WARNING, message);
    }

    /**
     * Attache un screenshot au rapport
     * 
     * @param screenshotPath Chemin du screenshot
     */
    public static void attachScreenshot(String screenshotPath) {
        try {
            getTest().addScreenCaptureFromPath(screenshotPath);
        } catch (Exception e) {
            logWarning("Impossible d'attacher le screenshot: " + e.getMessage());
        }
    }

    /**
     * Finalise et écrit le rapport
     */
    public static void flushReport() {
        if (extentReports != null) {
            extentReports.flush();
        }
    }
}
