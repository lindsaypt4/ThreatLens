package ThreatLens.controller;

import ThreatLens.model.SecurityLog;
import ThreatLens.service.LogService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/logs")
public class LogController {

    private final LogService logService;

    public LogController(LogService logService) {
        this.logService = logService;
    }

    @PostMapping
    public SecurityLog createLog(@RequestBody SecurityLog log) {
        return logService.addLog(log);
    }

    @GetMapping
    public List<SecurityLog> getLogs(
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String status) {

        if (username != null) {
            return logService.getLogsByUsername(username);
        }

        if (status != null) {
            return logService.getLogsByStatus(status);
        }

        return logService.getAllLogs();
    }

    @GetMapping("/{id}")
    public SecurityLog getLogById(@PathVariable long id) {
        return logService.getLogById(id);
    }
}