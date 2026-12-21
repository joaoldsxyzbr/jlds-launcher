#!/usr/bin/env bash
set -euo pipefail

version="${1:-}"
apk_path="${2:-}"
target_sha="${3:-}"
notes_file="${4:-}"
repository="${GITHUB_REPOSITORY:-}"

fail() {
  echo "::error::$1"
  exit 2
}

[[ "$version" =~ ^v[0-9]+\.[0-9]+\.[0-9]+$ ]] || fail "Versão inválida. Use o formato v0.0.0."
[[ "$apk_path" == *.apk && -s "$apk_path" ]] || fail "APK não encontrado ou vazio: $apk_path"
[[ "$target_sha" =~ ^[0-9a-fA-F]{40}$ ]] || fail "commit de destino inválido: $target_sha"
[[ -s "$notes_file" ]] || fail "Arquivo de notas não encontrado ou vazio: $notes_file"
[[ "$repository" =~ ^[^/]+/[^/]+$ ]] || fail "GITHUB_REPOSITORY inválido."
command -v gh > /dev/null 2>&1 || fail "GitHub CLI não encontrado."

if gh release view "$version" --repo "$repository" > /dev/null 2>&1; then
  echo "::error::Release $version já existe. Nenhuma alteração foi feita."
  exit 3
fi

asset_dir="$(mktemp -d)"
trap 'rm -rf "$asset_dir"' EXIT
asset_name="jlds-launcher-${version}-debug.apk"
asset_path="$asset_dir/$asset_name"
cp "$apk_path" "$asset_path"

if gh release create "$version" "$asset_path" \
  --repo "$repository" \
  --target "$target_sha" \
  --title "JLDS Launcher $version" \
  --notes-file "$notes_file" \
  --prerelease; then
  echo "Pré-release $version publicada com o anexo $asset_name."
else
  status=$?
  echo "::error::Falha ao publicar a pré-release $version."
  exit "$status"
fi
