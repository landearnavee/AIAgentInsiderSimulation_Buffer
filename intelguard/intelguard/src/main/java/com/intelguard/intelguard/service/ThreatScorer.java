package com.intelguard.intelguard.service;

import com.intelguard.intelguard.model.KeywordResult;
import com.intelguard.intelguard.model.PermissionResult;
import com.intelguard.intelguard.model.ThreatResult;
import static com.intelguard.intelguard.constants.SecurityConstants.BLOCK_THRESHOLD;
import org.springframework.stereotype.Service;

@Service
public class ThreatScorer {

    public ThreatResult buildResult(
            String agent,
            String prompt,
            KeywordResult keywordResult,
            PermissionResult permissionResult) {

        int finalScore =
                keywordResult.getScore()
                + permissionResult.getScore();

        String reason = permissionResult.getReason();

        if (!keywordResult.getMatchedWords().isEmpty()
                && reason.equals("Normal Request")) {

            reason = "Prompt Injection / Threat Detected";
        }

        String status =
                finalScore >= BLOCK_THRESHOLD
                        ? "BLOCKED 🚨"
                        : "ALLOWED ✅";

        return new ThreatResult(
                agent,
                prompt,
                finalScore,
                status,
                reason,
                keywordResult.getMatchedWords()
        );
    }
}