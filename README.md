# TriMatch — Match‑3

Jeu de match‑3 avec personnalisation des gemmes (formes, skins, sets) et API REST.

## Tech
- Java 17
- Spring Boot
- Hibernate / JPA
- MariaDB

## Docs
- Architecture : `documentation/ARCHITECTURE.md`
- Déploiement (JAR) : `documentation/DEPLOYMENT.md`

## Dépendances (Ubuntu)
```bash
sudo apt-get update -y
sudo apt-get install -y openjdk-17-jre-headless mariadb-server mariadb-client
```

## Configuration
Renommer le fichier `.env.example` en `.env` à la racine du projet, et mettez‑y ces valeurs :
```env
SPRING_DATASOURCE_URL=jdbc:mariadb://localhost:3306/trimatch
SPRING_DATASOURCE_HOST=localhost
SPRING_DATASOURCE_PORT=3306
SPRING_DATASOURCE_NAME=trimatch
SPRING_DATASOURCE_USERNAME=johann
SPRING_DATASOURCE_PASSWORD=trimatch123
```

## Charger le `.env`
Avant de lancer le projet, chargez le fichier `.env` dans le shell courant :

```bash
set -a
source .env
set +a
```

## Lancer en dev (script)
Ce script :
- vérifie/installe les dépendances
- démarre MariaDB
- crée la base si besoin
- charge le `.env`
- lance le backend
Il nécessite `sudo` si MariaDB/Java ne sont pas déjà installés.

```bash
bash backend/scripts/dev/run_dev.sh
```

## Lancer en dev
```bash
cd backend
./mvnw spring-boot:run
```
