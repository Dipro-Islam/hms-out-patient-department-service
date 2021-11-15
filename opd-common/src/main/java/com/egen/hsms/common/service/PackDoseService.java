package com.egen.hsms.common.service;

import com.egen.hsms.common.dto.PackDoseDto;
import com.egen.hsms.common.entity.Dose;
import com.egen.hsms.common.entity.PackDose;
import com.egen.hsms.common.entity.PackTypeEntry;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.mapper.PackDoseMapper;
import com.egen.hsms.common.repository.DoseRepository;
import com.egen.hsms.common.repository.PackDoseRepository;
import com.egen.hsms.common.repository.PackTypeEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@Transactional
public class PackDoseService {

    private final PackDoseRepository packDoseRepository;
    private final DoseRepository doseRepository;
    private final PackTypeEntryRepository packTypeEntryRepository;
    private final PackDoseMapper packDoseMapper;

    @Autowired
    public PackDoseService(PackDoseRepository packDoseRepository, DoseRepository doseRepository, PackTypeEntryRepository packTypeEntryRepository, PackDoseMapper packDoseMapper) {
        this.packDoseRepository = packDoseRepository;
        this.doseRepository = doseRepository;
        this.packTypeEntryRepository = packTypeEntryRepository;
        this.packDoseMapper = packDoseMapper;
    }

    public PackDose saveOrUpdate(PackDoseDto packDoseDto) {
        PackDose packDose = null;
        if (Objects.nonNull(packDoseDto.getId())) {
            packDose = packDoseRepository.findById(packDoseDto.getId())
                                         .orElseThrow(() -> new NotFoundException("PackDose not found"));
        } else {
            packDose = new PackDose();
        }
        Dose dose = doseRepository.findById(Long.parseLong(packDoseDto.getDose()))
                                  .orElseThrow(() -> new NotFoundException("Dose id not found"));
        PackTypeEntry packTypeEntry = packTypeEntryRepository.findById(Long.parseLong(packDoseDto.getPackTypeEntry()))
                                                             .orElseThrow(() -> new NotFoundException("Packtype id not found"));

        packDose.setSerialNo(packDoseDto.getSerialNo());
        packDose.setStatus(packDoseDto.getStatus());
        packDose.setDose(dose);
        packDose.setPackTypeEntry(packTypeEntry);
        return packDoseRepository.save(packDose);


    }

    public List<PackDoseDto> getAllPackDoseWithoutPagination() {
        return packDoseRepository.findAll().stream()
                                 .map(packDoseMapper::packDoseDto)
                                 .collect(Collectors.toList());
    }

    public Page<PackDoseDto> getAllPackDoseWithPagination(Integer page, Integer size) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("id").descending());
        Page<PackDose> packdosePage = packDoseRepository.findAll(pageRequest);
        return packdosePage.map(packDoseMapper::packDoseDto);
    }

    public Page<PackDoseDto> getPackDoseByPackTypeId(Long id, Integer page, Integer size) throws Exception {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("id").descending());
        PackTypeEntry packTypeEntry = packTypeEntryRepository.findById(id).get();
        Page<PackDose> packDoseByPackTypeEntry = packDoseRepository.findPackDoseByPackTypeEntry(packTypeEntry, pageRequest);
        return packDoseByPackTypeEntry.map(packDoseMapper::packDoseDto);
    }


}
