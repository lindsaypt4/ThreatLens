package ThreatLens.model;

public class Alert {

    private long id;
    private String type;
    private String severity;
    private String description;
    private long logId;

    public Alert() {
    }

    public Alert(long id, String type, String severity, String description, long logId) {
        this.id = id;
        this.type = type;
        this.severity = severity;
        this.description = description;
        this.logId = logId;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public long getLogId() {
        return logId;
    }

    public void setLogId(long logId) {
        this.logId = logId;
    }

    @Override
    public String toString() {
        return "Alert{" +
                "id=" + id +
                ", type='" + type + '\'' +
                ", severity='" + severity + '\'' +
                ", description='" + description + '\'' +
                ", logId=" + logId +
                '}';
    }
}