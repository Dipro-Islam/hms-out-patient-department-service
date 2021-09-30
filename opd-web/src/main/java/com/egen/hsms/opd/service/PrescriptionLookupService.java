package com.egen.hsms.opd.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.utill.common.ObjectUtils;
import com.egen.hsms.opd.dto.PrescriptionLookupDto;
import com.egen.hsms.opd.entity.PrescriptionLookup;
import com.egen.hsms.opd.repository.PrescriptionLookupRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import com.egen.hsms.common.mapper.SimpleConverter;

@Service
public class PrescriptionLookupService {

    private final PrescriptionLookupRepository prescriptionLookupRepository;
    private final SimpleConverter commonMapper;

    @Autowired
    public PrescriptionLookupService(PrescriptionLookupRepository prescriptionLookupRepository,
                         SimpleConverter commonMapper) {
        this.prescriptionLookupRepository = prescriptionLookupRepository;
        this.commonMapper = commonMapper;
    }

    public void saveLookup(PrescriptionLookupDto prescriptionLookupDto) {
        PrescriptionLookup prescriptionLookup = new ModelMapper().map(prescriptionLookupDto, PrescriptionLookup.class);
        prescriptionLookup.setStatus(1);
        prescriptionLookupRepository.save(prescriptionLookup);
    }

    public PrescriptionLookupDto getLookupById(Long id) {
        Optional<PrescriptionLookup> lookupOptional = prescriptionLookupRepository.findById(id);
        if (!lookupOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Prescription Lookup not found with id %s", id));
        }
        return lookupOptional.map(lookup -> new ModelMapper().map(lookup, PrescriptionLookupDto.class))
                .orElse(new PrescriptionLookupDto());
    }

    public void updateLookup(Long id, PrescriptionLookupDto prescriptionLookupDto) {
        Optional<PrescriptionLookup> lookupOptional = prescriptionLookupRepository.findById(id);
        if (!lookupOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Prescription Lookup not found with id %s", id));
        }
        lookupOptional.ifPresent(lookupUpdate -> {
            lookupUpdate.setLookupName(prescriptionLookupDto.getLookupName());
            lookupUpdate.setLookupUid(prescriptionLookupDto.getLookupUid());
            lookupUpdate.setLookupDescription(ObjectUtils
                    .defaultIfNull(prescriptionLookupDto.getLookupDescription()));
            lookupUpdate.setSqlWhereClause(ObjectUtils
                    .defaultIfNull(prescriptionLookupDto.getSqlWhereClause()));
            lookupUpdate.setStatus(ObjectUtils
                    .requireNonNullElse(prescriptionLookupDto.getStatus(), 1));
            prescriptionLookupRepository.save(lookupUpdate);
        });
    }


    public void deleteLookup(Long id) {
        Optional<PrescriptionLookup> lookupOptional = prescriptionLookupRepository.findById(id);
        if (!lookupOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Prescription Lookup not found with id %s", id));
        }
        prescriptionLookupRepository.deleteById(id);
    }


    public void changeLookupStatus(Long id) {
        Optional<PrescriptionLookup> lookupOptional = prescriptionLookupRepository.findById(id);
        if (!lookupOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Prescription Lookup not found with id %s", id));
        }
        lookupOptional.ifPresent(lookup -> {
            lookup.setStatus(0);
            prescriptionLookupRepository.save(lookup);
        });
    }


    public List<PrescriptionLookupDto> findAllActiveLookup() {
        return prescriptionLookupRepository.findAll()
                .stream().filter(lookup -> lookup.getStatus() == 1)
                .map(lookup -> new ModelMapper().map(lookup, PrescriptionLookupDto.class))
                .collect(Collectors.toList());
    }

    public Page<PrescriptionLookup> getAllActiveLookup(int page, int size) {
        PageRequest  pageRequest = PageRequest.of(page, size);
        return prescriptionLookupRepository.findAll(pageRequest);
    }
}
