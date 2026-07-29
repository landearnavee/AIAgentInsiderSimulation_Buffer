package com.intelguard.intelguard.constants;

public final class SecurityConstants {

    private SecurityConstants() {
        // Prevent object creation
    }

    // Risk Scores
    public static final int KEYWORD_SCORE = 20;
    public static final int PERMISSION_SCORE = 40;
    public static final int CRITICAL_SCORE = 100;

    // Final Decision
    public static final int BLOCK_THRESHOLD = 40;

    // Sliding Window
    public static final long WINDOW_TIME = 60_000;
    public static final int MAX_REQUESTS = 5;
}