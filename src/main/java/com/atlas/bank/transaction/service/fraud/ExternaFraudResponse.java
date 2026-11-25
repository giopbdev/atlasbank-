package com.atlas.bank.transaction.service.fraud;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ExternaFraudResponse {

    private String riskLevel; // LOW, MEDIUM, HIGH
    private double score;     // 0.0 a 1.0
    private String recomendation; // ALLOW, REVIEW, BLOCK
}
