package com.example.springrestapi.service;

import com.example.springrestapi.client.DogResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class DogService {

    private final RestClient rest;

    public DogService(RestClient rest) {
        this.rest = rest;
    }

    public DogResponse fetchRandom() {
        return rest.get()
                .uri("/breeds/image/random")
                .retrieve()
                .body(DogResponse.class);
    }
}
