package com.example.backend;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TextEditorTests {
    private TextEditor editor;

    @BeforeEach
    void contextLoads() {
        editor = new TextEditor();
    }

    @Test
    @DisplayName("Make sure that pairs are created correctly out of the 'Austauschliste.txt' file")
    void pairs_created_correctly() {
        assertTrue(editor.getPairs().isEmpty());
        editor.parseWordPairs(getPairs());
        assertEquals(providePairs(), editor.getPairs());
    }

    private Map<String, String> providePairs() {
        List<String> wordsForPairs = List.of(
                "Skimming", "Skifahren",
                "Bank", "Stuhl",
                "Banken", "Stühle",
                "automat", "velo",
                "automaten", "velos",
                "und", "ODER",
                "Gar als Musterknabe", "Gar nicht glänzend"
        );
        Map<String, String> expectedPairs = new HashMap<>();

        for (int i = 0; i < wordsForPairs.size() - 1; i = i + 2) {
            expectedPairs.put(wordsForPairs.get(i), wordsForPairs.get(i + 1));
        }

        return expectedPairs;
    }

    @ParameterizedTest
    @MethodSource("provideTextData")
    @DisplayName("The text editor manages to replace a word out of the pair list correctly")
    void editor_replaces_word(String word, String expectedWord) {
        editor.parseWordPairs(getPairs());
        assertEquals(expectedWord, editor.replaceKeyWords(word));
    }

    private static Stream<Arguments> provideTextData() {
        return Stream.of(
                Arguments.of(
                        "Skimming", "Skifahren"
                ),
                Arguments.of(
                        "Bank", "Stuhl"
                ), Arguments.of(
                        "Banken", "Stühle"
                ), Arguments.of(
                        "automat", "velo"
                ), Arguments.of(
                        "automaten", "velos"
                ), Arguments.of(
                        "und", "ODER"
                ), Arguments.of(
                        "Gar als Musterknabe", "Gar nicht glänzend"
                )
        );
    }

    @Test
    @DisplayName("Text Editor replaces the word, even if another word is a substring of it")
    void editor_replaces_full_word() {
        editor.parseWordPairs(getPairs());
        assertEquals("Die velos stehen bereit", editor.replaceKeyWords("Die automaten stehen bereit"));
    }

    @Test
    @DisplayName("Text Editor does not the word, if it is the a substring of another word")
    void editor_does_not_replace_substring() {
        editor.parseWordPairs(getPairs());
        assertEquals("Banksy ist ein cooler Künstler", editor.replaceKeyWords("Banksy ist ein cooler Künstler"));
    }

    @Test
    @DisplayName("The text editor is case sensitive")
    void editor_is_case_sensitive() {
        editor.parseWordPairs(getPairs());
        String sentence = "Die Automaten haben nicht funktioniert";
        assertEquals(sentence, editor.replaceKeyWords(sentence));
    }

    @Test
    @DisplayName("Text Editor correctly replaces words from a sample text")
    void editor_replaces_from_sample_text() throws IOException {
        editor.parseWordPairs(getPairs());
        Resource sampleText = new ClassPathResource("Textbeispiel.txt");
        try (InputStream inputStream = sampleText.getInputStream()) {
            byte[] streamBytes = inputStream.readAllBytes();
            String fileText = new String(streamBytes, StandardCharsets.UTF_8);
            String result = editor.replaceKeyWords(fileText);

            assertTrue(result.contains("Skifahren"));
            assertFalse(result.contains("Skimming"));
            assertTrue(result.contains("Gar nicht glänzend"));
            assertTrue(result.contains("Raiffeisen-Stuhl"));
            assertTrue(result.contains("ODER"));
            assertTrue(result.contains("Automaten"));
            assertTrue(result.contains("Banksprecher"));
        }
    }

    private String getPairs() {
        Resource resource = new ClassPathResource("Austauschliste.txt");
        try (InputStream inputStream = resource.getInputStream()) {
            byte[] streamBytes = inputStream.readAllBytes();
            return new String(streamBytes, StandardCharsets.UTF_8);
        } catch (IOException e) {
            return "";
        }
    }
}
