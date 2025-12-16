# ⚡ GUIDE D'EXÉCUTION RAPIDE

## 🚀 Démarrage rapide (Quick Start)

### 1️⃣ Vérifier les prérequis
```bash
# Vérifier Java
java -version
# Résultat attendu: Java 11 ou supérieur

# Vérifier Maven
mvn -version
# Résultat attendu: Maven 3.6 ou supérieur
```

### 2️⃣ Installer les dépendances
```bash
cd C:\Users\rayen\Desktop\DS1QA
mvn clean install -DskipTests
```

### 3️⃣ Exécuter les tests

#### ✅ Exécution complète (recommandé pour la première fois)
```bash
mvn clean test
```

#### 🔥 Smoke Tests (tests rapides - 2 tests)
```bash
mvn test -DsuiteXmlFile=src/test/resources/testng-smoke.xml
```

#### 📊 Suite complète organisée
```bash
mvn test -DsuiteXmlFile=src/test/resources/testng.xml
```

#### 🔄 Régression complète (tous les tests)
```bash
mvn test -DsuiteXmlFile=src/test/resources/testng-regression.xml
```

### 4️⃣ Consulter les résultats

#### Rapport ExtentReports (recommandé)
```bash
# Le rapport est généré automatiquement dans:
test-output/ExtentReport_[timestamp].html

# Ouvrir avec:
start test-output/ExtentReport_*.html
```

#### Rapport TestNG
```bash
start test-output/index.html
```

---

## 🎯 Exécutions spécifiques

### Par classe de test
```bash
# Tests de recherche uniquement
mvn test -Dtest=SearchTests

# Tests E2E uniquement
mvn test -Dtest=E2ETests
```

### Par méthode de test
```bash
# Un seul test spécifique
mvn test -Dtest=SearchTests#testSearchWithValidKeyword
mvn test -Dtest=E2ETests#testCompleteE2EPurchaseFlow
```

### Avec navigateur spécifique
```bash
# Chrome (par défaut)
mvn test -Dbrowser=chrome

# Firefox
mvn test -Dbrowser=firefox

# Edge
mvn test -Dbrowser=edge
```

### Combinaisons
```bash
# Smoke tests avec Firefox
mvn test -DsuiteXmlFile=src/test/resources/testng-smoke.xml -Dbrowser=firefox

# Classe spécifique avec Chrome
mvn test -Dtest=SearchTests -Dbrowser=chrome
```

---

## 📋 Liste des tests disponibles

### SearchTests (5 tests)
1. `testSearchWithValidKeyword` - Recherche avec mot-clé valide
2. `testSearchWithNoResults` - Recherche sans résultats
3. `testSearchDifferentProducts` - Différents types de produits
4. `testSearchResultRelevance` - Pertinence des résultats
5. `testSearchWithSpecialCharacters` - Caractères spéciaux

### E2ETests (4 tests)
1. `testCompleteE2EPurchaseFlow` - Parcours complet d'achat
2. `testCategoryNavigationAndAddToCart` - Navigation par catégorie
3. `testMultipleProductsAddToCart` - Ajout multiple au panier
4. `testCartModifications` - Modifications du panier

**Total: 9 tests automatisés**

---

## 🔍 Vérification des résultats

### ✅ Succès
```
[INFO] Tests run: 9, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

### ❌ Échec
```
[INFO] Tests run: 9, Failures: 1, Errors: 0, Skipped: 0
[INFO] BUILD FAILURE
```

En cas d'échec:
1. Consulter le rapport ExtentReports
2. Vérifier les screenshots dans `test-output/screenshots/`
3. Consulter les logs dans `test-output/logs/automation.log`

---

## 🛠️ Résolution de problèmes courants

### Problème: "Cannot find Chrome driver"
**Solution**: WebDriverManager télécharge automatiquement. Vérifiez votre connexion internet.

### Problème: Tests très lents
**Solution**: 
```bash
# Réduire les timeouts dans config.properties
implicit.wait=5
explicit.wait=10
```

### Problème: "NoSuchElementException"
**Solution**: Le site peut être lent ou avoir changé. Augmentez les timeouts.

### Problème: Site indisponible
**Solution**: Vérifiez https://automationpractice.pl/index.php dans votre navigateur.

---

## 📊 Structure des rapports

### ExtentReport (recommandé)
```
test-output/
  └── ExtentReport_20231207_143052.html  ← Rapport principal
      ├── Vue Dashboard
      ├── Tests détaillés
      ├── Screenshots des échecs
      └── Statistiques
```

### TestNG Reports
```
test-output/
  ├── index.html              ← Rapport HTML complet
  ├── emailable-report.html   ← Rapport email
  └── testng-results.xml      ← Résultats XML
```

### Screenshots
```
test-output/screenshots/
  └── FAILED_testName_20231207_143052.png
```

### Logs
```
test-output/logs/
  └── automation.log
```

---

## 🎓 Commandes essentielles

```bash
# Installation complète
mvn clean install -DskipTests

# Exécution simple
mvn test

# Nettoyage
mvn clean

# Mise à jour des dépendances
mvn clean install -U

# Voir la structure du projet
tree /F

# Voir les tests disponibles
mvn test -Dtest=SearchTests -DfailIfNoTests=false
```

---

## ⏱️ Temps d'exécution estimés

| Suite | Nombre de tests | Durée estimée |
|-------|-----------------|---------------|
| Smoke | 2 tests | ~1-2 minutes |
| SearchTests | 5 tests | ~3-5 minutes |
| E2ETests | 4 tests | ~5-8 minutes |
| Complet | 9 tests | ~8-13 minutes |

*Les durées peuvent varier selon la vitesse du réseau et du site.*

---

## 🎯 Scénarios d'utilisation

### Développeur qui commit du code
```bash
# Exécuter les smoke tests rapidement
mvn test -DsuiteXmlFile=src/test/resources/testng-smoke.xml
```

### Avant une release
```bash
# Exécuter la suite de régression complète
mvn clean test -DsuiteXmlFile=src/test/resources/testng-regression.xml
```

### Debugging d'un test spécifique
```bash
# Exécuter un seul test
mvn test -Dtest=SearchTests#testSearchWithValidKeyword
```

### Test sur différents navigateurs
```bash
# Chrome
mvn test -Dbrowser=chrome

# Firefox
mvn test -Dbrowser=firefox

# Edge
mvn test -Dbrowser=edge
```

---

## 📞 Aide

Si vous rencontrez des problèmes:

1. **Vérifier les prérequis**: Java 11+, Maven 3.6+
2. **Réinstaller les dépendances**: `mvn clean install -U`
3. **Consulter les logs**: `test-output/logs/automation.log`
4. **Vérifier le site**: https://automationpractice.pl/index.php

---

**Projet prêt à l'emploi! 🚀**
