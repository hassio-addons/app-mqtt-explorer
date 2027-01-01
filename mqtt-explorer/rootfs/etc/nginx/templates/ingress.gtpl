server {
    listen {{ .interface }}:{{ .port }} default_server;

    include /etc/nginx/includes/server_params.conf;
    include /etc/nginx/includes/proxy_params.conf;

    # Home Assistant compresses for the browser, and would unpack this first.
    gzip off;

    # The server asks browsers to only ever use HTTPS for this host, its
    # subdomains included, for the coming year. Behind Ingress that host is the
    # one Home Assistant is served on, which is not this app's to make promises
    # about, so the header is dropped on the way out.
    proxy_hide_header Strict-Transport-Security;

    # The client addresses everything relative to the page it was loaded
    # from, its Socket.IO endpoint included, so nothing in the responses
    # needs rewriting for the path Ingress serves it under.
    location / {
        allow   172.30.32.2;
        deny    all;

        proxy_pass http://backend;
    }
}
