#!/usr/bin/env sh
# Minimal gradlew wrapper script
DIRNAME=$(dirname "$0")
java -version >/dev/null 2>&1 || echo "Ensure Java is installed and available in PATH."
"$DIRNAME/gradle/gradlew" "$@"
