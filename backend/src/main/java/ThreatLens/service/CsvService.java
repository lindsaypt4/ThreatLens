package ThreatLens.service;

import ThreatLens.model.SecurityLog;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;

@Service
public class CsvService {

    private final LogService logService;
    private final DetectionService detectionService;

    public CsvService(LogService logService, DetectionService detectionService) {
        this.logService = logService;
        this.detectionService = detectionService;
    }

    public void processCsv(MultipartFile file) {

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(file.getInputStream()))) {

            String line;

            // Skip CSV header
            reader.readLine();

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                SecurityLog log = new SecurityLog();

                log.setTimestamp(data[0]);
                log.setSourceIp(data[1]);
                log.setDestinationIp(data[2]);
                log.setUsername(data[3]);
                log.setAction(data[4]);
                log.setStatus(data[5]);

                // Save log and assign ID
                SecurityLog savedLog = logService.addLog(log);

                // Analyze log for threats
                detectionService.analyzeLog(savedLog);
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to process CSV file", e);
        }
    }
}