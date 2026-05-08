package fr.unice.polytech.api.router;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.sun.net.httpserver.HttpServer;
import fr.unice.polytech.api.DTO.DishTemplateDTO;
import fr.unice.polytech.api.Serializer.CustomerSerializer;
import fr.unice.polytech.utils.logger.Logger;


import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.Optional;

import static fr.unice.polytech.api.Serializer.DishTemplateSerializer.DishTemplateDTOToJson;

public class SuggestionRouter extends AbstractRouter {


    private final int port;
    private final fr.unice.polytech.services.SuggestionService suggestionService;

    public SuggestionRouter() {
        super();
        this.port = 8084;
        this.suggestionService = new fr.unice.polytech.services.SuggestionService();
        this.start();
    }

    public void start() {
        try {
            HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
            server.createContext("/", this);
            server.start();
            System.out.println("SuggestionRouter running on port " + port);
        }
        catch (IOException e){
            System.out.println("Erreur : SuggestionRouter server does not start correctly");
        }
    }


    protected Response handleGet(String[] parts) {
        Response response = new Response(404, "Not found");
        // GET /suggestions/dishes/{user_input}
        if(parts.length == 4 && parts[1].equals("suggestions") && parts[2].equals("dishes")) {
            String user_input = parts[3];
            Optional<DishTemplateDTO> result = suggestionService.suggestTemplate(user_input);
            if(result.isPresent()) {
                response.setStatus(200);
                response.setResponse(DishTemplateDTOToJson(result.get()));
            }
            else {
                response.setStatus(204);
                response.setResponse("No template found");
            }
        }
        return response;
    }


    @Override
    public Response handlePost(String[] parts, String body) throws JsonProcessingException {
        Response response = new Response(404, "Not found");
        // POST /suggestions/dishes/picture
        if(parts.length == 4 && parts[1].equals("suggestions") && parts[2].equals("dishes") && parts[3].equals("picture")){
            String picture_data = CustomerSerializer.getValue(body, "picture_data");
            Optional<DishTemplateDTO> result = suggestionService.suggestTemplateFromPicture(picture_data);
            if(result.isPresent()) {
                response.setStatus(201);
                response.setResponse(DishTemplateDTOToJson(result.get()));
            } else {
                response.setStatus(204);
                response.setResponse("No template found");
            }
        }
        return response;

    }

    @Override
    public Response handlePut(String[] parts, String body) {
        return new Response(404, "Not found");
    }

    @Override
    public Response handleDelete(String[] parts)  {
        return new Response(404, "Not found");
    }
}
