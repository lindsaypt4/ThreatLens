package ThreatLens.service;

import ThreatLens.model.Incident;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class IncidentService {

    private final List<Incident> incidents = new ArrayList<>();

    private long nextId = 1;


    public Incident createIncident(Incident incident) {

        incident.setId(nextId++);
        incidents.add(incident);

        return incident;
    }


    public List<Incident> getAllIncidents() {

        return incidents;
    }


    public Incident getIncidentById(long id) {

        for (Incident incident : incidents) {

            if (incident.getId() == id) {
                return incident;
            }
        }

        return null;
    }


    public void createIncidentFromAlert(long alertId, String alertType, String severity) {

        Incident incident = new Incident();

        incident.setTitle(alertType);
        incident.setSeverity(severity);
        incident.setStatus("OPEN");

        List<Long> alertIds = new ArrayList<>();
        alertIds.add(alertId);

        incident.setAlertIds(alertIds);

        createIncident(incident);
    }


    public List<Incident> getIncidentsByStatus(String status) {

        List<Incident> results = new ArrayList<>();

        for (Incident incident : incidents) {

            if (incident.getStatus().equalsIgnoreCase(status)) {
                results.add(incident);
            }
        }

        return results;
    }


    public List<Incident> getIncidentsBySeverity(String severity) {

        List<Incident> results = new ArrayList<>();

        for (Incident incident : incidents) {

            if (incident.getSeverity().equalsIgnoreCase(severity)) {
                results.add(incident);
            }
        }

        return results;
    }
}