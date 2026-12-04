package com.example.backend;

import lombok.Getter;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import java.io.*;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Getter
public class TextEditor {
    private final Map<String, String> pairs;

    public TextEditor() {
        this.pairs = new HashMap<>();
    }

    public String replaceKeyWords(String text) {
        String pattern = pairs.keySet()
                .stream()
                .sorted(Comparator.comparing(String::length).reversed())
                .map(Pattern::quote)
                .collect(Collectors.joining("|"));
        Matcher matcher = Pattern.compile("\\b(" + pattern + ")\\b").matcher(text);
        StringBuilder result = new StringBuilder();

        while (matcher.find()) {
            String word = matcher.group();
            matcher.appendReplacement(
                    result,
                    Matcher.quoteReplacement(pairs.getOrDefault(word, word))
            );
        }

        matcher.appendTail(result);
        return result.toString();
    }

    public void parseWordPairs() {
        if (!pairs.isEmpty()) pairs.clear();

        Resource resource = new ClassPathResource("static/Austauschliste.txt");

        try (Scanner scanner = new Scanner(resource.getInputStream())) {
            while ((scanner.hasNextLine())) {
                String line = scanner.nextLine().trim();

                if (line.isEmpty()) {
                    continue;
                }

                String[] pair = line.split("; ", 2);

                if (pair.length != 2) {
                    continue;
                }

                pairs.put(pair[0].trim(), pair[1].trim());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
