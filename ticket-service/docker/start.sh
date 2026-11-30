#!/bin/bash
set -e
export JAVA_TOOL_OPTIONS="${JAVA_TOOL_OPTIONS:+$JAVA_TOOL_OPTIONS }--add-opens=java.base/java.time=ALL-UNNAMED --add-opens=java.base/java.math=ALL-UNNAMED"
asadmin="$PAYARA_DIR/bin/asadmin"
app_dir=/opt/payara/ticket
admin=("$asadmin" --interactive=false --host localhost --port 4848 --user admin
       --passwordfile "$PASSWORD_FILE" --secure=true)
"$asadmin" --passwordfile "$PASSWORD_FILE" start-domain --verbose "$DOMAIN_NAME" &
server_pid=$!
trap '"$asadmin" --passwordfile "$PASSWORD_FILE" stop-domain "$DOMAIN_NAME" || true' EXIT
trap 'exit 0' INT TERM
until "${admin[@]}" list-applications >/dev/null 2>&1; do
    kill -0 "$server_pid" 2>/dev/null || exit 1
    sleep 1
done
"${admin[@]}" add-resources "$app_dir/jdbc-resources.xml"
"${admin[@]}" deploy --force=true "$app_dir/ticket_ejb-1.0-SNAPSHOT.jar"
"${admin[@]}" deploy --force=true --contextroot / "$app_dir/ticket-web.war"
wait "$server_pid"