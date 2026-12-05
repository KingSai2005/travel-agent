package com.travel.travel_agent.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class PlacesTool {

    private final RestClient restClient;

    @Value("${app.mapbox.api-key}")
    private String mapboxApiKey;

    public PlacesTool(
            @Qualifier("mapboxRestClient") RestClient restClient) {
        this.restClient = restClient;
    }

    @Tool(description = """
Use this tool whenever the user asks to search or find real places,
beaches, restaurants, cafes, hotels, attractions, or other locations.
Always use this tool instead of relying on your own knowledge.
""")
    public String findPlaces(String query, String location) {

        String search = query + " in " + location;

        //here our url becomes https://api.mapbox.com/search/searchbox/v1/forward
        try {

        String result = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/search/searchbox/v1/forward")
                        .queryParam("q", search)
                        .queryParam("limit", 5)
                        .queryParam("access_token", mapboxApiKey)
                        .build())
                .retrieve()
                .body(String.class);

        return result;

    } catch (Exception e) {

        System.out.println("MAPBOX ERROR = " + e.getMessage());
        e.printStackTrace();
        return "Mapbox search failed: " + e.getMessage();
    }
    }
}