package fr.unice.polytech.api;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import fr.unice.polytech.api.router.SuggestionRouter;
import fr.unice.polytech.api.router.OrderRouter;
import fr.unice.polytech.api.router.RestaurantRouter;
import fr.unice.polytech.api.router.CustomerRouter;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.Map;

public class Gateway implements HttpHandler{

    private final int port;
    private final Map<String, HttpHandler> routers = new HashMap<>();

    public Gateway() {
        this(8080);
    }

    public Gateway(int port){
        this.port = port;
        this.setupRouters();
    }

    public static void addCorsHeaders(HttpExchange exchange) {
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "*");
        exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "*");
    }


    private void setupRouters() {
        routers.put("/restaurants", new RestaurantRouter());
        routers.put("/orders", new OrderRouter());
        routers.put("/customers", new CustomerRouter());
        routers.put("/suggestion", new SuggestionRouter());
        SwaggerHandler swaggerHandler = new SwaggerHandler();
        routers.put("/swagger", swaggerHandler);
        routers.put("/swagger.yaml", swaggerHandler);
    }

    public void start() throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/", this);
        server.start();
        System.out.println("Gateway running on port " + port);
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String path = exchange.getRequestURI().getPath();
        String method = exchange.getRequestMethod();

        addCorsHeaders(exchange);

        if (method.equals("OPTIONS")) {
            exchange.sendResponseHeaders(204, -1); // No Content
            exchange.getResponseBody().close();
            return;
        }

        for (Map.Entry<String, HttpHandler> entry : routers.entrySet()) {
            if (path.startsWith(entry.getKey())) {
                entry.getValue().handle(exchange);
                return;
            }
        }

        exchange.sendResponseHeaders(404, 0);
        exchange.getResponseBody().close();
    }
}