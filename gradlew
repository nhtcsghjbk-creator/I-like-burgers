#!/bin/sh
# Lightweight Gradle bootstrap for GitHub Actions and local builds.
set -eu
GRADLE_VERSION="8.14.3"
GRADLE_HOME_DIR="${GRADLE_USER_HOME:-$HOME/.gradle}/wrapper/dists/gradle-${GRADLE_VERSION}-bin/more-motion"
GRADLE_BIN="$GRADLE_HOME_DIR/gradle-${GRADLE_VERSION}/bin/gradle"
if [ ! -x "$GRADLE_BIN" ]; then
  mkdir -p "$GRADLE_HOME_DIR"
  ARCHIVE="$GRADLE_HOME_DIR/gradle-${GRADLE_VERSION}-bin.zip"
  if command -v curl >/dev/null 2>&1; then
    curl -fsSL "https://services.gradle.org/distributions/gradle-${GRADLE_VERSION}-bin.zip" -o "$ARCHIVE"
  elif command -v wget >/dev/null 2>&1; then
    wget -q "https://services.gradle.org/distributions/gradle-${GRADLE_VERSION}-bin.zip" -O "$ARCHIVE"
  else
    echo "Please install curl or wget to download Gradle." >&2; exit 1
  fi
  if command -v unzip >/dev/null 2>&1; then
    unzip -q -o "$ARCHIVE" -d "$GRADLE_HOME_DIR"
  else
    echo "Please install unzip to extract Gradle." >&2; exit 1
  fi
fi
exec "$GRADLE_BIN" "$@"
