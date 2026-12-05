#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "${BASH_SOURCE[0]}")/.."
mkdir -p out
javac -encoding UTF-8 --release 17 -d out src/CampusWalk.java tests/CampusWalkTest.java
java -cp out CampusWalkTest
demo=$(java -cp out CampusWalk)
printf '%s\n' "$demo"
[[ "$demo" == "gate -> hall -> library (5 minutes)" ]]
