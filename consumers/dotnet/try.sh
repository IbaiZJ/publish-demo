#!/bin/sh
# Installs the stable and the newest test version in a temporary copy of this project.
set -e
cp -r /src /tmp/app
cd /tmp/app

for option in "" "--prerelease"; do
  echo "dotnet add package LendIt.Pricing $option"
  dotnet add package LendIt.Pricing $option > add.log || { cat add.log; exit 1; }
  echo "    $(dotnet run)"
done
