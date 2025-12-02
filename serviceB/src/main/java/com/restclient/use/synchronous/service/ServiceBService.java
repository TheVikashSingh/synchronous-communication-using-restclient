package com.restclient.use.synchronous.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class ServiceBService {

    private RestClient restClient;

    public ServiceBService(){
        this.restClient = RestClient
                .builder()
                .baseUrl("http://localhost:8081")
                .build();
    }

    public String serviceACaller(){
        String result = this.restClient
                .get()
                .uri("/api/producer/about")
                .retrieve()
                .body(String.class);

        return "Service B's recieved text is: " + result;
    }
}
