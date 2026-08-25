package ThreatLens.service;

import ThreatLens.model.Alert;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AlertService {

    private final List<Alert> alerts = new ArrayList<>();

    private final IncidentService incidentService;

    private long nextId = 1;


    public AlertService(IncidentService incidentService) {

        this.incidentService = incidentService;
    }


    public Alert addAlert(Alert alert) {

        alert.setId(nextId++);

        alerts.add(alert);


        if (alert.getSeverity().equalsIgnoreCase("CRITICAL")) {

            incidentService.createIncidentFromAlert(
                    alert.getId(),
                    alert.getType(),
                    alert.getSeverity()
            );
        }


        return alert;
    }


    public List<Alert> getAllAlerts() {

        return alerts;
    }


    public Alert getAlertById(long id) {

        for (Alert alert : alerts) {

            if (alert.getId() == id) {
                return alert;
            }
        }

        return null;
    }


    public List<Alert> getAlertsBySeverity(String severity) {

        List<Alert> results = new ArrayList<>();

        for (Alert alert : alerts) {

            if (alert.getSeverity().equalsIgnoreCase(severity)) {
                results.add(alert);
            }
        }

        return results;
    }


    public List<Alert> getAlertsByType(String type) {

        List<Alert> results = new ArrayList<>();

        for (Alert alert : alerts) {

            if (alert.getType().equalsIgnoreCase(type)) {
                results.add(alert);
            }
        }

        return results;
    }
}