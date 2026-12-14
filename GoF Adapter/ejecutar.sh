#!/usr/bin/env bash
set -e
cd "$(dirname "$0")"
rm -rf salida && mkdir salida
javac -encoding UTF-8 -d salida $(find src -name '*.java')
java -Dstdout.encoding=UTF-8 -cp salida bossrush.Principal
java -Dstdout.encoding=UTF-8 -cp salida bossrush.PruebaAdaptador
