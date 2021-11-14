package com.egen.hsms.opd.service;

import com.egen.hsms.opd.dto.DrugDiseaseInteractionDto;
import com.egen.hsms.opd.dto.mapper.DrugDiseaseInteractionMapper;
import com.egen.hsms.opd.entity.DrugDiseaseInteraction;
import com.egen.hsms.opd.repository.DrugDiseaseInteractionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import javax.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class DrugDiseaseInteractionService {

    private final DrugDiseaseInteractionRepository drugDiseaseInteractionRepository;
    private final DrugDiseaseInteractionMapper drugDiseaseInteractionMapper;

    @Autowired
    public DrugDiseaseInteractionService(DrugDiseaseInteractionRepository drugDiseaseInteractionRepository,
                                         DrugDiseaseInteractionMapper drugDiseaseInteractionMapper) {
        this.drugDiseaseInteractionRepository = drugDiseaseInteractionRepository;
        this.drugDiseaseInteractionMapper = drugDiseaseInteractionMapper;
    }

    public void save(DrugDiseaseInteractionDto dto) {
        drugDiseaseInteractionRepository.save(drugDiseaseInteractionMapper.request(dto));
    }


    public void update(DrugDiseaseInteractionDto dto) {

        DrugDiseaseInteraction drugDiseaseInteraction = drugDiseaseInteractionRepository
                .findById(dto.getId()).orElseThrow(
                        () -> new EntityNotFoundException("Drug Disease Interactive with this id is not found")
                );

        drugDiseaseInteraction.setDrugName(dto.getDrugName());
        drugDiseaseInteraction.setDiseaseName(dto.getDiseaseName());
        drugDiseaseInteraction.setInteractionAlertMessage(dto.getInteractionAlertMessage());
        drugDiseaseInteraction.setSeverityInd(dto.getSeverityInd());
        drugDiseaseInteraction.setSeverityText(dto.getSeverityText());

        drugDiseaseInteractionRepository.save(drugDiseaseInteraction);
    }



    public void delete(Long id) {

        DrugDiseaseInteraction drugDiseaseInteraction = drugDiseaseInteractionRepository
                .findById(id).orElseThrow(
                        () -> new EntityNotFoundException("Drug Disease Interactive with this id is not found")
                );

        drugDiseaseInteraction.setStatus(0);
        drugDiseaseInteractionRepository.save(drugDiseaseInteraction);
    }

    public DrugDiseaseInteractionDto getById(Long id) {

        DrugDiseaseInteraction drugDiseaseInteraction = drugDiseaseInteractionRepository
                .findById(id).orElseThrow(
                        () -> new EntityNotFoundException("Drug Disease Interactive with this id is not found")
                );

        return drugDiseaseInteractionMapper.response(drugDiseaseInteraction);
    }

    public List<DrugDiseaseInteractionDto> getAll() {

        List<DrugDiseaseInteraction> drugDiseaseInteraction = drugDiseaseInteractionRepository
                .findAll();
        return drugDiseaseInteraction.stream()
                .map(drugDiseaseInteractionMapper::response).collect(Collectors.toList());
    }

    public Page<DrugDiseaseInteractionDto> getAllWithPagination(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<DrugDiseaseInteraction> drugDiseaseInteraction = drugDiseaseInteractionRepository
                .findAll(pageable);
        return drugDiseaseInteraction
                .map(drugDiseaseInteractionMapper::response);
    }

}
