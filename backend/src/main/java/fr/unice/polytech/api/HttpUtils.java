package fr.unice.polytech.api;

import fr.unice.polytech.utils.logger.Logger;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class HttpUtils {

    private static final HttpClient client = HttpClient.newHttpClient();

    public static String getJson(String url) throws Exception {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        Logger.log("GET " + url + " returned " + response.statusCode() + " -  " + response.body());
        if(response.statusCode() == 500){
            throw new Exception("GET " + url + " failed");
        }
        return response.body();
    }

    public static void postJson(String url, String json) throws Exception {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();
        HttpResponse<Void> response = client.send(request, HttpResponse.BodyHandlers.discarding());

        Logger.log("POST " + url + " returned " + response.statusCode() + " -  " + response.body());

        if(response.statusCode() == 500){
            throw new Exception("POST " + url + " failed");
        }
    }

    public static void putJson(String url, String json) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .PUT(HttpRequest.BodyPublishers.ofString(json))
                .build();
        HttpResponse<Void> response = client.send(request, HttpResponse.BodyHandlers.discarding());

        Logger.log("PUT " + url + " returned " + response.statusCode() + " -  " + response.body());

        if(response.statusCode() == 500){
            throw new Exception("PUT " + url + " failed");
        }
    }
}