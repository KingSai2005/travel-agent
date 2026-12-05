package com.travel.travel_agent.tools;

import java.time.LocalDateTime;
import java.time.ZoneId;

import org.springframework.ai.tool.annotation.Tool;

public class SimpleDateTimeTool {
    
    @Tool(description ="get the current date and time,useful for calculating trip dates relative to today") 
    public  String getCurrentDateTime(){
        return LocalDateTime.now(ZoneId.systemDefault()).toString();
    }
}
