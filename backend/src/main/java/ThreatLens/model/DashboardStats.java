package ThreatLens.model;

public class DashboardStats {

    private int totalLogs;
    private int totalAlerts;
    private int totalIncidents;

    private int criticalAlerts;
    private int highAlerts;
    private int mediumAlerts;

    private int openIncidents;
    private int closedIncidents;


    public DashboardStats() {
    }


    public DashboardStats(
            int totalLogs,
            int totalAlerts,
            int totalIncidents,
            int criticalAlerts,
            int highAlerts,
            int mediumAlerts,
            int openIncidents,
            int closedIncidents
    ) {

        this.totalLogs = totalLogs;
        this.totalAlerts = totalAlerts;
        this.totalIncidents = totalIncidents;
        this.criticalAlerts = criticalAlerts;
        this.highAlerts = highAlerts;
        this.mediumAlerts = mediumAlerts;
        this.openIncidents = openIncidents;
        this.closedIncidents = closedIncidents;
    }


    public int getTotalLogs() {
        return totalLogs;
    }

    public void setTotalLogs(int totalLogs) {
        this.totalLogs = totalLogs;
    }


    public int getTotalAlerts() {
        return totalAlerts;
    }

    public void setTotalAlerts(int totalAlerts) {
        this.totalAlerts = totalAlerts;
    }


    public int getTotalIncidents() {
        return totalIncidents;
    }

    public void setTotalIncidents(int totalIncidents) {
        this.totalIncidents = totalIncidents;
    }


    public int getCriticalAlerts() {
        return criticalAlerts;
    }

    public void setCriticalAlerts(int criticalAlerts) {
        this.criticalAlerts = criticalAlerts;
    }


    public int getHighAlerts() {
        return highAlerts;
    }

    public void setHighAlerts(int highAlerts) {
        this.highAlerts = highAlerts;
    }


    public int getMediumAlerts() {
        return mediumAlerts;
    }

    public void setMediumAlerts(int mediumAlerts) {
        this.mediumAlerts = mediumAlerts;
    }


    public int getOpenIncidents() {
        return openIncidents;
    }

    public void setOpenIncidents(int openIncidents) {
        this.openIncidents = openIncidents;
    }


    public int getClosedIncidents() {
        return closedIncidents;
    }

    public void setClosedIncidents(int closedIncidents) {
        this.closedIncidents = closedIncidents;
    }
}