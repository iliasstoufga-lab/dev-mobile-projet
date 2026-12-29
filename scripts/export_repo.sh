#!/usr/bin/env bash
set -euo pipefail

# Exporte le dépôt sans historique Git ni secrets locaux.
ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
REPO_NAME="$(basename "$ROOT_DIR")"
OUTPUT="${1:-$ROOT_DIR/${REPO_NAME}-source.zip}"

if ! command -v zip >/dev/null 2>&1; then
  echo "Erreur : la commande 'zip' est requise." >&2
  exit 1
fi

mkdir -p "$(dirname "$OUTPUT")"
(
  cd "$ROOT_DIR"
  zip -r "$OUTPUT" . \
    -x ".git/*" "*/build/*" "*/.gradle/*" \
       ".env" "*/.env" "local.properties" \
       "*.jks" "*.keystore" "*.p12" "*.pem" "*.key"
)
echo "Archive créée : $OUTPUT"
