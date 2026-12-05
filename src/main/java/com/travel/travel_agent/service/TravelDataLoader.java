package com.travel.travel_agent.service;

import java.util.List;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.JsonReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service 
public class TravelDataLoader {
    
    @Value ("classpath:destinations.json")
    private Resource destinationsResource;

    private final VectorStore vectorStore;

    public TravelDataLoader(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public String loadDestinationData(){
        //1 transform the data
        var jsonReader=new JsonReader(destinationsResource, "destination");
        List<Document> documents=jsonReader.read();

        //2 split the data ie create the splliteer obj to use it
        var splitter = TokenTextSplitter.builder()
                .withChunkSize(300)
                .withMinChunkSizeChars(400)
                .withMinChunkLengthToEmbed(10)
                .withMaxNumChunks(5000)
                .withKeepSeparator(true)
                .build();

        //split the data(in the document) using splitter
        List<Document> transformed=splitter.transform(documents);
        //add to vectorstore ie our database in mariadb
        this.vectorStore.add(transformed);

        return "Loaded " + documents.size() + " destinations, " + transformed.size() + " chunks saved to vector store.";



    }
    
}
