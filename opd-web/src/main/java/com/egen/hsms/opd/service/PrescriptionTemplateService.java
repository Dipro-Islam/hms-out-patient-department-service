package com.egen.hsms.opd.service;

import com.egen.hsms.opd.entity.PrescriptionTemplate;
import com.egen.hsms.opd.repository.PrescriptionTemplateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

@Service
@Transactional
public class PrescriptionTemplateService {
    private final PrescriptionTemplateRepository prescriptionTemplateRepository;

    @Autowired
    public PrescriptionTemplateService(PrescriptionTemplateRepository prescriptionTemplateRepository) {
        this.prescriptionTemplateRepository = prescriptionTemplateRepository;
    }

    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(prescriptionTemplateRepository.findAll());
    }

}
