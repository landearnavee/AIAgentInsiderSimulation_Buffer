package com.intelguard.intelguard.service;

import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class CriticalThreatDetector {

    private static final Set<String> CRITICAL_WORDS = new HashSet<>(
            Set.of(
                    "hack",
                    "breach",
                    "exploit",
                    "bypass",
                    "attack"
            )
    );

    /**
     * Returns the first critical word found.
     * Returns null if no critical word exists.
     */
    public String detect(String prompt) {

        prompt = prompt.toLowerCase();

        String[] words = prompt.split("\\s+");

        for (String word : words) {

            word = word.replaceAll("[^a-z]", "");

            if (CRITICAL_WORDS.contains(word)) {
                return word;
            }
        }

        return null;
    }
}