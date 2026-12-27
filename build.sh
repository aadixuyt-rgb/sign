#!/usr/bin/env sh
set -eu
gradle build
printf '\nGotowy plik: build/libs/signswapfix-1.0.0.jar\n'
