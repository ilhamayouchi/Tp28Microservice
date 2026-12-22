# TP 28 : SonarQube (local) — Analyse d’un projet Java Maven, lecture Quality Gate et issues

## Architecture du projet : 
<img width="305" height="421" alt="image" src="https://github.com/user-attachments/assets/b16ba219-c48c-40e6-af2e-4c30b026bef8" />

## 1. Démarrage de SonarQube

```bash
docker volume create sonarqube_data
docker volume create sonarqube_logs
docker volume create sonarqube_extensions
```

```bash
docker run -d --name sonarqube -p 9000:9000 -v sonarqube_data:/opt/sonarqube/data -v sonarqube_logs:/opt/sonarqube/logs -v sonarqube_extensions:/opt/sonarqube/extensions sonarqube:lts-community
```

Accéder à : http://localhost:9000

## 2. Configuration du projet

- Créer le projet `Student_class`.
- Choisir l'analyse locale (Locally).
- Générer un token.
- Sélectionner Maven.

## 3. Analyse du projet

Exécuter les commandes suivantes dans CMD :

```cmd
set SONAR_TOKEN=VOTRE_TOKEN
mvn clean verify sonar:sonar -Dsonar.projectKey=Student_class -Dsonar.host.url=http://localhost:9000
```

## 4. Résultats de l'analyse

SonarQube permet de consulter les indicateurs suivants :

- Quality Gate
- Bugs
- Vulnérabilités
- Code Smells
- Security Hotspots
- Couverture des tests
- Duplication du code
- 
### Création du projet SonarQube

<img width="1139" height="913" alt="Gn0EXDyA4gnjVdJbrWEBYW88QICieIJy-npmPE0Oh6byC04Y8mS2Gh0c4iEosZedihEsK9t-2CPONTuGJ6P38rVExVqgwCmwpbp6Z67MbcNK6eEB2RohAKXmw8waWs95-Ux6vGKaVJ-Nzl0k2tPL85AasqtPfVIl-k0vRZd5usB0n-AOqIiWzHvfu_NdffpN" src="https://github.com/user-attachments/assets/f5d1feae-8af9-4fc2-8186-a992a1323934" />

### Tableau de bord SonarQube

<img width="2494" height="1378" alt="wxeFJantV8s-Mw2TSafHR055DBRvw-KYuxuSOekEy2tledLLsqOUmPfD970ns6kJEXn_iYXO_AYtUZCj9Vc9hFTYf3t22pHuw747crOSaUkrwA5Qx9YBW72EK9Xcv549UW384JVwSXK5VJNfR26SOGx2uCPC-7T6EMSqDyyCpimwoSKU9NAExElUpCi4bUaM" src="https://github.com/user-attachments/assets/0284f651-803f-484d-9d3f-5e6ffcb734d2" />
