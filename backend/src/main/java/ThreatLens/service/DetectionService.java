package ThreatLens.service;

import ThreatLens.model.Alert;
import ThreatLens.model.SecurityLog;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DetectionService {

    private final AlertService alertService;

    private final List<SecurityLog> analyzedLogs = new ArrayList<>();

    private final List<String> suspiciousIps = List.of(
            "203.0.113.50",
            "198.51.100.25",
            "192.0.2.100"
    );

    public DetectionService(AlertService alertService) {
        this.alertService = alertService;
    }

    private void detectPrivilegeEscalation(SecurityLog log) {

        if (log.getAction().equalsIgnoreCase("ADMIN_ACCESS")
                && log.getStatus().equalsIgnoreCase("SUCCESS")) {

            Alert alert = new Alert();

            alert.setType("Privilege Escalation");
            alert.setSeverity("HIGH");
            alert.setDescription(
                    "Administrative access granted to user: "
                            + log.getUsername()
            );
            alert.setLogId(log.getId());

            alertService.addAlert(alert);
        }
    }

    private void detectSuspiciousIp(SecurityLog log) {

        if (suspiciousIps.contains(log.getSourceIp())) {

            Alert alert = new Alert();

            alert.setType("Suspicious IP");
            alert.setSeverity("HIGH");
            alert.setDescription(
                    "Activity detected from suspicious IP: " + log.getSourceIp()
            );
            alert.setLogId(log.getId());

            alertService.addAlert(alert);
        }
    }

    public void analyzeLog(SecurityLog log) {

        analyzedLogs.add(log);

        detectFailedLogin(log);
        detectBruteForce(log);
        detectSuspiciousIp(log);
        detectPrivilegeEscalation(log);
    }

    private void detectFailedLogin(SecurityLog log) {

        if (log.getStatus().equalsIgnoreCase("FAILED")) {

            Alert alert = new Alert();

            alert.setType("Failed Login Attempt");
            alert.setSeverity("MEDIUM");
            alert.setDescription(
                    "Failed login detected for user: " + log.getUsername()
            );
            alert.setLogId(log.getId());

            alertService.addAlert(alert);
        }
    }

    private void detectBruteForce(SecurityLog log) {

        int failedAttempts = 0;

        for (SecurityLog previousLog : analyzedLogs) {

            if (previousLog.getUsername().equals(log.getUsername())
                    && previousLog.getStatus().equalsIgnoreCase("FAILED")) {

                failedAttempts++;
            }
        }

        if (failedAttempts >= 3) {

            Alert alert = new Alert();

            alert.setType("Brute Force Attack");
            alert.setSeverity("CRITICAL");
            alert.setDescription(
                    "Multiple failed login attempts detected for user: "
                            + log.getUsername()
            );
            alert.setLogId(log.getId());

            alertService.addAlert(alert);
        }
    }
}