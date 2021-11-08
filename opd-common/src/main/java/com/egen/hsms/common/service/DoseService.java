package com.egen.hsms.common.service;


import com.egen.hsms.common.dto.DoseDto;
import com.egen.hsms.common.entity.Dose;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.repository.DoseRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class DoseService {
    private final DoseRepository doseRepository;

    @Autowired
    public DoseService(DoseRepository doseRepository) {
        this.doseRepository = doseRepository;
    }

    public Dose saveOrUpdate(DoseDto doseDto) {
        Dose dose = null;
        if (Objects.nonNull(doseDto.getId())) {
            dose = doseRepository.findById(doseDto.getId())
                                 .orElseThrow(() -> new NotFoundException("Dose not found"));
        } else {
            dose = new Dose();
        }

        dose.setDoseName(doseDto.getDoseName());
        dose.setSlNo(doseDto.getSlNo());
        dose.setDoseDescription(doseDto.getDoseDescription());
        dose.setDoseUid(doseDto.getDoseUid());
        dose.setStatus(doseDto.getStatus());

        return doseRepository.save(dose);

    }


//    public DoseDto getDoseById(Long id) {
//
//        Optional<Dose> doseOptional = doseRepository.findById(id);
//
//        if (!doseOptional.isPresent()) {
//            throw new NotFoundException(String
//                    .format("Dose is not found with id %s", id));
//        }
//        return doseOptional.map(dose -> new ModelMapper().map(dose, DoseDto.class))
//                           .orElse(new DoseDto());
//
//    }

    public List<DoseDto> getAllDoseWithoutPagination() {
        return doseRepository.findAll().stream()
                             .map(dose -> new ModelMapper().map(dose, DoseDto.class))
                             .collect(Collectors.toList());
    }

    public Page<Dose> getAllDoseWithPagination(Integer page, Integer size) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("id").descending());
        Page<Dose> dosePage = doseRepository.findAll(pageRequest);
        return dosePage;
    }


    public void deleteDose(Long id) {
        Dose dose = doseRepository.findById(id).get();
        doseRepository.delete(dose);
    }


}
