# Mise en Ligne (Déploiement Local sur Serveur)

Ce document explique comment déployer l’API Spring Boot sur une **autre machine** (serveur local), avec une base MariaDB.  

---

## 1) Préparer le `.env` (en local)

Le script charge automatiquement `.env` (il lit `SPRING_DATASOURCE_HOST`, `PORT`, `NAME`, `USERNAME`, `PASSWORD`).
Modifiez donc le fichier `.env` **sur votre machine** avant de l’envoyer au serveur :

```bash
SPRING_DATASOURCE_HOST=localhost
SPRING_DATASOURCE_PORT=3306
SPRING_DATASOURCE_NAME=trimatch
SPRING_DATASOURCE_USERNAME=johann
SPRING_DATASOURCE_PASSWORD=trimatch123
```

Si nécessaire, ajustez aussi en local dans `backend/scripts/deploy/deployment_with_jar.sh` :
```bash
JAR_PATH="backend-0.0.1-SNAPSHOT.jar"
API_PORT="8080"
```

## 2) Prérequis côté serveur

- Accès SSH au serveur
- Un JAR de l’API déjà compilé
- MariaDB installé ou installable via `apt`
- Java 17 (minimum)

---

## 3) Construire le JAR

Depuis le dossier du projet (le wrapper Maven est dans `backend/`) :

```bash
cd backend
./mvnw -DskipTests package
```

Le JAR est généré dans :
```
backend/target/*.jar
```

---

## 4) Se connecter au serveur et créer le dossier

```bash
ssh user@IP
mkdir -p /home/user/Documents/johannvalle-trimatch
exit
```

## 5) Envoyer le JAR, le script et le fichier `.env` sur le serveur

Exemple de transfert (adaptez le nom du JAR si besoin) :

```bash
scp backend/target/*.jar user@IP:/home/user/Documents/johannvalle-trimatch/backend-0.0.1-SNAPSHOT.jar
scp backend/scripts/deploy/deployment_with_jar.sh user@IP:/home/user/Documents/johannvalle-trimatch/
scp .env user@IP:/home/user/Documents/johannvalle-trimatch/
```

---

## 6) Revenir en SSH et lancer le script

```bash
cd /home/user/Documents/johannvalle-trimatch
bash deployment_with_jar.sh
```

Le script :
- vérifie/installe Java + MariaDB
- démarre MariaDB
- crée la base si besoin
- lance le JAR en arrière‑plan

Les logs sont dans :
```
api.log
```

Le PID est dans :
```
api.pid
```

---

## 7) Modifier le port de l’API

Pour changer le port, modifiez la variable :
```
API_PORT="8081"
```

Le script relancera l’API sur ce port.

---

## 8) Vérifier que l’API tourne

Depuis le serveur :
```
curl http://localhost:8080/swagger-ui/index.html
```

Ou depuis une autre machine (remplace l’IP) :
```
curl http://IP_DU_SERVEUR:8080/swagger-ui/index.html
```

---

## 9) À savoir (important)

- Le projet utilise `spring.jpa.hibernate.ddl-auto=update`, ce qui **conserve les données**.

- `data.sql` est exécuté automatiquement au démarrage grâce à :
  `SPRING_SQL_INIT_MODE=always` (dans le script).

---

## 10) Arrêter l’API

```bash
kill $(cat api.pid)
```

---

## 11) Résumé rapide (commandes utiles)

```bash
cd backend
./mvnw -DskipTests package
ssh user@IP
mkdir -p /home/user/Documents/johannvalle-trimatch
exit
scp backend/target/*.jar user@IP:/home/user/Documents/johannvalle-trimatch/backend-0.0.1-SNAPSHOT.jar
scp backend/scripts/deploy/deployment_with_jar.sh user@IP:/home/user/Documents/johannvalle-trimatch/
scp .env user@IP:/home/user/Documents/johannvalle-trimatch/
ssh user@IP
cd /home/user/Documents/johannvalle-trimatch
bash deployment_with_jar.sh
```
