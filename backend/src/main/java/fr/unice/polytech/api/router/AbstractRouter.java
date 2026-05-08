package fr.unice.polytech.api.router;

import com.sun.net.httpserver.HttpExchange;
import exception.api.InvalidUserInput;
import exception.customer.CustomerAlreadyExists;
import exception.customer.CustomerDoesNotExist;
import exception.order.CustomerAlreadyInOrder;
import exception.order.OrderDoesNotExist;
import exception.restaurant.DishDoesNotExist;
import exception.restaurant.RestaurantAlreadyExist;
import exception.restaurant.RestaurantDoesNotExist;
import exception.restaurant.ScheduleDoesNotExist;
import fr.unice.polytech.entities.customer.Customer;
import fr.unice.polytech.utils.logger.Logger;

import java.io.IOException;
import java.io.OutputStream;

public abstract class AbstractRouter implements com.sun.net.httpserver.HttpHandler {


    protected void sendResponse(HttpExchange exchange, int status, String response) throws IOException {
        exchange.sendResponseHeaders(status, response.length());
        OutputStream os = exchange.getResponseBody();
        os.write(response.getBytes());
        os.close();
    }

    public void handle(HttpExchange exchange) throws IOException{

        Response response;

        String method = exchange.getRequestMethod();
        String path = exchange.getRequestURI().getPath();

        if (path.endsWith("/")) path = path.substring(0, path.length() - 1);
        Logger.log(method + " " + path); // Ne pas mettre dans la gateway sinon appel dans l'appli pas log

        String[] parts = path.split("/");

        try {
            switch (method) {
                case "GET" -> response = handleGet(parts);
                case "POST" ->{
                    String body = new String(exchange.getRequestBody().readAllBytes());
                    response = handlePost(parts, body);
                }
                case "PUT" ->{
                    String body = new String(exchange.getRequestBody().readAllBytes());
                    response = handlePut(parts, body);
                }
                case "DELETE" -> response = handleDelete(parts);
                default -> response = new Response(405, "Method not allowed");
            }
        }
        catch (InvalidUserInput | RestaurantDoesNotExist | CustomerDoesNotExist | ScheduleDoesNotExist |
               DishDoesNotExist | OrderDoesNotExist e){
            response = new Response(400, e.getMessage());
        }
        catch(RestaurantAlreadyExist | CustomerAlreadyExists | CustomerAlreadyInOrder e){
            response = new Response(409, e.getMessage());
        }
        catch (Exception e) {
            response = new Response(500, "Internal Server Error: " + e.getMessage());
        }

        Logger.logSpace();
        sendResponse(exchange, response.getStatus(), response.getResponse());
    }

    protected abstract Response handleGet(String[] parts) throws Exception;
    protected abstract Response handlePost(String[] parts, String body) throws Exception;
    protected abstract Response handlePut(String[] parts, String body) throws Exception;
    protected abstract Response handleDelete(String[] parts) throws Exception;
}
