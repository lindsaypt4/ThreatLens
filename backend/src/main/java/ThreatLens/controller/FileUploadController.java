package ThreatLens.controller;

import ThreatLens.service.CsvService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/upload")
public class FileUploadController {

    private final CsvService csvService;

    public FileUploadController(CsvService csvService) {
        this.csvService = csvService;
    }

    @PostMapping
    public ResponseEntity<String> uploadCsv(
            @RequestParam("file") MultipartFile file) {

        csvService.processCsv(file);

        return ResponseEntity.ok("CSV uploaded successfully");
    }
}