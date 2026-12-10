package pk.asadbookcenter;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public final class BookCenterServer {
    private static final Map<String, String> PUBLIC_FILES = new HashMap<String, String>();

    static {
        PUBLIC_FILES.put("/", "index.html");
        PUBLIC_FILES.put("/index.html", "index.html");
        PUBLIC_FILES.put("/styles.css", "styles.css");
        PUBLIC_FILES.put("/app.js", "app.js");
    }

    private BookCenterServer() {
    }

    public static void main(String[] args) throws IOException {
        int port = args.length > 0 ? Integer.parseInt(args[0]) : 8080;
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/", BookCenterServer::handleRequest);
        server.setExecutor(null);
        server.start();
        System.out.println("Asad Book Center is running at http://localhost:" + port);
    }

    private static void handleRequest(HttpExchange exchange) throws IOException {
        String resource = PUBLIC_FILES.get(exchange.getRequestURI().getPath());
        if (resource == null) {
            sendText(exchange, 404, "Page not found");
            return;
        }

        try (InputStream input = BookCenterServer.class.getResourceAsStream("/public/" + resource)) {
            if (input == null) {
                sendText(exchange, 500, "Website resource is missing: " + resource);
                return;
            }

            byte[] body = input.readAllBytes();
            exchange.getResponseHeaders().set("Content-Type", contentType(resource));
            exchange.getResponseHeaders().set("X-Content-Type-Options", "nosniff");
            exchange.getResponseHeaders().set("Cache-Control", "no-cache");
            exchange.sendResponseHeaders(200, body.length);
            try (OutputStream output = exchange.getResponseBody()) {
                output.write(body);
            }
        } finally {
            exchange.close();
        }
    }

    private static String contentType(String resource) {
        if (resource.endsWith(".css")) {
            return "text/css; charset=UTF-8";
        }
        if (resource.endsWith(".js")) {
            return "text/javascript; charset=UTF-8";
        }
        return "text/html; charset=UTF-8";
    }

    private static void sendText(HttpExchange exchange, int status, String message) throws IOException {
        byte[] body = message.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "text/plain; charset=UTF-8");
        exchange.getResponseHeaders().set("X-Content-Type-Options", "nosniff");
        exchange.sendResponseHeaders(status, body.length);
        try (OutputStream output = exchange.getResponseBody()) {
            output.write(body);
        } finally {
            exchange.close();
        }
    }
}
