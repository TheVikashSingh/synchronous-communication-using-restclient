package com.restclient.use.synchronous.controller;

import com.restclient.use.synchronous.service.ServiceBService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ServiceBConsumerController {

    private ServiceBService serviceBService;

    public ServiceBConsumerController(ServiceBService serviceBService){
        this.serviceBService =  serviceBService;
    }

    @GetMapping("/data")
    public String getDataFromServiceA(){
        return serviceBService.serviceACaller();
    }
}
