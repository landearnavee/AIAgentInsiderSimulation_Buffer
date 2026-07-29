package com.intelguard.intelguard.model;

import java.util.List;

public class KeywordResult {

    private int score;
    private List<String> matchedWords;

    public KeywordResult(int score, List<String> matchedWords) {
        this.score = score;
        this.matchedWords = matchedWords;
    }

    public int getScore() {
        return score;
    }

    public List<String> getMatchedWords() {
        return matchedWords;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void setMatchedWords(List<String> matchedWords) {
        this.matchedWords = matchedWords;
    }
}
