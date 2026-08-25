package ThreatLens.controller;

import ThreatLens.model.Incident;
import ThreatLens.service.IncidentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/incidents")
public class IncidentController {

    private final IncidentService incidentService;


    public IncidentController(IncidentService incidentService) {

        this.incidentService = incidentService;
    }


    @GetMapping
    public List<Incident> getIncidents(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String severity
    ) {

        if (status != null) {
            return incidentService.getIncidentsByStatus(status);
        }

        if (severity != null) {
            return incidentService.getIncidentsBySeverity(severity);
        }

        return incidentService.getAllIncidents();
    }


    @GetMapping("/{id}")
    public Incident getIncidentById(@PathVariable long id) {

        return incidentService.getIncidentById(id);
    }


    @PostMapping
    public Incident createIncident(@RequestBody Incident incident) {

        return incidentService.createIncident(incident);
    }
}