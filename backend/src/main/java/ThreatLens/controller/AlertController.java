package ThreatLens.controller;

import ThreatLens.model.Alert;
import ThreatLens.service.AlertService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alerts")
public class AlertController {

    private final AlertService alertService;


    public AlertController(AlertService alertService) {
        this.alertService = alertService;
    }


    @GetMapping
    public List<Alert> getAlerts(
            @RequestParam(required = false) String severity,
            @RequestParam(required = false) String type
    ) {

        if (severity != null) {
            return alertService.getAlertsBySeverity(severity);
        }

        if (type != null) {
            return alertService.getAlertsByType(type);
        }

        return alertService.getAllAlerts();
    }


    @GetMapping("/{id}")
    public Alert getAlertById(@PathVariable long id) {

        return alertService.getAlertById(id);
    }
}