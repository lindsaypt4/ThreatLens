package ThreatLens.controller;

import ThreatLens.model.DashboardStats;
import ThreatLens.service.DashboardService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {


    private final DashboardService dashboardService;


    public DashboardController(DashboardService dashboardService) {

        this.dashboardService = dashboardService;
    }


    @GetMapping
    public DashboardStats getDashboardStats() {

        return dashboardService.getStats();
    }
}