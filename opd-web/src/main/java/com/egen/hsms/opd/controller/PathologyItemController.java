package com.egen.hsms.opd.controller;

import com.egen.hsms.opd.service.PathologyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/opd")
public class PathologyItemController {

    @Autowired
    private PathologyService pathologyService;

    @PostMapping("/savePathologyItem")
    public ResponseEntity<?> savePathologyItem() {
        return null;
    }

    @PutMapping("/updatePathologyItem")
    public ResponseEntity<?> updatePathologyItem() {
        return null;
    }

    @GetMapping("/getAllPathologyItem")
    public ResponseEntity<?> getAllPathologyItem() {
        return null;
    }

    @DeleteMapping("/deletePathologyItem")
    public ResponseEntity<?> deletePathologyItem() {
        return null;
    }
}
