#!/bin/bash
set -eu
cd "$(dirname "$0")"
OPTS=()
for part in '' .tree .commons .tree.analysis; do OPTS+=(--add-exports "java.base/jdk.internal.org.objectweb.asm$part=ALL-UNNAMED"); done
mkdir -p out
java -m jdk.compiler/com.sun.tools.javac.Main "${OPTS[@]}" -g:none -d out *.java
java -ea -cp out Tests
java "${OPTS[@]}" -cp out Patch "$@"
java -m jdk.compiler/com.sun.tools.javac.Main -cp "$2" -d out check/*.java
java -cp "out:$2" CheckTx
