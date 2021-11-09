package com.egen.hsms.opd.service;

import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.utill.common.ObjectUtils;
import com.egen.hsms.opd.dto.AdviceSetupDto;
import com.egen.hsms.opd.dto.AdviceSetupSearchDTO;
import com.egen.hsms.opd.entity.AdviceSetup;
import com.egen.hsms.opd.entity.QAdviceSetup;
import com.egen.hsms.opd.repository.AdviceSetupRepository;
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

    @Autowired
    public AdviceSetupService(EntityManager entityManager, AdviceSetupRepository adviceSetupRepository) {
        this.adviceSetupRepository = adviceSetupRepository;
        this.entityManager = entityManager;
    }

    public void saveAdviceSetup(AdviceSetupDto adviceSetupDto) {
        AdviceSetup adviceSetup = new ModelMapper().map(adviceSetupDto, AdviceSetup.class);
        adviceSetup.setStatus(1);
        adviceSetupRepository.save(adviceSetup);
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

    public void updateAdviceSetup(Long id, AdviceSetupDto adviceSetupDto) {
        Optional<AdviceSetup> adviceSetupOptional = adviceSetupRepository.findById(id);
        if (!adviceSetupOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Advice Setup not found with id %s", id));
        }
        adviceSetupOptional.ifPresent(adviceSetupUpdate -> {
            adviceSetupUpdate.setAdviceGroup(adviceSetupDto.getAdviceGroup());
            adviceSetupUpdate.setPrescriptionLookupList(adviceSetupDto.getPrescriptionLookupList());
            adviceSetupUpdate.setServiceUnit(ObjectUtils
                    .defaultIfNull(adviceSetupDto.getServiceUnit()));
            adviceSetupUpdate.setStatus(ObjectUtils
                    .requireNonNullElse(adviceSetupDto.getStatus(), 1));
            adviceSetupRepository.save(adviceSetupUpdate);
        });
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

    public Page<AdviceSetup> searchAdviceSetupList(AdviceSetupSearchDTO adviceSetupSearchDTO) {
        final QAdviceSetup adviceSetup = QAdviceSetup.adviceSetup;
        BooleanBuilder whereCondition = new BooleanBuilder();

        if (Objects.nonNull(adviceSetupSearchDTO.getServiceUnitId())) {
            whereCondition.and(adviceSetup.serviceUnit.id.eq(adviceSetupSearchDTO.getServiceUnitId()));
        }

        if (Objects.nonNull(adviceSetupSearchDTO.getAdviceGroupId())) {
            whereCondition.and(adviceSetup.adviceGroup.id.eq(adviceSetupSearchDTO.getAdviceGroupId()));
        }


        Pageable pageable = PageRequest.of(adviceSetupSearchDTO.getPage(), adviceSetupSearchDTO.getSize());
        final JPAQuery<AdviceSetup> query = new JPAQuery<>(entityManager);
        query.from(adviceSetup)
                .orderBy(adviceSetup.id.desc())
                .where(whereCondition)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        return new PageImpl<>(query.fetch(), pageable, query.fetchCount());
    }

}
