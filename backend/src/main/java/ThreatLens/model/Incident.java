package ThreatLens.model;

import java.util.ArrayList;
import java.util.List;

public class Incident {

    private long id;
    private String title;
    private String severity;
    private String status;
    private List<Long> alertIds = new ArrayList<>();

    public Incident() {
    }

    public Incident(long id, String title, String severity, String status, List<Long> alertIds) {
        this.id = id;
        this.title = title;
        this.severity = severity;
        this.status = status;
        this.alertIds = alertIds;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<Long> getAlertIds() {
        return alertIds;
    }

    public void setAlertIds(List<Long> alertIds) {
        this.alertIds = alertIds;
    }
}