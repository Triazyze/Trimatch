# Mise en Ligne (Déploiement Local sur Serveur)

Ce document explique comment déployer l’API Spring Boot sur une **autre machine** (serveur local), avec une base MariaDB.  

---

## 1) Prérequis côté serveur

- Accès SSH au serveur
- Un JAR de l’API déjà compilé
- MariaDB installé ou installable via `apt`
- Java 17 (minimum)

---

## 2) Construire le JAR

Depuis le dossier du projet :

```bash
./mvnw -DskipTests package
```

Le JAR est généré dans :
```
target/*.jar
```

---

## 3) Envoyer le JAR sur le serveur

Exemple de transfert:

```bash
scp target/*.jar user@IP:/home/user/Documents/trimatch/backend.jar
```

---

## 4) Copier le script de déploiement

Le script créé est :
```
scripts/deploy/deployment_with_jar.sh
```

Copiez-le aussi sur le serveur, par exemple :

```bash
scp scripts/deploy/deployment_with_jar.sh user@IP:/home/user/Documents/trimatch/
```

---

## 5) Modifier les variables du script

Sur le serveur, ouvre le script et adapte ces variables :

```bash
JAR_PATH="/home/user/Documents/trimatch/backend.jar"
API_PORT="8080"

DB_HOST="localhost"
DB_PORT="3306"
DB_NAME="trimatch"
DB_USER="johann"
DB_PASS="trimatch123"
```

---

## 6) Lancer le script

```bash
cd /home/user/Documents/trimatch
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

Pour changer le port, modifie la variable :
```
API_PORT="8081"
```

Le script relancera l’API sur ce port.

---

## 8) Vérifier que l’API tourne

Depuis le serveur :
```
curl http://localhost:8080/health
```

Ou depuis une autre machine (remplace l’IP) :
```
curl http://IP_DU_SERVEUR:8080
```

---

## 9) À savoir (important)

- Le projet utilise `spring.jpa.hibernate.ddl-auto=create`.  
  Cela **recrée les tables à chaque démarrage**.
  Si l'on souhaite **conserver les données**, remplace par `update`.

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
./mvnw -DskipTests package
scp target/*.jar user@IP:/home/user/Documents/trimatch/backend.jar
scp scripts/deploy/deployment_with_jar.sh user@IP:/home/user/Documents/trimatch/
ssh user@IP
cd /home/user/Documents/trimatch
bash deployment_with_jar.sh
```

