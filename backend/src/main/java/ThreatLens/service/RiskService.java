package ThreatLens.service;

import ThreatLens.model.RiskScore;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RiskService {

    private final List<RiskScore> riskScores = new ArrayList<>();


    public RiskScore calculateRisk(long incidentId, String severity) {

        int score = 0;

        if (severity.equalsIgnoreCase("CRITICAL")) {
            score = 90;
        }
        else if (severity.equalsIgnoreCase("HIGH")) {
            score = 70;
        }
        else if (severity.equalsIgnoreCase("MEDIUM")) {
            score = 40;
        }
        else {
            score = 20;
        }


        String level;

        if (score >= 80) {
            level = "HIGH";
        }
        else if (score >= 50) {
            level = "MEDIUM";
        }
        else {
            level = "LOW";
        }


        RiskScore riskScore = new RiskScore(
                incidentId,
                score,
                level
        );


        riskScores.add(riskScore);

        return riskScore;
    }


    public List<RiskScore> getAllRiskScores() {

        return riskScores;
    }
}