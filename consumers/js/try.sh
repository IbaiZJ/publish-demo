#!/bin/sh
# Installs each npm channel in a temporary copy of this project.
set -e
cp -r /src /tmp/app
cd /tmp/app

for package in @ibaizj/lendit-pricing @ibaizj/lendit-pricing@next @ibaizj/lendit-pricing@dev; do
  echo "npm install $package"
  npm install --silent "$package"
  echo "    $(node index.js)"
done

echo
npm view @ibaizj/lendit-pricing dist-tags versions
