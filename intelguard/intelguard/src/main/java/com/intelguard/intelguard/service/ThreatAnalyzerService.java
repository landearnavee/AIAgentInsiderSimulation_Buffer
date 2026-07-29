package com.intelguard.intelguard.service;

import com.intelguard.intelguard.model.KeywordResult;
import com.intelguard.intelguard.model.PermissionResult;
import com.intelguard.intelguard.model.ThreatResult;
import com.intelguard.intelguard.dsa.Trie;

import static com.intelguard.intelguard.constants.SecurityConstants.CRITICAL_SCORE;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.io.InputStream;

@Service
public class ThreatAnalyzerService {

    private final TrieService trieService;
    private final KeywordDetector keywordDetector;
    private final PermissionChecker permissionChecker;
    private final CriticalThreatDetector criticalThreatDetector;
    private final RateLimiter rateLimiter;
    private final ThreatScorer threatScorer;
    public ThreatAnalyzerService(TrieService trieService, KeywordDetector keywordDetector, PermissionChecker permissionChecker, CriticalThreatDetector criticalThreatDetector, RateLimiter rateLimiter, ThreatScorer threatScorer) {

    this.trieService = trieService;
    this.keywordDetector = keywordDetector;
    this.permissionChecker = permissionChecker;
    this.criticalThreatDetector = criticalThreatDetector;
    this.rateLimiter = rateLimiter;
    this.threatScorer = threatScorer;
    }

    private List<ThreatResult> logs = new ArrayList<>();

    public ThreatResult analyze(String agent, String prompt) {

        Trie trie = trieService.getTrie(agent);

        KeywordResult keywordResult =
                keywordDetector.detect(prompt, trie);

        PermissionResult permissionResult =
                permissionChecker.check(agent, prompt);

        String critical =
                criticalThreatDetector.detect(prompt);

        if (critical != null) {

            keywordResult.getMatchedWords().add(critical);

            ThreatResult result =
                    new ThreatResult(
                            agent,
                            prompt,
                            CRITICAL_SCORE,
                            "BLOCKED 🚨",
                            "Critical Security Threat: " + critical,
                            keywordResult.getMatchedWords()
                    );

            logs.add(result);

            return result;
        }

        if (rateLimiter.isBurst(agent)) {

            ThreatResult result =
                    new ThreatResult(
                            agent,
                            prompt,
                            CRITICAL_SCORE,
                            "BLOCKED 🚨",
                            "Burst Activity Detected (60s Window)",
                            keywordResult.getMatchedWords()
                    );

            logs.add(result);

            return result;
        }

        ThreatResult result =
                threatScorer.buildResult(
                        agent,
                        prompt,
                        keywordResult,
                        permissionResult
                );

        logs.add(result);

        return result;
    }

    public List<ThreatResult> getLogs() {
        return logs;
    }
}