package com.egen.hsms.opd.service;

import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.repository.DepartmentRepository;
import com.egen.hsms.common.utill.common.ObjectUtils;
import com.egen.hsms.opd.dto.AdviceSetupDto;
import com.egen.hsms.opd.entity.AdviceSetup;
import com.egen.hsms.opd.entity.QAdviceSetup;
import com.egen.hsms.opd.repository.AdviceGroupRepository;
import com.egen.hsms.opd.repository.AdviceSetupRepository;
import com.egen.hsms.opd.repository.PrescriptionLookupListRepository;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AdviceSetupService {

    private final AdviceSetupRepository adviceSetupRepository;
    private final EntityManager entityManager;
    private final AdviceGroupRepository adviceGroupRepository;
    private final PrescriptionLookupListRepository prescriptionLookupListRepository;
    private final DepartmentRepository departmentRepository;

    @Autowired
    public AdviceSetupService(EntityManager entityManager, AdviceSetupRepository adviceSetupRepository,
                              AdviceGroupRepository adviceGroupRepository,
                              PrescriptionLookupListRepository prescriptionLookupListRepository,
                              DepartmentRepository departmentRepository
    ) {
        this.adviceSetupRepository = adviceSetupRepository;
        this.entityManager = entityManager;
        this.prescriptionLookupListRepository = prescriptionLookupListRepository;
        this.adviceGroupRepository = adviceGroupRepository;
        this.departmentRepository = departmentRepository;
    }

    public AdviceSetup saveAdviceSetup(AdviceSetupDto adviceSetupDto) {
        AdviceSetup adviceSetup = new ModelMapper().map(adviceSetupDto, AdviceSetup.class);
        adviceSetup.setStatus(1);
        adviceGroupRepository.findById(adviceSetupDto.getAdviceGroup().getId()).
                orElseThrow(() -> new NotFoundException(String
                .format("Advice Group not found with id[%s]", adviceSetupDto.getAdviceGroup().getId())));
        prescriptionLookupListRepository.findById(adviceSetupDto.getPrescriptionLookupList().getId()).
                orElseThrow(() -> new NotFoundException(String
                        .format("Prescription LookupList not found with id[%s]", adviceSetupDto.getPrescriptionLookupList().getId())));
        departmentRepository.findById(adviceSetupDto.getDepartment().getId()).
                orElseThrow(() -> new NotFoundException(String
                        .format("Department not found with id[%s]", adviceSetupDto.getDepartment().getId())));
        return adviceSetupRepository.save(adviceSetup);

    }

    public AdviceSetupDto getAdviceSetupById(Long id) {
        Optional<AdviceSetup> adviceSetupOptional = adviceSetupRepository.findById(id);
        if (!adviceSetupOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Advice Setup not found with id %s", id));
        }
        return adviceSetupOptional.map(adviceSetup -> new ModelMapper().map(adviceSetup, AdviceSetupDto.class))
                .orElse(new AdviceSetupDto());
    }

    public AdviceSetup updateAdviceSetup(Long id, AdviceSetupDto adviceSetupDto) {
        Optional<AdviceSetup> adviceSetupOptional = adviceSetupRepository.findById(id);
        if (!adviceSetupOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Advice Setup not found with id %s", id));
        }
        adviceGroupRepository.findById(adviceSetupDto.getAdviceGroup().getId()).
                orElseThrow(() -> new NotFoundException(String
                        .format("Advice Group not found with id[%s]", adviceSetupDto.getAdviceGroup().getId())));
        prescriptionLookupListRepository.findById(adviceSetupDto.getPrescriptionLookupList().getId()).
                orElseThrow(() -> new NotFoundException(String
                        .format("Prescription LookupList not found with id[%s]", adviceSetupDto.getPrescriptionLookupList().getId())));
        departmentRepository.findById(adviceSetupDto.getDepartment().getId()).
                orElseThrow(() -> new NotFoundException(String
                        .format("Department not found with id[%s]", adviceSetupDto.getDepartment().getId())));

//        adviceSetupOptional.ifPresent(adviceSetupUpdate -> {
//            adviceSetupUpdate.setAdviceGroup(adviceSetupDto.getAdviceGroup());
//            adviceSetupUpdate.setPrescriptionLookupList(adviceSetupDto.getPrescriptionLookupList());
//            adviceSetupUpdate.setDepartment(ObjectUtils
//                    .defaultIfNull(adviceSetupDto.getDepartment()));
//            adviceSetupUpdate.setStatus(ObjectUtils
//                    .requireNonNullElse(adviceSetupDto.getStatus(), 1));
//            adviceSetupRepository.save(adviceSetupUpdate);
//        });

        return adviceSetupOptional
                .map( adviceSetupUpdate -> {
                    adviceSetupUpdate.setAdviceGroup(adviceSetupDto.getAdviceGroup());
                    adviceSetupUpdate.setPrescriptionLookupList(adviceSetupDto.getPrescriptionLookupList());
                    adviceSetupUpdate.setDepartment(ObjectUtils
                            .defaultIfNull(adviceSetupDto.getDepartment()));
                    adviceSetupUpdate.setStatus(ObjectUtils
                            .requireNonNullElse(adviceSetupDto.getStatus(), 1));
                    return adviceSetupRepository.save(adviceSetupUpdate);
                })
                .orElseThrow(() -> new RuntimeException("No data found"));
    }


    public void deleteAdviceSetup(Long id) {
        Optional<AdviceSetup> adviceSetupOptional = adviceSetupRepository.findById(id);
        if (!adviceSetupOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Advice Setup not found with id %s", id));
        }
        adviceSetupRepository.deleteById(id);
    }


    public void changeAdviceSetupStatus(Long id) {
        Optional<AdviceSetup> adviceSetupOptional = adviceSetupRepository.findById(id);
        if (!adviceSetupOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Advice Setup not found with id %s", id));
        }
        adviceSetupOptional.ifPresent(adviceSetup -> {
            adviceSetup.setStatus(0);
            adviceSetupRepository.save(adviceSetup);
        });
    }


    public List<AdviceSetupDto> findAllActiveAdviceSetup() {
        return adviceSetupRepository.findAll()
                .stream().filter(adviceSetup -> adviceSetup.getStatus() == 1)
                .map(adviceSetup -> new ModelMapper().map(adviceSetup, AdviceSetupDto.class))
                .collect(Collectors.toList());
    }

    public Page<AdviceSetup> getAllActiveAdviceSetup(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        return adviceSetupRepository.findAll(pageRequest);
    }

    public Page<AdviceSetup> searchAdviceSetupList(Long departmentId,Long adviceGroupId, Integer page, Integer size) {
        final QAdviceSetup adviceSetup = QAdviceSetup.adviceSetup;
        BooleanBuilder whereCondition = new BooleanBuilder();

        if (Objects.nonNull(departmentId)) {
            whereCondition.and(adviceSetup.department.id.eq(departmentId));
        }

        if (Objects.nonNull(adviceGroupId)) {
            whereCondition.and(adviceSetup.adviceGroup.id.eq(adviceGroupId));
        }


        Pageable pageable = PageRequest.of(page, size);
        final JPAQuery<AdviceSetup> query = new JPAQuery<>(entityManager);
        query.from(adviceSetup)
                .orderBy(adviceSetup.id.desc())
                .where(whereCondition)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        return new PageImpl<>(query.fetch(), pageable, query.fetchCount());
    }

}
