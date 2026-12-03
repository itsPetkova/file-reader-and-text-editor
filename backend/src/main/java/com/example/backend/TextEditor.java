package com.example.backend;

import lombok.Getter;

import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

@Getter
public class TextEditor {
    private final Map<String, String> pairs;

    public TextEditor() {
        this.pairs = new HashMap<>();
    }

    public String replaceKeyWords() {
        this.parseWordPairs();
        StringBuilder sb = new StringBuilder();

        try (Scanner scanner = new Scanner("resources/static/Textbeispiel.txt")) {
            while (scanner.hasNext()) {
                String word = scanner.next();
                sb.append(pairs.getOrDefault(word, word));
            }
        }
        return sb.toString();
    }

    private void parseWordPairs() {
        if (!pairs.isEmpty()) pairs.clear();

        try (Scanner scanner = new Scanner("resources/static/Austauschliste.txt")) {
            while ((scanner.hasNextLine())) {
                String line = scanner.nextLine();
                String[] pair = line.split("; ");
                pairs.put(pair[0], pair[1]);
            }
        }
    }
}
