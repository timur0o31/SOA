#!/bin/bash
set -e
export JAVA_TOOL_OPTIONS="${JAVA_TOOL_OPTIONS:+$JAVA_TOOL_OPTIONS }--add-opens=java.base/java.time=ALL-UNNAMED --add-opens=java.base/java.math=ALL-UNNAMED"
asadmin="$PAYARA_DIR/bin/asadmin"
app_dir=/opt/payara/ticket
admin=("$asadmin" --interactive=false --host localhost --port 4848 --user admin
       --passwordfile "$PASSWORD_FILE" --secure=true)
tls_keystore=/run/ticket-tls/keystore.p12
if [[ -f "$tls_keystore" || -n "${TICKET_TLS_PASSWORD:-}" ]]; then
    : "${TICKET_TLS_PASSWORD:?Set the password for the Ticket TLS keystore}"
    export PAYARA_KEYSTORE_PASSWORD="${PAYARA_KEYSTORE_PASSWORD:-changeit}"
    domain_config="$PAYARA_DIR/glassfish/domains/$DOMAIN_NAME/config"
    source_alias=$(keytool -J-Duser.language=en -J-Duser.country=US -list -v \
        -keystore "$tls_keystore" -storepass:env TICKET_TLS_PASSWORD |
        awk -F ': ' '/^Alias name: / && !found { print $2; found=1 }')

    keytool -importkeystore -noprompt \
        -srckeystore "$tls_keystore" -srcstoretype PKCS12 \
        -srcstorepass:env TICKET_TLS_PASSWORD -srcalias "$source_alias" \
        -destkeystore "$domain_config/keystore.p12" -deststoretype PKCS12 \
        -deststorepass:env PAYARA_KEYSTORE_PASSWORD -destalias ticket-service

    # Select the certificate before Payara initializes the HTTPS listener.
    sed -i '/<protocol name="http-listener-2"/,/<\/protocol>/s/cert-nickname="s1as"/cert-nickname="ticket-service"/' \
        "$domain_config/domain.xml"
fi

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