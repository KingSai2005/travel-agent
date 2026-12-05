package com.travel.travel_agent.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import reactor.core.publisher.Flux;

import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;

@Service 
public class TravelChatService {
    
    private final ChatClient chatClient;
    private final VectorStore vectorStore;

    public TravelChatService(ChatClient chatclient,VectorStore vectorStore){
        this.chatClient=chatclient;
        this.vectorStore=vectorStore;
    }

    public String chat(String query,String conversationId){
        return chatClient
            .prompt()
            .user(query)
            .advisors(a -> a.param(ChatMemory.CONVERSATION_ID,conversationId))
            .call()
            .content();
    }
    public String chatWithKnowledge(String query,String conversationId){
         QuestionAnswerAdvisor qaAdvisor = QuestionAnswerAdvisor.builder(vectorStore)
                .searchRequest(SearchRequest.builder()
                        .similarityThreshold(0.5)
                        .topK(3)
                        .build())
                .build();

        return chatClient
                .prompt()
                .user(query)
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, conversationId))
                .advisors(qaAdvisor)
                .call()
                .content();
    }

      // streaming version — same prompt setup, .stream() instead of .call()
    public Flux<String> streamChat(String query, String conversationId) {

         QuestionAnswerAdvisor qaAdvisor = QuestionAnswerAdvisor.builder(vectorStore)
            .searchRequest(SearchRequest.builder()
                    .similarityThreshold(0.5)
                    .topK(3)
                    .build())
            .build();

        return chatClient
                .prompt()
                .user(query)
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, conversationId))
                .advisors(qaAdvisor)
                .stream()
                .content();
    }
}
