package com.egen.hsms.opd.service;

import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.utill.common.ObjectUtils;
import com.egen.hsms.opd.dto.*;
import com.egen.hsms.opd.entity.Bed;
import com.egen.hsms.opd.entity.QBed;
import com.egen.hsms.opd.repository.BedRepository;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import com.sun.javafx.image.impl.General;
import org.apache.commons.lang3.StringUtils;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BedService {

    private final EntityManager entityManager;
    private final BedRepository bedRepository;

    @Autowired
    public BedService(EntityManager entityManager, BedRepository bedRepository) {
        this.entityManager = entityManager;
        this.bedRepository = bedRepository;
    }

    public void saveBed(BedDTO bedDTO) {
        System.out.println("bedDto"+bedDTO);
        Bed bed = new ModelMapper().map(bedDTO, Bed.class);
        System.out.println("bed"+bed);
        bed.setStatus(1);
        bedRepository.save(bed);
    }

    public BedDTO getBedById(Long id) {

        Optional<Bed> bedOptional = bedRepository.findById(id);
        if (!bedOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Bed not found with id %s", id));
        }
        return bedOptional.map(bed -> new ModelMapper().map(bed, BedDTO.class))
                .orElse(new BedDTO());
    }

    public void updateBed(Long id, BedDTO bedDTO) {
        Optional<Bed> bedOptional = bedRepository.findById(id);
        if (!bedOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Bed not found with id %s", id));
        }
        bedOptional.ifPresent(bedUpdate -> {
            bedUpdate.setBedUid(bedDTO.getBedUid());
            bedUpdate.setBedName(bedDTO.getBedName());
            bedUpdate.setWard(ObjectUtils
                    .defaultIfNull(bedDTO.getWard()));
            bedUpdate.setDepartment(ObjectUtils
                    .defaultIfNull(bedDTO.getDepartment()));
            bedUpdate.setBedStatus(BedStatus.AVAILABLE.getValue());
            bedUpdate.setBedCategory(BedCategory.GENERAL.getValue());
            bedUpdate.setSelectedDateTime(ObjectUtils
                    .defaultIfNull(bedDTO.getSelectedDateTime()));
            bedUpdate.setRemarks(ObjectUtils
                    .defaultIfNull(bedDTO.getRemarks()));
            bedUpdate.setStatus(ObjectUtils
                    .requireNonNullElse(bedDTO.getStatus(), 1));
            bedRepository.save(bedUpdate);
        });
    }

    public void deleteBed(Long id) {
        Optional<Bed> bedOptional = bedRepository.findById(id);
        if (!bedOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Bed not found with id %s", id));
        }
        bedRepository.deleteById(id);
    }

    public void changeBedStatus(Long id) {
        Optional<Bed> bedOptional = bedRepository.findById(id);
        if (!bedOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Bed not found with id %s", id));
        }
        bedOptional.ifPresent(bed -> {
            bed.setStatus(0);
            bedRepository.save(bed);
        });
    }

    public List<BedDTO> findAllActiveBed() {
        System.out.println("calling");
        return bedRepository.findAll()
                .stream().filter(bed -> bed.getStatus() == 1)
                .map(bed -> new ModelMapper().map(bed, BedDTO.class))
                .collect(Collectors.toList());
    }

    public Page<Bed> getAllActiveBed(String searchTerm, int page, int size) {
//        PageRequest  pageRequest = PageRequest.of(page, size);
//        return bedRepository.findAll(pageRequest);

        final QBed bed = QBed.bed;
        BooleanBuilder whereCondition = new BooleanBuilder();

        final JPAQuery<Bed> query = new JPAQuery<>(entityManager);
        if (!StringUtils.isEmpty(searchTerm)) {
            whereCondition.or(bed.bedName.containsIgnoreCase(searchTerm));
            whereCondition.or(bed.bedUid.containsIgnoreCase(searchTerm));
        }

        Pageable pageable = PageRequest.of(page, size);
        query.from(bed)
                .orderBy(bed.bedName.asc())
                .where(whereCondition)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        return new PageImpl<>(query.fetch(), pageable, query.fetchCount());
    }

    public Page<Bed> searchBedList(BedSearchDTO bedSearchDTO) {
        final QBed bed = QBed.bed;
        BooleanBuilder whereCondition = new BooleanBuilder();

        if (Objects.nonNull(bedSearchDTO.getBedName())) {
            whereCondition.and(bed.bedName.eq(bedSearchDTO.getBedName()));
        }
        if (Objects.nonNull(bedSearchDTO.getWardId())) {
            whereCondition.and(bed.ward.id.eq(bedSearchDTO.getWardId()));
        }
        if (Objects.nonNull(bedSearchDTO.getDepartmentId())) {
            whereCondition.and(bed.department.id.eq(bedSearchDTO.getDepartmentId()));
        }


        Pageable pageable = PageRequest.of(bedSearchDTO.getPage(), bedSearchDTO.getSize());
        final JPAQuery<Bed> query = new JPAQuery<>(entityManager);
        query.from(bed)
                .orderBy(bed.id.desc())
                .where(whereCondition)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        return new PageImpl<>(query.fetch(), pageable, query.fetchCount());
    }

}
