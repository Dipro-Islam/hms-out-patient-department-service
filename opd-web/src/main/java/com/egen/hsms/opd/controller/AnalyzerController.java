package com.egen.hsms.opd.controller;


import com.egen.hsms.opd.dto.AnalyzerDto;
import com.egen.hsms.opd.service.AnalyzerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/v1/opd")
public class AnalyzerController {

    @Autowired
    private AnalyzerService analyzerService;

    @PostMapping("/saveAnalyzer")
    @PreAuthorize("hasRole('ROLE_MANAGE_REGISTRATION')")
    public ResponseEntity<?> saveAnalyzer(@RequestBody @Valid AnalyzerDto analyzerDto) {
        return analyzerService.saveAnalyzer(analyzerDto);
    }

    @PutMapping("/updateAnalyzer")
    @PreAuthorize("hasRole('ROLE_MANAGE_REGISTRATION')")
    public ResponseEntity<?> updateAnalyzer(@RequestBody @Valid AnalyzerDto analyzerDto) {
        return analyzerService.updateAnalyzer(analyzerDto);
    }

    @GetMapping("/getAllAnalyzer")
    @PreAuthorize("hasRole('ROLE_MANAGE_REGISTRATION')")
    public ResponseEntity<?> getAllAnalyzer(@RequestParam(name = "page", defaultValue = "0") int page,
                                            @RequestParam(name = "size", defaultValue = "10") int size) {
        return analyzerService.getAllAnalyzer(page,size);
    }

    @DeleteMapping("/deleteAnalyzer/{id}")
    @PreAuthorize("hasRole('ROLE_MANAGE_REGISTRATION')")
    public ResponseEntity<?> deleteAnalyzer(@PathVariable("id") String id) {
        return analyzerService.deleteAnalyzer(id);
    }
}
