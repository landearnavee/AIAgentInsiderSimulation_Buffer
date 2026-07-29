package com.intelguard.intelguard.service;

import com.intelguard.intelguard.dsa.Trie;
import com.intelguard.intelguard.model.KeywordResult;
import static com.intelguard.intelguard.constants.SecurityConstants.KEYWORD_SCORE;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class KeywordDetector {

    /**
     * Detects suspicious keywords using the Trie.
     */
    public KeywordResult detect(String prompt, Trie trie) {

        prompt = prompt.toLowerCase();

        List<String> matchedWords = new ArrayList<>();

        int score = 0;

        String[] words = prompt.split("\\s+");

        for (String word : words) {

            // remove punctuation
            word = word.replaceAll("[^a-z]", "");

            if (word.isEmpty())
                continue;

            if (trie.search(word)) {

                matchedWords.add(word);

                score += KEYWORD_SCORE;
            }
        }

        return new KeywordResult(score, matchedWords);
    }

}