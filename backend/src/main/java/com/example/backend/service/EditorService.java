package com.example.backend.service;

import org.springframework.web.multipart.MultipartFile;

public interface EditorService {
    String replaceKeyWords(MultipartFile text, MultipartFile newPairs);
}
