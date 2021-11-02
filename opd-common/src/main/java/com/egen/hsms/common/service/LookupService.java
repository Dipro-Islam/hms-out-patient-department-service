package com.egen.hsms.common.service;

import com.egen.hsms.common.dto.LookupDto;
import com.egen.hsms.common.entity.Lookup;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.mapper.SimpleConverter;
import com.egen.hsms.common.repository.LookupRepository;
import com.egen.hsms.common.utill.common.ObjectUtils;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class LookupService {

    private final LookupRepository lookupRepository;
    private final SimpleConverter commonMapper;

    @Autowired
    public LookupService(LookupRepository lookupRepository,
                         SimpleConverter commonMapper) {
        this.lookupRepository = lookupRepository;
        this.commonMapper = commonMapper;
    }

    public void saveLookup(LookupDto lookupDto) {
        Lookup lookup = new ModelMapper().map(lookupDto, Lookup.class);
        lookup.setStatus(1);
        lookupRepository.save(lookup);
    }

    public LookupDto getLookupById(Long id) {
        Optional<Lookup> lookupOptional = lookupRepository.findById(id);
        if (!lookupOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Lookup not found with id %s", id));
        }
        return lookupOptional.map(lookup -> new ModelMapper().map(lookup, LookupDto.class))
                .orElse(new LookupDto());
    }

    public void updateLookup(Long id, LookupDto lookupDto) {
        Optional<Lookup> lookupOptional = lookupRepository.findById(id);
        if (!lookupOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Lookup not found with id %s", id));
        }
        lookupOptional.ifPresent(lookupUpdate -> {
            lookupUpdate.setLookupName(lookupDto.getLookupName());
            lookupUpdate.setLookupUid(lookupDto.getLookupUid());
            lookupUpdate.setLookupDescription(ObjectUtils
                    .defaultIfNull(lookupDto.getLookupDescription()));
            lookupUpdate.setSqlWhereClause(ObjectUtils
                    .defaultIfNull(lookupDto.getSqlWhereClause()));
            lookupUpdate.setStatus(ObjectUtils
                    .requireNonNullElse(lookupDto.getStatus(), 1));
            lookupRepository.save(lookupUpdate);
        });
    }


    public void deleteLookup(Long id) {
        Optional<Lookup> lookupOptional = lookupRepository.findById(id);
        if (!lookupOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Lookup not found with id %s", id));
        }
        lookupRepository.deleteById(id);
    }


    public void changeLookupStatus(Long id) {
        Optional<Lookup> lookupOptional = lookupRepository.findById(id);
        if (!lookupOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Lookup not found with id %s", id));
        }
        lookupOptional.ifPresent(lookup -> {
            lookup.setStatus(0);
            lookupRepository.save(lookup);
        });
    }


    public List<LookupDto> findAllActiveLookup() {
        return lookupRepository.findAll()
                .stream().filter(lookup -> lookup.getStatus() == 1)
                .map(lookup -> new ModelMapper().map(lookup, LookupDto.class))
                .collect(Collectors.toList());
    }

    public Page<Lookup> getAllActiveLookup(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        return lookupRepository.findAll(pageRequest);
    }

}
