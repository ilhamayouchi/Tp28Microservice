# TP SonarQube - Student_class

Prerequis : Docker Desktop demarre, JDK 17+, Maven installe.

1. Dans CMD, executer `start-sonarqube.cmd`. Si le conteneur existe deja, utiliser `docker start sonarqube`.
2. Verifier `docker ps` et `docker logs -f sonarqube`. Attendre que le serveur soit pret.
3. Ouvrir http://localhost:9000 (admin/admin initialement), changer le mot de passe.
4. Projects > Create project > Local project / Manually. Nom et cle : Student_class. Branche main si demandee.
5. Choisir Locally, generer un token de projet (30 jours), puis choisir Maven.
6. Dans CMD, dans ce dossier (pom.xml present), executer :

```cmd
set SONAR_TOKEN=VOTRE_TOKEN
mvn clean verify sonar:sonar -Dsonar.projectKey=Student_class -Dsonar.host.url=http://localhost:9000
set SONAR_TOKEN=
```

Ne jamais publier le token. Le rapport JaCoCo est genere dans target/site/jacoco/jacoco.xml.
7. Ouvrir Projects > Student_class. Examiner Overview, Issues, Security Hotspots, Measures, Code et Activity. Noter les valeurs reelles et expliquer le Quality Gate. Un BUILD SUCCESS ne garantit pas un Quality Gate Passed.
8. Ajouter des tests pour result(), les noms invalides et les notes limites, puis relancer l'analyse et comparer.

Captures : Docker, creation du projet, terminal apres analyse, Overview, Issues, Measures. Ne pas afficher le token.

Depannage : 401 = verifier token ; connection refused = verifier conteneur et port ; Maven introuvable = installer Maven et configurer PATH. Si port 9000 occupe, modifier le mapping Docker en 9001:9000 et l'URL en localhost:9001. Si le tag Docker du TP est indisponible, choisir un tag Community compatible et documenter ce changement.

Les resultats et la detection des code smells dependent de la version et du profil SonarQube. Aucun resultat reel n'est fourni.
