package com.travel.travel_agent.service;

import org.springframework.ai.image.ImageModel;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.stereotype.Service;

@Service 
public class ImageService {

    private final ImageModel imageModel;

    public ImageService(ImageModel imageModel){
        this.imageModel=imageModel;
    }

    public String generateDestinationImage(String destination){
        String prompt="A beautiful, realistic travel photo of " + destination + ", vibrant colors, daytime, high detail.";

        var imageResponse=imageModel.call(new ImagePrompt(prompt));

        return imageResponse.getResult().getOutput().getUrl();
    }

}
