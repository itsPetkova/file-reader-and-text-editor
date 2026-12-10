package com.example.backend.service;

import com.example.backend.TextEditor;
import com.example.backend.exception.FileParsingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Service
public class EditorServiceImpl implements EditorService {
    private final TextEditor editor;

    public EditorServiceImpl() {
        this.editor = new TextEditor();
    }

    public String replaceKeyWords(MultipartFile text, MultipartFile newPairs) {
        try {
            String textAsString = new String(text.getBytes(), StandardCharsets.UTF_8);
            String newPairsAsString = new String(newPairs.getBytes(), StandardCharsets.UTF_8);
            editor.parseWordPairs(newPairsAsString);
            return editor.replaceKeyWords(textAsString);
        } catch (IOException e) {
            throw new FileParsingException(e.getMessage());
        }
    }
}
