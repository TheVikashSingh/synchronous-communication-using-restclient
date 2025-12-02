package com.restclient.use.synchronous.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/producer")
public class ServiceAProducerController {

    @GetMapping("/about")
    public String getDetails() {
        return "I am Jordan, the creator of this API running" +
                " on port 8081. Just created this.";
    }
}
