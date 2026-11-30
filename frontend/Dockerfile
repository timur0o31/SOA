# syntax=docker/dockerfile:1
FROM caddy:2
COPY . /srv/
COPY <<'CADDY' /etc/caddy/Caddyfile
:80 {
    handle /api/v1/* {
        reverse_proxy ticket-service:8080
    }

    handle {
        root * /srv
        try_files {path} /index.html
        file_server
    }
}
CADDY
