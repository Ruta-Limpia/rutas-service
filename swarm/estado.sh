#!/usr/bin/env bash
# Muestra el estado del cluster y del stack.
set -euo pipefail

echo "== Nodos"
docker node ls
echo
echo "== Servicios del stack"
docker stack services rutas
echo
echo "== Replicas de rutas-service"
docker service ps rutas_rutas-service --filter desired-state=running \
    --format 'table {{.Name}}\t{{.Node}}\t{{.CurrentState}}'
