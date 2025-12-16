package com.automationpractice.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Classe utilitaire pour capturer des screenshots
 * Utilisée pour documenter les erreurs et les résultats de tests
 * 
 * @author Automation Practice Team
 * @version 1.0
 */
public class ScreenshotUtil {

    /**
     * Capture un screenshot et le sauvegarde
     * 
     * @param driver         Instance du WebDriver
     * @param screenshotName Nom du screenshot
     * @return Chemin du screenshot sauvegardé
     */
    public static String captureScreenshot(WebDriver driver, String screenshotName) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String fileName = screenshotName + "_" + timestamp + ".png";
        String filePath = System.getProperty("user.dir") + "/test-output/screenshots/" + fileName;

        try {
            // Créer le répertoire si nécessaire
            File directory = new File(System.getProperty("user.dir") + "/test-output/screenshots/");
            if (!directory.exists()) {
                directory.mkdirs();
            }

            // Capturer le screenshot
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            File srcFile = screenshot.getScreenshotAs(OutputType.FILE);
            File destFile = new File(filePath);

            // Copier le fichier
            FileUtils.copyFile(srcFile, destFile);

            System.out.println("Screenshot capturé: " + filePath);
            return filePath;

        } catch (IOException e) {
            System.err.println("Erreur lors de la capture du screenshot: " + e.getMessage());
            return null;
        }
    }

    /**
     * Capture un screenshot pour un test échoué
     * 
     * @param driver   Instance du WebDriver
     * @param testName Nom du test
     * @return Chemin du screenshot
     */
    public static String captureFailedTestScreenshot(WebDriver driver, String testName) {
        return captureScreenshot(driver, "FAILED_" + testName);
    }
}
