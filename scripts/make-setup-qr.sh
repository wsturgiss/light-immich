#!/usr/bin/env bash
# Generates a QR code for Immich's Settings > Connect Immich > Scan setup code.
#
#   scripts/make-setup-qr.sh [--allow-http] [--terminal] <server-url> [out.png]
#
# The API key is never a command-line argument, which would leave it in shell history and
# visible in `ps`. Set IMMICH_API_KEY, or leave it unset to be prompted for it (input hidden):
#
#   scripts/make-setup-qr.sh https://photos.example.com
#   IMMICH_API_KEY=... scripts/make-setup-qr.sh https://photos.example.com immich-setup.png
#   scripts/make-setup-qr.sh --allow-http --terminal http://192.168.1.20:2283
#
# --allow-http  accept an http:// URL. The app then turns on "Allow unencrypted HTTP", and the
#               API key and photos travel unencrypted. Use it only on a trusted local network.
# --terminal    also draw the QR code in this terminal instead of only writing the PNG.
#
# Encodes {"type":"light-immich-setup","version":1,"url":"...","apiKey":"..."}. The PNG (and a
# terminal QR code) holds the API key: treat it like the key itself, and delete it after scanning.
#
# Needs qrencode (pacman -S qrencode) and python3 (for JSON escaping).
set -euo pipefail

usage() {
    sed -n '2,20p' "$0" | sed 's/^# \{0,1\}//'
    exit "${1:-0}"
}

allow_http=false
terminal=false
args=()
for arg in "$@"; do
    case "$arg" in
        --allow-http) allow_http=true ;;
        --terminal) terminal=true ;;
        -h | --help) usage 0 ;;
        -*) echo "Unknown option: $arg" >&2; usage 2 ;;
        *) args+=("$arg") ;;
    esac
done
[[ ${#args[@]} -ge 1 && ${#args[@]} -le 2 ]] || usage 2

url=${args[0]}
out=${args[1]:-immich-setup-qr.png}

if [[ $url =~ ^[Hh][Tt][Tt][Pp][Ss]://[^/[:space:]]+ ]]; then
    :
elif [[ $url =~ ^[Hh][Tt][Tt][Pp]://[^/[:space:]]+ ]]; then
    $allow_http || { echo "http:// sends the API key unencrypted; pass --allow-http if you mean it: $url" >&2; exit 2; }
else
    echo "URL must start with https:// (or http:// with --allow-http) and include a host: $url" >&2
    exit 2
fi

command -v qrencode >/dev/null || { echo "qrencode not found (pacman -S qrencode)" >&2; exit 1; }
command -v python3 >/dev/null || { echo "python3 not found" >&2; exit 1; }

api_key=${IMMICH_API_KEY:-}
if [[ -z ${api_key// /} ]]; then
    read -r -s -p "Immich API key: " api_key
    echo >&2
fi
[[ -n ${api_key// /} ]] || { echo "No API key given." >&2; exit 2; }

# json.dumps does the escaping; the key travels through the environment, never argv.
payload=$(SETUP_URL="$url" SETUP_KEY="$api_key" python3 -c '
import json, os
print(json.dumps({
    "type": "light-immich-setup",
    "version": 1,
    "url": os.environ["SETUP_URL"].strip(),
    "apiKey": os.environ["SETUP_KEY"].strip(),
}, separators=(",", ":")))
')
unset api_key

# Error correction M and a generous module size: the LP3's camera is small and the code is
# usually scanned off a laptop screen. The PNG is readable only by its owner.
(umask 077 && printf '%s' "$payload" | qrencode --level=M --size=10 --margin=4 --output="$out")
if $terminal; then
    printf '%s' "$payload" | qrencode --level=M --margin=2 --type=ansiutf8
fi
unset payload

echo "Wrote $out for $url. It contains the API key: delete it after scanning." >&2
