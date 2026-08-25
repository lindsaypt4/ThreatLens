package ThreatLens.service;

import ThreatLens.model.SecurityLog;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LogService {

    public List<SecurityLog> getLogsByUsername(String username) {

        List<SecurityLog> results = new ArrayList<>();

        for (SecurityLog log : logs) {

            if (log.getUsername().equalsIgnoreCase(username)) {
                results.add(log);
            }
        }

        return results;
    }

    public List<SecurityLog> getLogsByStatus(String status) {

        List<SecurityLog> results = new ArrayList<>();

        for (SecurityLog log : logs) {

            if (log.getStatus().equalsIgnoreCase(status)) {
                results.add(log);
            }
        }

        return results;
    }

    private final List<SecurityLog> logs = new ArrayList<>();
    private long nextId = 1;

    public SecurityLog addLog(SecurityLog log) {
        log.setId(nextId++);
        logs.add(log);
        return log;
    }

    public List<SecurityLog> getAllLogs() {
        return logs;
    }

    public SecurityLog getLogById(long id) {
        for (SecurityLog log : logs) {
            if (log.getId() == id) {
                return log;
            }
        }
        return null;
    }
}