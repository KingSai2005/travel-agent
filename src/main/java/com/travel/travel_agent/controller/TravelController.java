package com.travel.travel_agent.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.travel.travel_agent.service.TravelChatService;
import com.travel.travel_agent.service.TravelDataLoader;

import reactor.core.publisher.Flux;

@RestController 
@RequestMapping ("/travel")
public class TravelController {

    private final TravelChatService travelChatService;

    private final TravelDataLoader travelDataLoader;

    public TravelController(TravelChatService travelChatService,TravelDataLoader travelDataLoader){
        this.travelChatService=travelChatService;
        this.travelDataLoader=travelDataLoader;
    }

     @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam String query,@RequestParam String conversationId) {
        return ResponseEntity.ok(travelChatService.chat(query,conversationId));
    }

    @GetMapping("/load-data")
    public ResponseEntity<String> loadData() {
        return ResponseEntity.ok(travelDataLoader.loadDestinationData());
    }

      @GetMapping("/chat-with-knowledge")
    public ResponseEntity<String> chatWithKnowledge(
            @RequestParam String query,
            @RequestParam String conversationId
    ) {
        return ResponseEntity.ok(travelChatService.chatWithKnowledge(query, conversationId));
    }

     @GetMapping("/chat-stream")
    public  Flux<String> chatStream(@RequestParam  String query,@RequestParam String conversationId){
        return travelChatService.streamChat(query, conversationId);
    }
}
