package com.example.backend.controller;

import com.example.backend.service.EditorService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class Controller {
    private final EditorService service;

    public Controller() {
        this.service = new EditorService();
    }

    @PostMapping
    public String replaceKeyWords(@RequestBody String text, @RequestBody String pairs) {
        return service.replaceKeyWords(text, pairs);
    }
}
