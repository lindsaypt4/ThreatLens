package ThreatLens.model;

public class RiskScore {

    private long incidentId;
    private int score;
    private String riskLevel;

    public RiskScore() {
    }

    public RiskScore(long incidentId, int score, String riskLevel) {
        this.incidentId = incidentId;
        this.score = score;
        this.riskLevel = riskLevel;
    }

    public long getIncidentId() {
        return incidentId;
    }

    public void setIncidentId(long incidentId) {
        this.incidentId = incidentId;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }
}