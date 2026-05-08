package fr.unice.polytech.api.router;

import com.sun.net.httpserver.HttpServer;
import fr.unice.polytech.api.DTO.CustomerDTO;
import fr.unice.polytech.api.Serializer.CustomerSerializer;
import fr.unice.polytech.api.Serializer.OrderSerializer;
import fr.unice.polytech.services.CustomerService;

import java.io.IOException;
import java.net.InetSocketAddress;

public class CustomerRouter extends AbstractRouter {
    private final CustomerService customerService;

    private final int port;


    public CustomerRouter() {
        super();
        this.port = 8083;
        this.customerService = new CustomerService();
        this.start();
    }

    public void start() {
        try {
            HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
            server.createContext("/", this);
            server.start();
            System.out.println("CustomerRouter running on port " + port);
        }
        catch (IOException e){
            System.out.println("Erreur : CustomerRouter server does not start correctly");
        }
    }



    protected Response handleGet(String[] parts) throws Exception {
        Response response = new Response(404, "Not route found");
        // GET /customers/{customerId}
        if (parts.length == 3 && parts[1].equals("customers")) {
            String customerId = parts[2];
            response.setStatus(200);
            response.setResponse(CustomerSerializer.customerNameToJson(customerService.getCustomer(customerId)));
        }
        // GET /customers/{customerId}/order-history
        else if (parts.length == 4 && parts[1].equals("customers") && parts[3].equals("order-history")) {
            String customerId = parts[2];
            response.setStatus(200);
            response.setResponse(OrderSerializer.ordersStringToJSON(customerService.getCustomerOrdersHistory(customerId)));
        }
        // GET /customers/check-customer-account/{customerId}
        else if (parts.length == 4 && parts[1].equals("customers") && parts[2].equals("check-customer-account")) {
            String customerId = parts[3];
            this.customerService.createCustomerIfNotExist(customerId);
            response.setStatus(200);
            response.setResponse("User account checked successfully");
        }

        return response;
    }

    protected Response handlePost(String[] parts, String body) throws Exception {

        Response response = new Response(404, "No route found");

        // POST /customers
        if (parts.length == 2 && parts[1].equals("customers")) {
            CustomerDTO customerDTO = CustomerSerializer.jsonToCustomerDTO(body);
            customerService.createCustomer(customerDTO.customerName);
            response.setStatus(201);
            response.setResponse("Customer Successfully created");
        }

        // POST /customers/{customerId}/order-history
        else if (parts.length == 4 && parts[1].equals("customers") && parts[3].equals("order-history")) {
            String customerName = parts[2];
            System.out.println(body);
            int orderId = Integer.parseInt(CustomerSerializer.getValue(body, "orderId"));
            customerService.addOrderToHistory(orderId, customerName);
            response.setStatus(201);
            response.setResponse("Order Successfully added to history");
        }

        return response;
    }

    protected Response handlePut (String[] parts, String body) throws Exception {

        Response response = new Response(404, "No route found");

        // PUT /customers/credits
        if(parts.length == 3 && parts[1].equals("customers") && parts[2].equals("credits")){
            String customerName = CustomerSerializer.getValue(body, "customerName");
            double credits = Integer.parseInt(CustomerSerializer.getValue(body, "credits"));
            customerService.setCredit(customerName, credits);
            response.setStatus(201);
            response.setResponse("Customer successfully updated");
        }

        return response;
    }

    @Override
    protected Response handleDelete(String[] parts) throws Exception {
        return new Response(404, "Not found");
    }
}
