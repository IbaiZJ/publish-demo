#!/usr/bin/env bash
# Runs version.sh as GitHub Actions would, once for each kind of event.
cd "$(dirname "$0")" || exit 1

try() {
  echo "$1 $2"
  GITHUB_REF_TYPE="$1" GITHUB_REF_NAME="$2" GITHUB_RUN_NUMBER=57 bash ./version.sh 2>&1 | sed 's/^/    /'
}

try branch main
try tag v1.1.0-rc.1
try tag v1.1.0
try tag v1.1
