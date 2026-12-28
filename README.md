# Suivi des dépenses (Java Swing + MySQL)

Application de bureau pour ajouter, modifier, supprimer des dépenses et voir les totaux par catégorie.

## Prérequis
- JDK 17 ou plus
- MySQL 8
- MySQL Connector/J : à télécharger et placer dans `lib/mysql-connector-j.jar`

## Base de données
    mysql -u root -p < db/schema.sql
    mysql -u root -p < db/seed.sql     # optionnel

## Configuration
Adapter `src/com/groupe14/depenses/util/config.properties`.
Le mot de passe se définit par la variable d'environnement `DB_PASSWORD` (ne jamais le commiter).

## Lancement (depuis la racine)
Linux / macOS :

    javac -encoding UTF-8 -d out $(find src -name "*.java")
    cp src/com/groupe14/depenses/util/config.properties out/com/groupe14/depenses/util/
    java -cp "out:lib/mysql-connector-j.jar" com.groupe14.depenses.Main

Windows (PowerShell) :

    javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
    copy src\com\groupe14\depenses\util\config.properties out\com\groupe14\depenses\util\
    java -cp "out;lib/mysql-connector-j.jar" com.groupe14.depenses.Main

## Équipe
Groupe 14 : à compléter.
