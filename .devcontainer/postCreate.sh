#!/usr/bin/env bash
set -euo pipefail
sudo apt-get update
sudo apt-get -y install sl
for rc in "$HOME/.bashrc" "$HOME/.zshrc"; do
  line="export PATH=\$PATH:/usr/games"
  grep -Fqx "$line" "$rc" 2>/dev/null || printf "%s\n" "$line" >> "$rc"
done
