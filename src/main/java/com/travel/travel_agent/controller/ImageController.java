package com.travel.travel_agent.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.travel.travel_agent.service.ImageService;

@RestController 
@RequestMapping ("/travel")
public class ImageController {
    
    private  final ImageService imageService;

    public ImageController(ImageService imageService){
        this.imageService=imageService;
    }
    @GetMapping ("/destination-image")
    public ResponseEntity<String> getDestinationImage(@RequestParam String destination) {
        String imageUrl=imageService.generateDestinationImage(destination);
        return ResponseEntity.ok(imageUrl);
    }
}
