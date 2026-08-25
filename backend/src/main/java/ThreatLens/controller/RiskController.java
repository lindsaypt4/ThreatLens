package ThreatLens.controller;

import ThreatLens.model.RiskScore;
import ThreatLens.service.RiskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/risk")
public class RiskController {

    private final RiskService riskService;


    public RiskController(RiskService riskService) {

        this.riskService = riskService;
    }


    @GetMapping
    public List<RiskScore> getRiskScores() {

        return riskService.getAllRiskScores();
    }


    @PostMapping("/{incidentId}")
    public RiskScore calculateRisk(
            @PathVariable long incidentId,
            @RequestParam String severity
    ) {

        return riskService.calculateRisk(
                incidentId,
                severity
        );
    }
}