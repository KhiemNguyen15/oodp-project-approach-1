#!/bin/sh
set -eu
cd "$(dirname "$0")"
mkdir -p out
javac -d out src/main/java/edu/oodp/registration/*.java
exec java -cp out edu.oodp.registration.Main
