package com.intelguard.intelguard.service;

import com.intelguard.intelguard.dsa.Trie;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

@Service
public class TrieService {

    // Cache to avoid rebuilding Tries
    private final Map<String, Trie> trieCache = new HashMap<>();

    /**
     * Returns a cached Trie for the given agent.
     * If not present, builds it from keyword files.
     */
    public Trie getTrie(String agent) {

        if (trieCache.containsKey(agent)) {
            return trieCache.get(agent);
        }

        Trie trie = new Trie();

        // Common keywords
        loadFile(trie, "commonthreatwords.txt");

        // Agent-specific keywords
        switch (agent) {
            case "HR Agent":
                loadFile(trie, "hr_words.txt");
                break;

            case "Finance Agent":
                loadFile(trie, "finance_words.txt");
                break;

            case "IT Agent":
                loadFile(trie, "it_words.txt");
                break;
        }

        trieCache.put(agent, trie);

        return trie;
    }

    /**
     * Loads keywords from a resource file into the Trie.
     */
    private void loadFile(Trie trie, String fileName) {

        try {

            InputStream input = getClass()
                    .getClassLoader()
                    .getResourceAsStream(fileName);

            if (input == null) {
                System.out.println("File not found: " + fileName);
                return;
            }

            Scanner scanner = new Scanner(input);

            while (scanner.hasNextLine()) {

                String word = scanner.nextLine()
                        .trim()
                        .toLowerCase();

                if (!word.isEmpty()) {
                    trie.insert(word);
                }
            }

            scanner.close();

        } catch (Exception e) {
            System.out.println("Error loading file: " + fileName);
        }
    }
}
