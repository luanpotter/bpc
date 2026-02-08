#!/usr/bin/env bash
set -euo pipefail

cd "$(dirname "$0")/.."

echo "🔨 Building Kotlin/JS project..."

# Run the Gradle distribution build (creates complete distributable output)
./gradlew jsBrowserDistribution

# Create dist folder
rm -rf dist
mkdir -p dist

# Copy the distribution files (official output location for jsBrowserDistribution)
cp -r build/dist/js/productionExecutable/* dist/

echo "✅ Build complete! Output in ./dist/"
echo ""
echo "To view the website, you can:"
echo "  cd dist && python3 -m http.server 8080"
echo "  Then open http://localhost:8080"
