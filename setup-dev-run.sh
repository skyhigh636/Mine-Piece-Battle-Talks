#!/usr/bin/env bash
set -euo pipefail

mods_dir="${1:-${MINEPIECE_MODS_DIR:-}}"
if [[ -z "$mods_dir" || ! -d "$mods_dir" ]]; then
    echo "Usage: MINEPIECE_MODS_DIR=/path/to/minecraft/mods ./setup-dev-run.sh" >&2
    echo "       ./setup-dev-run.sh /path/to/minecraft/mods" >&2
    exit 2
fi

mods_dir="$(cd "$mods_dir" && pwd)"
project_dir="$(cd "$(dirname "$0")" && pwd)"
libs_dir="$project_dir/libs"
mkdir -p "$libs_dir"

required_mods=(minepiece geckolib kleiders_custom_renderer playeranimator)
for required_mod in "${required_mods[@]}"; do
    found_jar=""
    found_version=""
    while IFS= read -r -d '' jar; do
        metadata="$(unzip -p "$jar" META-INF/mods.toml 2>/dev/null || true)"
        version="$(awk -v id="$required_mod" '
            /^\[\[mods\]\]/ { in_mod = 1; selected = 0; next }
            /^\[\[/ { in_mod = 0; selected = 0 }
            in_mod && $0 ~ "^[[:space:]]*modId[[:space:]]*=[[:space:]]*\"" id "\"([[:space:]]*#.*)?[[:space:]]*$" {
                selected = 1
                next
            }
            in_mod && selected && $0 ~ "^[[:space:]]*version[[:space:]]*=" {
                sub(/^[^=]*=[[:space:]]*"/, "")
                sub(/".*/, "")
                found_version = $0
                selected = 0
            }
            END { if (found_version != "") print found_version }
        ' <<< "$metadata")"
        if [[ -n "$version" ]]; then
            found_jar="$jar"
            found_version="$version"
            break
        fi
    done < <(find "$mods_dir" -maxdepth 1 -type f -name '*.jar' -print0)

    if [[ -z "$found_jar" || -z "$found_version" ]]; then
        echo "Required mod '$required_mod' with a declared version was not found in: $mods_dir" >&2
        exit 1
    fi

    link="$libs_dir/$required_mod-$found_version.jar"
    if [[ -e "$link" && ! -L "$link" ]]; then
        echo "Refusing to overwrite an existing file: $link" >&2
        exit 1
    fi

    ln -sfn "$found_jar" "$link"
    echo "Linked $required_mod $found_version for dev remapping"
done
