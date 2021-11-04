package com.egen.hsms.opd.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.egen.hsms.common.entity.LookupList;
import com.egen.hsms.common.entity.QLookupList;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.utill.common.ObjectUtils;
import com.egen.hsms.opd.dto.PrescriptionLookupDto;
import com.egen.hsms.opd.entity.PrescriptionLookup;
import com.egen.hsms.opd.entity.QPrescriptionLookup;
import com.egen.hsms.opd.repository.PrescriptionLookupRepository;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import org.apache.commons.lang3.StringUtils;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;

@Service
public class PrescriptionLookupService {

    private final EntityManager entityManager;
    private final PrescriptionLookupRepository prescriptionLookupRepository;

    @Autowired
    public PrescriptionLookupService(EntityManager entityManager,
                                     PrescriptionLookupRepository prescriptionLookupRepository) {
        this.entityManager = entityManager;
        this.prescriptionLookupRepository = prescriptionLookupRepository;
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

    public Page<PrescriptionLookup> getAllActiveLookup(String searchTerm, int page, int size) {
//        PageRequest  pageRequest = PageRequest.of(page, size);
//        return prescriptionLookupRepository.findAll(pageRequest);

        final QPrescriptionLookup prescriptionLookup = QPrescriptionLookup.prescriptionLookup;
        BooleanBuilder whereCondition = new BooleanBuilder();

        final JPAQuery<PrescriptionLookup> query = new JPAQuery<>(entityManager);
        if (!StringUtils.isEmpty(searchTerm)) {
            whereCondition.or(prescriptionLookup.lookupName.containsIgnoreCase(searchTerm));
            whereCondition.or(prescriptionLookup.lookupUid.containsIgnoreCase(searchTerm));
        }

        Pageable pageable = PageRequest.of(page, size);
        query.from(prescriptionLookup)
                .orderBy(prescriptionLookup.lookupName.asc())
                .where(whereCondition)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        return new PageImpl<>(query.fetch(), pageable, query.fetchCount());
    }
}
