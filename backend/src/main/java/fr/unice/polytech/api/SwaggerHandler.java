package fr.unice.polytech.api;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.InputStream;

public class SwaggerHandler implements HttpHandler {

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String path = exchange.getRequestURI().getPath();

        if (path.equals("/swagger.yaml")) {
            serveYaml(exchange);
        } else if (path.equals("/swagger")) {
            serveSwaggerUi(exchange);
        } else {
            exchange.sendResponseHeaders(404, -1);
        }
    }

    private void serveYaml(HttpExchange exchange) throws IOException {
        InputStream stream = SwaggerHandler.class
                .getClassLoader()
                .getResourceAsStream("swagger.yaml");

        if (stream == null) {
            exchange.sendResponseHeaders(404, -1);
            return;
        }

        byte[] data = stream.readAllBytes();
        exchange.getResponseHeaders().add("Content-Type", "application/yaml");
        exchange.sendResponseHeaders(200, data.length);
        exchange.getResponseBody().write(data);
        exchange.close();
    }

    private void serveSwaggerUi(HttpExchange exchange) throws IOException {
        InputStream stream = SwaggerHandler.class
                .getClassLoader()
                .getResourceAsStream("swagger-ui/index.html");

        if (stream == null) {
            exchange.sendResponseHeaders(404, -1);
            return;
        }

        byte[] data = stream.readAllBytes();
        exchange.getResponseHeaders().add("Content-Type", "text/html");
        exchange.sendResponseHeaders(200, data.length);
        exchange.getResponseBody().write(data);
        exchange.close();
    }
}
