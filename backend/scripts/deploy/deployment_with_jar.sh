#!/usr/bin/env bash
set -e

set -a
source .env
set +a

# =========================
# Configuration (modifiable)
# =========================
JAR_PATH="backend-0.0.1-SNAPSHOT.jar"
API_PORT="8080"

DB_HOST=$SPRING_DATASOURCE_HOST
DB_PORT=$SPRING_DATASOURCE_PORT
DB_NAME=$SPRING_DATASOURCE_NAME
DB_USER=$SPRING_DATASOURCE_USERNAME
DB_PASS=$SPRING_DATASOURCE_PASSWORD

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
    log "apt-get non disponible. Installe manuellement Java 17 et MariaDB."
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

start_api() {
  if [ ! -f "$JAR_PATH" ]; then
    log "JAR introuvable: $JAR_PATH"
    exit 1
  fi
  log "Lancement de l'API sur le port $API_PORT..."
  SERVER_PORT="$API_PORT" \
  SPRING_DATASOURCE_URL="jdbc:mariadb://${DB_HOST}:${DB_PORT}/${DB_NAME}" \
  SPRING_DATASOURCE_USERNAME="$DB_USER" \
  SPRING_DATASOURCE_PASSWORD="$DB_PASS" \
  SPRING_SQL_INIT_MODE="always" \
  java -jar "$JAR_PATH" > api.log 2>&1 &
  echo $! > api.pid
  log "API lancée (PID $(cat api.pid)). Logs: api.log"
}

main() {
  require_apt
  log "Mise à jour apt..."
  sudo apt-get update -y

  install_if_missing java openjdk-17-jre-headless
  install_if_missing mariadb mariadb-server
  install_if_missing mariadb-admin mariadb-client

  start_mariadb
  create_database
  start_api

  log "Déploiement terminé."
}

main "$@"
