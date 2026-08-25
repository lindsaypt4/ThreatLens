package ThreatLens.model;

public class SecurityLog {

    private long id;
    private String timestamp;
    private String sourceIp;
    private String destinationIp;
    private String username;
    private String action;
    private String status;

    // No-argument constructor
    public SecurityLog() {
    }

    // Constructor with all fields
    public SecurityLog(long id, String timestamp, String sourceIp,
                       String destinationIp, String username,
                       String action, String status) {

        this.id = id;
        this.timestamp = timestamp;
        this.sourceIp = sourceIp;
        this.destinationIp = destinationIp;
        this.username = username;
        this.action = action;
        this.status = status;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String getSourceIp() {
        return sourceIp;
    }

    public void setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
    }

    public String getDestinationIp() {
        return destinationIp;
    }

    public void setDestinationIp(String destinationIp) {
        this.destinationIp = destinationIp;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "SecurityLog{" +
                "id=" + id +
                ", timestamp='" + timestamp + '\'' +
                ", sourceIp='" + sourceIp + '\'' +
                ", destinationIp='" + destinationIp + '\'' +
                ", username='" + username + '\'' +
                ", action='" + action + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}