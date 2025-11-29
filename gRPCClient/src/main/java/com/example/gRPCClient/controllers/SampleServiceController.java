package com.example.gRPCClient.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.gRPCClient.client.GrpcClient;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/api/v1/sample")
public class SampleServiceController {
    
    private final GrpcClient grpcClient;

    public SampleServiceController(GrpcClient grpcClient) {
        this.grpcClient = grpcClient;
    }

    @GetMapping("/hello")
    public String sayHello(@RequestParam String name) {
        return grpcClient.sayHello(name);
    }
    
}
