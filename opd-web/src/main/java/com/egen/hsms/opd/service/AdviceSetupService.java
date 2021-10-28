package com.egen.hsms.opd.service;

import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.utill.common.ObjectUtils;
import com.egen.hsms.opd.dto.AdviceSetupDto;
import com.egen.hsms.opd.entity.AdviceSetup;
import com.egen.hsms.opd.repository.AdviceSetupRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AdviceSetupService {

    private final AdviceSetupRepository adviceSetupRepository;

    @Autowired
    public AdviceSetupService(AdviceSetupRepository adviceSetupRepository) {
        this.adviceSetupRepository = adviceSetupRepository;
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

}
