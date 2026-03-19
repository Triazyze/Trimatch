#!/usr/bin/env bash
set -e

# =========================
# Configuration (modifiable)
# =========================
REPO_GIT="ssh://git@git.uha4point0.fr:22222/UHA40/fil-rouge-2024/4.0.2-de/johannvalle-trimatch.git"
BRANCH="PRO402-9"
INSTALL_DIR="$HOME/Documents"
PROJECT_NAME="johannvalle-trimatch"
API_PORT="8080"

DB_HOST="localhost"
DB_PORT="3306"
DB_NAME="trimatch"
DB_USER="johann"
DB_PASS="trimatch123"

# =========================
# Helpers
# =========================
log() {
  echo "[deploy] $*"
}

have_cmd() {
  command -v "$1" >/dev/null 2>&1
}

require_apt() {
  if ! have_cmd apt-get; then
    log "apt-get non disponible. Installe manuellement Java 17, Maven, Git, MariaDB."
    exit 1
  fi
}

install_if_missing() {
  local cmd="$1"
  local pkg="$2"
  if ! have_cmd "$cmd"; then
    log "Installation de $pkg..."
    sudo apt-get install -y "$pkg"
  else
    log "$cmd déjà présent."
  fi
}

start_mariadb() {
  if have_cmd systemctl; then
    if systemctl list-units --type=service --all | grep -q "mariadb\\.service"; then
      sudo systemctl enable --now mariadb
      log "Service MariaDB démarré."
    elif systemctl list-units --type=service --all | grep -q "mysql\\.service"; then
      sudo systemctl enable --now mysql
      log "Service MySQL démarré."
    else
      log "Service MariaDB/MySQL introuvable via systemctl."
    fi
  else
    log "systemctl non disponible; démarre MariaDB manuellement si nécessaire."
  fi
}

create_database() {
  log "Création de la base et de l'utilisateur si besoin..."
  sudo mariadb -e "CREATE DATABASE IF NOT EXISTS ${DB_NAME};"
  sudo mariadb -e "CREATE USER IF NOT EXISTS '${DB_USER}'@'%' IDENTIFIED BY '${DB_PASS}';"
  sudo mariadb -e "GRANT ALL PRIVILEGES ON ${DB_NAME}.* TO '${DB_USER}'@'%';"
  sudo mariadb -e "FLUSH PRIVILEGES;"
}

clone_or_update_repo() {
  mkdir -p "$INSTALL_DIR"
  if [ -d "$INSTALL_DIR/$PROJECT_NAME/.git" ]; then
    log "Projet déjà présent: $INSTALL_DIR/$PROJECT_NAME"
    read -p "Mettre à jour le projet ? (o/n) " reply
    if [ "$reply" = "o" ]; then
      cd "$INSTALL_DIR/$PROJECT_NAME"
      git fetch
      git checkout "$BRANCH"
      git pull
    fi
  else
    log "Clonage du projet..."
    git clone "$REPO_GIT" "$INSTALL_DIR/$PROJECT_NAME"
    cd "$INSTALL_DIR/$PROJECT_NAME"
    git checkout "$BRANCH"
  fi
}

build_jar() {
  log "Build du projet..."
  cd "$INSTALL_DIR/$PROJECT_NAME"
  ./mvnw -DskipTests package
}

start_api() {
  cd "$INSTALL_DIR/$PROJECT_NAME"
  JAR_FILE=$(ls target/*.jar | head -n 1)
  if [ -z "$JAR_FILE" ]; then
    log "JAR introuvable dans target/."
    exit 1
  fi
  log "Lancement de l'API sur le port $API_PORT..."
  SERVER_PORT="$API_PORT" \
  SPRING_DATASOURCE_URL="jdbc:mariadb://${DB_HOST}:${DB_PORT}/${DB_NAME}" \
  SPRING_DATASOURCE_USERNAME="$DB_USER" \
  SPRING_DATASOURCE_PASSWORD="$DB_PASS" \
  SPRING_SQL_INIT_MODE="always" \
  java -jar "$JAR_FILE" > api.log 2>&1 &
  echo $! > api.pid
  log "API lancée (PID $(cat api.pid)). Logs: $INSTALL_DIR/$PROJECT_NAME/api.log"
}

main() {
  require_apt
  log "Mise à jour apt..."
  sudo apt-get update -y

  install_if_missing java openjdk-17-jdk
  install_if_missing mvn maven
  install_if_missing git git
  install_if_missing mariadb mariadb-server
  install_if_missing mariadb-admin mariadb-client

  start_mariadb
  create_database
  clone_or_update_repo
  build_jar
  start_api

  log "Déploiement terminé."
}

main "$@"
