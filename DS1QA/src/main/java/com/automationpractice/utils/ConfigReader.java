package com.automationpractice.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Classe utilitaire pour lire les propriétés de configuration
 * Lit le fichier config.properties pour les paramètres de test
 * 
 * @author Automation Practice Team
 * @version 1.0
 */
public class ConfigReader {

    private static Properties properties;
    private static final String CONFIG_FILE_PATH = "src/test/resources/config.properties";

    /**
     * Charge le fichier de configuration
     */
    static {
        try {
            FileInputStream fileInputStream = new FileInputStream(CONFIG_FILE_PATH);
            properties = new Properties();
            properties.load(fileInputStream);
            fileInputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Erreur lors du chargement du fichier config.properties");
        }
    }

    /**
     * Récupère une propriété par sa clé
     * 
     * @param key Clé de la propriété
     * @return Valeur de la propriété
     */
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    /**
     * Récupère l'URL de base de l'application
     * 
     * @return URL de base
     */
    public static String getBaseUrl() {
        return properties.getProperty("base.url");
    }

    /**
     * Récupère le navigateur par défaut
     * 
     * @return Nom du navigateur
     */
    public static String getBrowser() {
        return properties.getProperty("browser");
    }

    /**
     * Récupère le timeout implicite
     * 
     * @return Timeout en secondes
     */
    public static int getImplicitWait() {
        return Integer.parseInt(properties.getProperty("implicit.wait", "10"));
    }

    /**
     * Récupère le timeout explicite
     * 
     * @return Timeout en secondes
     */
    public static int getExplicitWait() {
        return Integer.parseInt(properties.getProperty("explicit.wait", "20"));
    }

    /**
     * Vérifie si le mode headless est activé
     * 
     * @return true si headless, false sinon
     */
    public static boolean isHeadless() {
        return Boolean.parseBoolean(properties.getProperty("headless", "false"));
    }
}
