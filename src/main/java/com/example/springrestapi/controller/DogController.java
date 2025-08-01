package com.example.springrestapi.controller;

import com.example.springrestapi.client.DogResponse;
import com.example.springrestapi.service.DogService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DogController {

    private final DogService dogService;

    public DogController(DogService dogService) {
        this.dogService = dogService;
    }

    // 元の JSON をそのまま返す
    @GetMapping("/dog")
    public DogResponse dog() {
        return dogService.fetchRandom();
    }

    // 画像URLだけ返す（任意）
    @GetMapping("/dog/url")
    public String dogImageUrl() {
        return dogService.fetchRandom().getMessage();
    }
}
