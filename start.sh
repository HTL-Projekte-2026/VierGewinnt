#!/usr/bin/env bash
# APP_NAME: Vier Gewinnt
# APP_ICON: applications-games
set -euo pipefail
cd "$(dirname "$0")"
exec bash ./mvnw -q javafx:run "$@"
