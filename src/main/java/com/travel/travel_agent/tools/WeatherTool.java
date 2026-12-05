package com.travel.travel_agent.tools;

import java.util.Map;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import org.springframework.beans.factory.annotation.Value;

@Service 
public class WeatherTool {
    
    private final RestClient restClient;

    public WeatherTool(RestClient restClient){
        this.restClient=restClient;
    }

    @Value ("${app.weather.api-key}")
    private String weatherApiKey;

    @Tool(description = "Get current weather information for a given city, useful for travel planning advice.")
    public String getWeather(@ToolParam (description = "city to get weather information for") String city){
        var response=restClient
                    .get()
                    .uri(builder -> builder.path("/current.json")
                                .queryParam("key", weatherApiKey)
                                .queryParam("q", city)
                                .build())
                    .retrieve()
                    .body(new org.springframework.core.ParameterizedTypeReference<Map<String, Object>>() {});

        return response.toString();
    }
}
