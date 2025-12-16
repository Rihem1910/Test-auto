# 📚 PROJET D'AUTOMATISATION DE TESTS - AUTOMATIONPRACTICE

## 📋 Table des Matières
1. [Vue d'ensemble](#vue-densemble)
2. [Architecture du projet](#architecture-du-projet)
3. [Prérequis](#prérequis)
4. [Installation](#installation)
5. [Exécution des tests](#exécution-des-tests)
6. [Structure détaillée](#structure-détaillée)
7. [Bonnes pratiques](#bonnes-pratiques)
8. [Rapports](#rapports)
9. [Dépannage](#dépannage)

---

## 🎯 Vue d'ensemble

Ce projet est une suite complète de tests fonctionnels automatisés pour le site e-commerce de démonstration **AutomationPractice** (https://automationpractice.pl/index.php).

### Technologies utilisées:
- **Java 11** - Langage de programmation
- **Selenium WebDriver 4.16.1** - Framework d'automatisation
- **TestNG 7.8.0** - Framework de test
- **Maven** - Gestion des dépendances et build
- **WebDriverManager 5.6.3** - Gestion automatique des drivers
- **ExtentReports 5.1.1** - Génération de rapports HTML
- **Log4j 2.22.0** - Système de logging
- **Page Object Model (POM)** - Design pattern

### Fonctionnalités testées:
✅ Navigation entre les pages (Accueil → Catégories → Produit)  
✅ Utilisation du moteur de recherche  
✅ Sélection de produits  
✅ Ajout de produits au panier  
✅ Gestion du panier (modification quantités, suppression)  
✅ Processus de checkout  
✅ Validation et vérifications

---

## 🏗️ Architecture du projet

```
DS1QA/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── automationpractice/
│   │               ├── pages/              # Page Objects (POM)
│   │               │   ├── BasePage.java
│   │               │   ├── HomePage.java
│   │               │   ├── SearchResultsPage.java
│   │               │   ├── CategoryPage.java
│   │               │   ├── ProductPage.java
│   │               │   ├── CartPage.java
│   │               │   ├── LoginPage.java
│   │               │   └── CheckoutPage.java
│   │               │
│   │               └── utils/              # Classes utilitaires
│   │                   ├── DriverManager.java
│   │                   ├── ConfigReader.java
│   │                   ├── ScreenshotUtil.java
│   │                   └── ExtentReportManager.java
│   │
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── automationpractice/
│       │           └── tests/             # Classes de tests
│       │               ├── BaseTest.java
│       │               ├── E2ETests.java
│       │               └── SearchTests.java
│       │
│       └── resources/                     # Fichiers de configuration
│           ├── config.properties
│           ├── testng.xml
│           ├── testng-smoke.xml
│           ├── testng-regression.xml
│           └── log4j2.xml
│
├── pom.xml                                # Configuration Maven
├── README.md                              # Documentation
└── test-output/                           # Résultats des tests
    ├── screenshots/
    ├── logs/
    └── ExtentReport_*.html
```

---

## 🔧 Prérequis

Avant de commencer, assurez-vous d'avoir installé:

1. **Java JDK 11 ou supérieur**
   - Télécharger: https://adoptium.net/
   - Vérifier: `java -version`

2. **Maven 3.6+ ou supérieur**
   - Télécharger: https://maven.apache.org/download.cgi
   - Vérifier: `mvn -version`

3. **Un navigateur web**
   - Chrome (recommandé)
   - Firefox
   - Edge

4. **Un IDE (optionnel mais recommandé)**
   - IntelliJ IDEA
   - Eclipse
   - VS Code avec extensions Java

---

## 📥 Installation

### 1. Cloner ou télécharger le projet
```bash
cd C:\Users\rayen\Desktop\DS1QA
```

### 2. Installer les dépendances Maven
```bash
mvn clean install -DskipTests
```

Cette commande va:
- Télécharger toutes les dépendances
- Compiler le code source
- Préparer le projet pour l'exécution

---

## 🚀 Exécution des tests

### Option 1: Exécuter TOUS les tests via Maven
```bash
mvn clean test
```

### Option 2: Exécuter une suite spécifique

#### Suite complète (testng.xml)
```bash
mvn test -DsuiteXmlFile=src/test/resources/testng.xml
```

#### Suite Smoke (tests prioritaires)
```bash
mvn test -DsuiteXmlFile=src/test/resources/testng-smoke.xml
```

#### Suite de régression (tous les tests)
```bash
mvn test -DsuiteXmlFile=src/test/resources/testng-regression.xml
```

### Option 3: Choisir le navigateur
```bash
mvn test -Dbrowser=chrome
mvn test -Dbrowser=firefox
mvn test -Dbrowser=edge
```

### Option 4: Exécuter une classe de test spécifique
```bash
mvn test -Dtest=SearchTests
mvn test -Dtest=E2ETests
```

### Option 5: Exécuter un test spécifique
```bash
mvn test -Dtest=SearchTests#testSearchWithValidKeyword
mvn test -Dtest=E2ETests#testCompleteE2EPurchaseFlow
```

### Option 6: Via TestNG.xml directement (clic droit dans l'IDE)
- Ouvrir `src/test/resources/testng.xml`
- Clic droit → Run

---

## 📂 Structure détaillée

### 📄 Page Objects (src/main/java/.../pages)

#### **BasePage.java**
Classe de base contenant les méthodes communes:
- `waitForElementVisible()` - Attendre qu'un élément soit visible
- `clickElement()` - Cliquer sur un élément
- `typeText()` - Saisir du texte
- `getElementText()` - Récupérer le texte
- `scrollToElement()` - Faire défiler jusqu'à un élément

#### **HomePage.java**
Page d'accueil du site:
- `searchProduct(String productName)` - Rechercher un produit
- `clickWomenCategory()` - Cliquer sur catégorie Women
- `clickDressesCategory()` - Cliquer sur catégorie Dresses
- `clickCartLink()` - Accéder au panier

#### **SearchResultsPage.java**
Page des résultats de recherche:
- `clickFirstProduct()` - Cliquer sur le premier produit
- `getProductCount()` - Obtenir le nombre de résultats
- `isProductInResults(String name)` - Vérifier la présence d'un produit

#### **ProductPage.java**
Page de détail d'un produit:
- `selectSize(String size)` - Sélectionner la taille
- `setQuantity(int quantity)` - Définir la quantité
- `addProductToCart()` - Ajouter au panier
- `proceedToCheckout()` - Aller au panier

#### **CartPage.java**
Page du panier:
- `getCartItemsCount()` - Nombre d'articles
- `increaseQuantity(int index)` - Augmenter la quantité
- `deleteProduct(int index)` - Supprimer un produit
- `proceedToCheckout()` - Continuer vers le checkout

#### **CheckoutPage.java**
Page de commande:
- `proceedSummaryStep()` - Valider le résumé
- `acceptTermsOfService()` - Accepter les CGV
- `selectBankWirePayment()` - Paiement par virement
- `confirmOrder()` - Confirmer la commande

### 🛠️ Utilitaires (src/main/java/.../utils)

#### **DriverManager.java**
Gestion du WebDriver:
- Initialisation automatique du driver avec WebDriverManager
- Support multi-navigateurs (Chrome, Firefox, Edge)
- Configuration des options du navigateur
- Gestion ThreadLocal pour exécution parallèle

#### **ConfigReader.java**
Lecture de la configuration:
- Charge le fichier `config.properties`
- Fournit l'accès aux paramètres (URL, navigateur, timeouts)

#### **ScreenshotUtil.java**
Capture de screenshots:
- Capture automatique en cas d'échec
- Stockage dans `test-output/screenshots/`
- Nom avec timestamp

#### **ExtentReportManager.java**
Gestion des rapports:
- Création de rapports HTML détaillés
- Log des étapes de test
- Attachement de screenshots

### 🧪 Tests (src/test/java/.../tests)

#### **BaseTest.java**
Classe de base pour tous les tests:
- `@BeforeMethod` - Initialise le driver et ouvre l'application
- `@AfterMethod` - Ferme le driver et capture screenshot si échec
- `@BeforeSuite` - Initialise les rapports
- `@AfterSuite` - Finalise les rapports

#### **SearchTests.java**
Tests de la fonctionnalité de recherche:
- `testSearchWithValidKeyword()` - Recherche avec résultats
- `testSearchWithNoResults()` - Recherche sans résultats
- `testSearchDifferentProducts()` - Recherche de différents produits
- `testSearchResultRelevance()` - Pertinence des résultats

#### **E2ETests.java**
Tests end-to-end complets:
- `testCompleteE2EPurchaseFlow()` - Parcours complet d'achat
- `testCategoryNavigationAndAddToCart()` - Navigation par catégorie
- `testMultipleProductsAddToCart()` - Ajout multiple au panier
- `testCartModifications()` - Modification du panier

---

## ✅ Bonnes pratiques implémentées

### 1. **Design Pattern: Page Object Model (POM)**
- Séparation entre logique de test et structure des pages
- Réutilisabilité du code
- Maintenance facilitée

### 2. **Waits explicites**
- Utilisation de `WebDriverWait`
- Pas de `Thread.sleep()` sauf nécessaire
- Attente intelligente des éléments

### 3. **Gestion automatique des drivers**
- WebDriverManager élimine la configuration manuelle
- Téléchargement automatique des drivers

### 4. **Rapports détaillés**
- ExtentReports avec screenshots
- Logs détaillés avec Log4j
- Rapports HTML lisibles

### 5. **Configuration externalisée**
- Fichier `config.properties`
- Paramètres modifiables sans recompilation
- Différents environnements possibles

### 6. **Assertions robustes**
- Utilisation de TestNG assertions
- Messages d'erreur explicites
- Validation à chaque étape

### 7. **Gestion des erreurs**
- Try-catch quand nécessaire
- Screenshots en cas d'échec
- Logs détaillés

### 8. **Organisation des tests**
- Tests indépendants
- Priorités définies
- Suites modulaires (smoke, regression)

---

## 📊 Rapports

### Rapports ExtentReports
Après l'exécution, un rapport HTML est généré dans:
```
test-output/ExtentReport_[timestamp].html
```

Le rapport contient:
- ✅ Résultats détaillés de chaque test
- 📸 Screenshots des échecs
- ⏱️ Durée d'exécution
- 📈 Statistiques globales
- 🔍 Logs détaillés

### Ouvrir le rapport:
1. Naviguer vers `test-output/`
2. Double-cliquer sur le fichier `ExtentReport_*.html`
3. Le rapport s'ouvre dans le navigateur

### Rapports TestNG
TestNG génère aussi des rapports dans:
```
test-output/index.html
test-output/emailable-report.html
```

### Logs
Les logs sont disponibles dans:
```
test-output/logs/automation.log
```

---

## 🐛 Dépannage

### Problème 1: Driver non trouvé
**Solution**: WebDriverManager gère automatiquement les drivers. Vérifiez votre connexion internet.

### Problème 2: Éléments non trouvés (NoSuchElementException)
**Solution**: 
- Vérifiez que le site est accessible
- Augmentez les timeouts dans `config.properties`
- Le site peut avoir changé de structure

### Problème 3: Tests échouent de manière aléatoire
**Solution**:
- Augmentez les `sleep()` entre les actions
- Vérifiez la stabilité du réseau
- Désactivez l'exécution parallèle

### Problème 4: Maven ne trouve pas les dépendances
**Solution**:
```bash
mvn clean install -U
```

### Problème 5: Java/Maven non reconnu
**Solution**: 
- Vérifiez les variables d'environnement PATH
- Redémarrez l'IDE/terminal

### Problème 6: Site AutomationPractice indisponible
**Solution**:
- Le site est parfois lent ou indisponible
- Vérifiez l'URL: https://automationpractice.pl/index.php
- Augmentez le `page.load.timeout` dans config.properties

---

## 🔄 Personnalisation

### Changer l'URL de test
Modifier dans `src/test/resources/config.properties`:
```properties
base.url=https://votre-site.com
```

### Ajouter un nouveau test
1. Créer une nouvelle classe dans `src/test/java/.../tests/`
2. Étendre `BaseTest`
3. Ajouter les méthodes avec `@Test`
4. Ajouter dans `testng.xml`

### Ajouter une nouvelle page
1. Créer une classe dans `src/main/java/.../pages/`
2. Étendre `BasePage`
3. Définir les localisateurs avec `@FindBy`
4. Implémenter les actions

---

## 📞 Support

Pour toute question ou problème:
1. Vérifier la documentation ci-dessus
2. Consulter les logs dans `test-output/logs/`
3. Vérifier les screenshots en cas d'échec

---

## 📝 Notes importantes

⚠️ **Authentification**: Certains tests nécessitent une connexion. Pour les tests complets de checkout, il faudrait ajouter:
- Une classe `LoginPage` complète (déjà créée)
- Des comptes de test valides
- Des méthodes de login dans `BaseTest`

⚠️ **Site de démonstration**: AutomationPractice est un site de démonstration qui peut être instable ou lent.

⚠️ **Exécution parallèle**: Pour activer l'exécution parallèle, modifier dans `testng.xml`:
```xml
<suite parallel="tests" thread-count="2">
```

---

## 🎓 Commandes Maven essentielles

```bash
# Compiler le projet
mvn compile

# Compiler les tests
mvn test-compile

# Exécuter les tests
mvn test

# Nettoyer et compiler
mvn clean compile

# Nettoyer, compiler et tester
mvn clean test

# Voir les dépendances
mvn dependency:tree

# Mettre à jour les dépendances
mvn clean install -U

# Ignorer les tests
mvn clean install -DskipTests
```

---

## 📚 Ressources

- **Selenium Documentation**: https://www.selenium.dev/documentation/
- **TestNG Documentation**: https://testng.org/doc/documentation-main.html
- **Maven Documentation**: https://maven.apache.org/guides/
- **ExtentReports**: https://www.extentreports.com/
- **Page Object Model**: https://www.selenium.dev/documentation/test_practices/encouraged/page_object_models/

---

**Projet créé avec ❤️ pour l'automatisation de tests**
