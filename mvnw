#!/bin/sh
# Maven Wrapper script
# Adapted from https://github.com/apache/maven-wrapper

set -euf

if [ -z "${JAVA_HOME-}" ]; then
  JAVACMD="java"
else
  JAVACMD="$JAVA_HOME/bin/java"
fi

MAVEN_PROJECTBASEDIR="${MAVEN_BASEDIR:-$(cd "$(dirname "$0")" && pwd)}"
MAVEN_WRAPPER_JAR="$MAVEN_PROJECTBASEDIR/.mvn/wrapper/maven-wrapper.jar"
MAVEN_WRAPPER_PROPERTIES="$MAVEN_PROJECTBASEDIR/.mvn/wrapper/maven-wrapper.properties"

if [ -r "$MAVEN_WRAPPER_PROPERTIES" ]; then
  MAVEN_URL=$(grep -E '^distributionUrl=' "$MAVEN_WRAPPER_PROPERTIES" | cut -d'=' -f2-)
fi

MAVEN_HOME="$HOME/.m2/wrapper/dists/$(basename "$MAVEN_URL" .zip)"
MAVEN_CMD="$MAVEN_HOME/bin/mvn"

if [ ! -f "$MAVEN_CMD" ]; then
  echo "Downloading Maven from $MAVEN_URL..."
  mkdir -p "$MAVEN_HOME"
  TMPFILE=$(mktemp)
  curl -fsSL "$MAVEN_URL" -o "$TMPFILE"
  unzip -qo "$TMPFILE" -d "$HOME/.m2/wrapper/dists/"
  rm -f "$TMPFILE"
  # Handle nested directory from zip
  if [ ! -f "$MAVEN_CMD" ]; then
    EXTRACTED=$(ls -d "$HOME/.m2/wrapper/dists/apache-maven"*/ 2>/dev/null | head -1)
    if [ -n "$EXTRACTED" ] && [ -f "$EXTRACTED/bin/mvn" ]; then
      MAVEN_HOME="$EXTRACTED"
      MAVEN_CMD="$MAVEN_HOME/bin/mvn"
    fi
  fi
fi

exec "$MAVEN_CMD" "$@"
