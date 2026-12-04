package com.example.backend.service;

import com.example.backend.TextEditor;
import org.springframework.stereotype.Service;

@Service
public class EditorService {
    private final TextEditor editor;

    public EditorService() {
        this.editor = new TextEditor();
    }

    public String replaceKeyWords(String text, String newPairs) {
        editor.parseWordPairs(newPairs);
        return editor.replaceKeyWords(text);
    }
}
