package com.travel.travel_agent.config;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

import com.travel.travel_agent.tools.PlacesTool;
import com.travel.travel_agent.tools.SimpleDateTimeTool;
import com.travel.travel_agent.tools.WeatherTool;

@Configuration 
public class AiConfig {

    @Bean 
    public ChatMemory chatMemory(){
        return MessageWindowChatMemory.builder()
                .chatMemoryRepository(new InMemoryChatMemoryRepository())
                .maxMessages(20)
                .build();
    }

    //bean for weather toolcalling this bean givesus base url
    @Bean
    public RestClient restClient(){
        return  RestClient
        .builder()
        .baseUrl("http://api.weatherapi.com/v1")
        .build();
    }

    //bean for map tool
    @Bean
public RestClient mapboxRestClient() {
    return RestClient
            .builder()
            .baseUrl("https://api.mapbox.com")
            .build();
}
    
    //@Qualifier("googleGenAiChatModel") using this we telling chatclient to use googlegenai model not ollama becuase we have both ollama and ganai dependency in pom.xml so chatclient getting confuse which to use so we tell him use google genai not ollama  ,ollama model we use for embedding not for chat
    @Bean
    public ChatClient chatClient(@Qualifier("googleGenAiChatModel") ChatModel chatModel,ChatMemory chatMemory,WeatherTool weatherTool,ToolCallbackProvider toolCallbackProvider,PlacesTool PlacesTool){
        MessageChatMemoryAdvisor mAdvisor=MessageChatMemoryAdvisor.builder(chatMemory).build();
        return ChatClient.builder(chatModel) //here we tell which chatmodel to use due only chatclient.builder we was using before in this method parameter getting confuse which chatmodel to use after adding ollama chatmodel=ollama and google ganai here is confuse chatclient which to use but before adding ollama chatmodel=GoogleGenAiChatModel=gemini no confusion directly use gemini
                .defaultSystem("you are helpful and friendly travel planing agent.")
                .defaultToolCallbacks(toolCallbackProvider)
                .defaultTools(new SimpleDateTimeTool(),weatherTool,PlacesTool)
                .defaultAdvisors(mAdvisor ,
                new SafeGuardAdvisor(List.of("politics", "religion", "coding help", "homework", "medical advice", "legal advice")),
                new SimpleLoggerAdvisor())
                .build();
    }
}
