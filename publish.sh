#!/bin/bash

cd publish/

CURSEFORGE_TOKEN=$(cat ~/auth_tokens/Curseforge) MODRINTH_TOKEN=$(cat ~/auth_tokens/Modrinth) uv run python publish.py "$@"
