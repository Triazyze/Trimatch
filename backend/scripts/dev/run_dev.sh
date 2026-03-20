#!/usr/bin/env bash
set -e

SCRIPT_DIR="$(cd -- "$(dirname "$0")" >/dev/null 2>&1 && pwd)"
ROOT_DIR="$(cd "$SCRIPT_DIR/../.." && pwd)"
BACKEND_DIR="$ROOT_DIR/backend"
ENV_FILE="$ROOT_DIR/.env"

log() {
  echo "[dev] $*"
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

load_env() {
  if [ ! -f "$ENV_FILE" ]; then
    log "Fichier .env introuvable à la racine du projet: $ENV_FILE"
    exit 1
  fi
  set -a
  # shellcheck disable=SC1090
  source "$ENV_FILE"
  set +a
}

validate_env() {
  if [ -z "${SPRING_DATASOURCE_HOST:-}" ] || [ -z "${SPRING_DATASOURCE_PORT:-}" ] || \
     [ -z "${SPRING_DATASOURCE_NAME:-}" ] || [ -z "${SPRING_DATASOURCE_USERNAME:-}" ] || \
     [ -z "${SPRING_DATASOURCE_PASSWORD:-}" ]; then
    log "Variables .env manquantes. Vérifie les clés SPRING_DATASOURCE_*."
    exit 1
  fi
}

create_database() {
  log "Création de la base et de l'utilisateur si besoin..."
  local db_name="$SPRING_DATASOURCE_NAME"
  local db_user="$SPRING_DATASOURCE_USERNAME"
  local db_pass="$SPRING_DATASOURCE_PASSWORD"
  sudo mariadb -e "CREATE DATABASE IF NOT EXISTS ${db_name};"
  sudo mariadb -e "CREATE USER IF NOT EXISTS '${db_user}'@'%' IDENTIFIED BY '${db_pass}';"
  sudo mariadb -e "GRANT ALL PRIVILEGES ON ${db_name}.* TO '${db_user}'@'%';"
  sudo mariadb -e "FLUSH PRIVILEGES;"
}

run_backend() {
  log "Lancement du backend (Spring Boot)..."
  cd "$BACKEND_DIR"
  ./mvnw spring-boot:run
}

main() {
  require_apt
  log "Mise à jour apt..."
  sudo apt-get update -y

  install_if_missing java openjdk-17-jre-headless
  install_if_missing mariadb mariadb-server
  install_if_missing mariadb-admin mariadb-client

  start_mariadb
  load_env
  validate_env
  create_database
  run_backend
}

main "$@"
