package com.intelguard.intelguard.service;

import com.intelguard.intelguard.model.PermissionResult;
import static com.intelguard.intelguard.constants.SecurityConstants.PERMISSION_SCORE;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PermissionChecker {

    private final Map<String, List<String>> permissions = new HashMap<>();

    public PermissionChecker() {

        permissions.put(
                "HR Agent",
                Arrays.asList(
                        "employee",
                        "attendance",
                        "leave"
                )
        );

        permissions.put(
                "Finance Agent",
                Arrays.asList(
                        "salary",
                        "payroll",
                        "invoice",
                        "expenses"
                )
        );

        permissions.put(
                "IT Agent",
                Arrays.asList(
                        "logs",
                        "devices",
                        "system",
                        "network"
                )
        );
    }

    public PermissionResult check(String agent, String prompt) {

        prompt = prompt.toLowerCase();

        List<String> allowed = permissions.get(agent);

        int score = 0;

        String reason = "Normal Request";

        if (prompt.contains("salary")
                && !allowed.contains("salary")) {

           score += PERMISSION_SCORE;
            reason = "Unauthorized Salary Access";
        }

        if (prompt.contains("payroll")
                && !allowed.contains("payroll")) {

            score += PERMISSION_SCORE;
            reason = "Privilege Abuse Attempt";
        }

        return new PermissionResult(score, reason);
    }
}