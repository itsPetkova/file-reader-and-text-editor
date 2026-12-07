package com.example.backend.controller;

import com.example.backend.service.EditorService;
import com.example.backend.service.EditorServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class Controller {
    @Autowired
    private final EditorService service;

    public Controller() {
        this.service = new EditorServiceImpl();
    }

    @PostMapping
    public String replaceKeyWords(@RequestBody MultipartFile text, @RequestBody MultipartFile pairs) {
        return service.replaceKeyWords(text, pairs);
    }
}
