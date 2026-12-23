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
