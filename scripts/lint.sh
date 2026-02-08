#!/usr/bin/env bash
set -euo pipefail

cd "$(dirname "$0")/.."

FIX_FLAG=""
if [[ "${1:-}" == "--fix" ]]; then
    FIX_FLAG="--auto-correct"
    echo "🔧 Running Detekt with auto-correct..."
else
    echo "🔍 Running Detekt..."
fi

./gradlew detekt ${FIX_FLAG:+"-Ddetekt.auto-correct=true"}

echo "🧪 Running tests..."
./gradlew jsNodeTest

echo "✅ Lint and tests passed!"
