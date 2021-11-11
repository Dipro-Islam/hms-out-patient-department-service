package com.egen.hsms.opd.service;

import com.egen.hsms.common.entity.Department;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.repository.DepartmentRepository;
import com.egen.hsms.common.utill.common.ObjectUtils;
import com.egen.hsms.opd.dto.AdviceGroupDto;
import com.egen.hsms.opd.entity.AdviceGroup;
import com.egen.hsms.opd.entity.QAdviceGroup;
import com.egen.hsms.opd.repository.AdviceGroupRepository;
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
public class AdviceGroupService {

    private final AdviceGroupRepository adviceGroupRepository;
    private final EntityManager entityManager;
    private final DepartmentRepository departmentRepository;

    @Autowired
    public AdviceGroupService(EntityManager entityManager, AdviceGroupRepository adviceGroupRepository,
                              DepartmentRepository departmentRepository) {
        this.adviceGroupRepository = adviceGroupRepository;
        this.entityManager = entityManager;
        this.departmentRepository = departmentRepository;
    }

    public AdviceGroup saveAdviceGroup(AdviceGroupDto adviceGroupDto) {
        AdviceGroup adviceGroup = new ModelMapper().map(adviceGroupDto, AdviceGroup.class);
        adviceGroup.setStatus(1);
        departmentRepository.findById(adviceGroupDto.getDepartment().getId()).
                orElseThrow(() -> new NotFoundException(String
                        .format("Department not found with id[%s]", adviceGroupDto.getDepartment().getId())));
        return adviceGroupRepository.save(adviceGroup);
    }

    public AdviceGroupDto getAdviceGroupById(Long id) {
        Optional<AdviceGroup> adviceGroupOptional = adviceGroupRepository.findById(id);
        if (!adviceGroupOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Advice Group not found with id %s", id));
        }
        return adviceGroupOptional.map(adviceGroup -> new ModelMapper().map(adviceGroup, AdviceGroupDto.class))
                .orElse(new AdviceGroupDto());
    }

    public AdviceGroup updateAdviceGroup(Long id, AdviceGroupDto adviceGroupDto) {
        Optional<AdviceGroup> adviceGroupOptional = adviceGroupRepository.findById(id);
        if (!adviceGroupOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Advice Group not found with id %s", id));
        }
        departmentRepository.findById(adviceGroupDto.getDepartment().getId()).
                orElseThrow(() -> new NotFoundException(String
                        .format("Department not found with id[%s]", adviceGroupDto.getDepartment().getId())));

        return adviceGroupOptional
                .map( adviceGroupUpdate -> {
                    adviceGroupUpdate.setAdviceGroupName(adviceGroupDto.getAdviceGroupName());
                    adviceGroupUpdate.setDepartment(adviceGroupDto.getDepartment());
                    adviceGroupUpdate.setDefaultInd(ObjectUtils
                            .defaultIfNull(adviceGroupDto.getDefaultInd()));
                    adviceGroupUpdate.setStatus(ObjectUtils
                            .requireNonNullElse(adviceGroupDto.getStatus(), 1));
                    return adviceGroupRepository.save(adviceGroupUpdate);
                })
                .orElseThrow(() -> new RuntimeException("No data found"));
    }


    public void deleteAdviceGroup(Long id) {
        Optional<AdviceGroup> adviceGroupOptional = adviceGroupRepository.findById(id);
        if (!adviceGroupOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Advice Group not found with id %s", id));
        }
        adviceGroupRepository.deleteById(id);
    }


    public void changeAdviceGroupStatus(Long id) {
        Optional<AdviceGroup> adviceGroupOptional = adviceGroupRepository.findById(id);
        if (!adviceGroupOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Advice Group not found with id %s", id));
        }
        adviceGroupOptional.ifPresent(adviceGroup -> {
            adviceGroup.setStatus(0);
            adviceGroupRepository.save(adviceGroup);
        });
    }


    public List<AdviceGroupDto> findAllActiveAdviceGroup() {
        return adviceGroupRepository.findAll()
                .stream().filter(adviceGroup -> adviceGroup.getStatus() == 1)
                .map(adviceGroup -> new ModelMapper().map(adviceGroup, AdviceGroupDto.class))
                .collect(Collectors.toList());
    }

    public Page<AdviceGroup> getAllActiveAdviceGroup(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        return adviceGroupRepository.findAll(pageRequest);
    }

    public Page<AdviceGroup> searchAdviceGroupList(Long departmentId, Integer page, Integer size) {
        final QAdviceGroup adviceGroup = QAdviceGroup.adviceGroup;
        BooleanBuilder whereCondition = new BooleanBuilder();

        if (Objects.nonNull(departmentId)) {
            whereCondition.and(adviceGroup.department.id.eq(departmentId));
        }


        Pageable pageable = PageRequest.of(page, size);
        final JPAQuery<AdviceGroup> query = new JPAQuery<>(entityManager);
        query.from(adviceGroup)
                .orderBy(adviceGroup.id.desc())
                .where(whereCondition)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        return new PageImpl<>(query.fetch(), pageable, query.fetchCount());
    }

}
