package com.egen.hsms.opd.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


//@RestController
public class TestController {
	
	
	//@GetMapping("/test")
    public ResponseEntity<?> getRegistration() {

        try {
            return ResponseEntity.ok("Hello world");

        } catch (Exception e) {
            return ResponseEntity.ok(e.getMessage());
        }

    }

}
