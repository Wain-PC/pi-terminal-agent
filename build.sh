#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"

ide="${IDE_HOME:-/Applications/IntelliJ IDEA.app/Contents}"
gradle_lib="${GRADLE_LIB:-$(brew --prefix gradle)/libexec/lib}"
java="$ide/jbr/bin/java"
if [[ ! -x "$java" ]]; then
    java="$ide/jbr/Contents/Home/bin/java"
fi
terminal="$ide/plugins/terminal/lib/terminal.jar"
classpath="$terminal"
for dependency in "$ide"/lib/*.jar; do
    classpath="$classpath:$dependency"
done

work=$(mktemp -d)
trap 'rm -rf "$work"' EXIT
plugin=pi-terminal-agent
mkdir -p "$work/$plugin/lib" build

compile() {
    "$java" -cp "$gradle_lib/*" org.jetbrains.kotlin.cli.jvm.K2JVMCompiler \
        -no-stdlib -no-reflect -jvm-target 25 -classpath "$classpath" "$@"
}

compile -d "$work/classes" src/PiTerminalAgentProvider.kt
artifact="$work/$plugin/lib/$plugin.jar"
jar --create --file "$artifact" -C "$work/classes" . -C resources .
classpath="$artifact:$classpath"
compile -d "$work/test" test/ProviderSmokeTest.kt
"$java" -Djava.awt.headless=true -cp "$work/test:$classpath" dev.piterminal.ProviderSmokeTestKt
(cd "$work" && zip -q -r "$plugin.zip" "$plugin")
mv "$work/$plugin.zip" "build/$plugin.zip"
printf 'Built %s/build/%s.zip\n' "$PWD" "$plugin"
