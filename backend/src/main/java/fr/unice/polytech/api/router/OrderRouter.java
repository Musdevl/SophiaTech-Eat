package fr.unice.polytech.api.router;

import com.sun.net.httpserver.HttpServer;
import fr.unice.polytech.api.DTO.OrderDTO;
import fr.unice.polytech.api.Serializer.DishSerializer;
import fr.unice.polytech.api.Serializer.OrderSerializer;
import fr.unice.polytech.entities.order.Location;
import fr.unice.polytech.entities.order.PaymentType;
import fr.unice.polytech.facades.OrderFacade;
import fr.unice.polytech.utils.logger.Logger;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.List;

public class OrderRouter extends AbstractRouter {
    private final OrderFacade orderFacade;
    private final int port;

    public  OrderRouter() {
        this.orderFacade = new OrderFacade();
        this.port = 8082;
        this.start();
    }

    public void start() {
        try {
            HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
            server.createContext("/", this);
            server.start();
            System.out.println("OrderRouteur running on port " + port);
        }
        catch (IOException e){
            System.out.println("Erreur : OrderRouteur server does not start correctly");
        }
    }


    protected Response handleGet(String[] parts) {
        Response response = new Response(404, "No route found");

        // GET /orders/{order_id}
        if (parts.length == 3 && parts[1].equals("orders")) {
            int orderId = Integer.parseInt(parts[2]);
            response.setResponse(OrderSerializer.orderToJson(orderFacade.getOrder(orderId)));
            response.setStatus(200);
        }
        // GET /orders/on-going-orders/dishes
        else if(parts.length == 4 && parts[1].equals("orders") && parts[2].equals("on-going-orders") && parts[3].equals("dishes")) {
            List<Integer> onGoingOrdersIds = orderFacade.getOnGoingOrdersIds();
            response.setResponse(DishSerializer.dishIdsToJson(onGoingOrdersIds));
            response.setStatus(200);
        }

        return response;
    }

    protected Response handlePost(String[] parts, String body) throws IOException {
        Response response = new Response(404, "No route found");

        Logger.moreInfo("POST Body : " + body);

        // POST /customers
        if (parts[1].equals("orders")) {
            OrderDTO orderDTO = OrderSerializer.jsonToOrderDTO(body);
            orderFacade.placeOrder(orderDTO.customerName,
                    orderDTO.restaurantId,
                    orderDTO.scheduleId,
                    Location.valueOf(orderDTO.location),
                    orderDTO.orderedDishes,
                    orderDTO.paymentInfo,
                    PaymentType.valueOf(orderDTO.paymentType));
            response.setStatus(201);
            response.setResponse("Order Successfully created");
        }

        return response;
    }

    @Override
    protected Response handlePut(String[] parts, String body) throws Exception {
        return new Response(404, "Not found");    }

    @Override
    protected Response handleDelete(String[] parts) throws Exception {
        return new Response(404, "Not found");    }
}
