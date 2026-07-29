package com.intelguard.intelguard.model;

public class PermissionResult {

    private int score;
    private String reason;

    public PermissionResult(int score, String reason) {
        this.score = score;
        this.reason = reason;
    }

    public int getScore() {
        return score;
    }

    public String getReason() {
        return reason;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}