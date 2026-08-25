package ThreatLens.service;

import ThreatLens.model.DashboardStats;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final LogService logService;
    private final AlertService alertService;
    private final IncidentService incidentService;


    public DashboardService(
            LogService logService,
            AlertService alertService,
            IncidentService incidentService
    ) {

        this.logService = logService;
        this.alertService = alertService;
        this.incidentService = incidentService;
    }


    public DashboardStats getStats() {

        int totalLogs = logService.getAllLogs().size();

        int totalAlerts = alertService.getAllAlerts().size();

        int totalIncidents = incidentService.getAllIncidents().size();


        int criticalAlerts = 0;
        int highAlerts = 0;
        int mediumAlerts = 0;


        for (var alert : alertService.getAllAlerts()) {

            if (alert.getSeverity().equalsIgnoreCase("CRITICAL")) {
                criticalAlerts++;
            }

            else if (alert.getSeverity().equalsIgnoreCase("HIGH")) {
                highAlerts++;
            }

            else if (alert.getSeverity().equalsIgnoreCase("MEDIUM")) {
                mediumAlerts++;
            }
        }


        int openIncidents = 0;
        int closedIncidents = 0;


        for (var incident : incidentService.getAllIncidents()) {

            if (incident.getStatus().equalsIgnoreCase("OPEN")) {
                openIncidents++;
            }

            else if (incident.getStatus().equalsIgnoreCase("CLOSED")) {
                closedIncidents++;
            }
        }


        return new DashboardStats(
                totalLogs,
                totalAlerts,
                totalIncidents,
                criticalAlerts,
                highAlerts,
                mediumAlerts,
                openIncidents,
                closedIncidents
        );
    }
}