package com.egen.hsms.common.service;

import com.egen.hsms.common.dto.PackTypeEntryDto;
import com.egen.hsms.common.entity.Dose;
import com.egen.hsms.common.entity.PackTypeEntry;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.repository.PackTypeEntryRepository;
import com.egen.hsms.common.utill.common.ObjectUtils;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class PackTypeEntryService {

    private final PackTypeEntryRepository packTypeEntryRepository;

    @Autowired
    public PackTypeEntryService(PackTypeEntryRepository packTypeEntryRepository) {
        this.packTypeEntryRepository = packTypeEntryRepository;
    }

    public PackTypeEntry saveOrUpdate(PackTypeEntryDto packTypeEntryDto) {
        PackTypeEntry packTypeEntry = null;
        if (Objects.nonNull(packTypeEntryDto.getId())) {
            packTypeEntry = packTypeEntryRepository.findById(packTypeEntryDto.getId())
                                                   .orElseThrow(() -> new NotFoundException("Packtype not found"));
        } else {
            packTypeEntry = new PackTypeEntry();
        }
        packTypeEntry.setPackTypeName(packTypeEntryDto.getPackTypeName());
        packTypeEntry.setSlNo((packTypeEntryDto.getSlNo()));
        packTypeEntry.setPackTypeDescription(packTypeEntryDto.getPackTypeDescription());
        packTypeEntry.setItemTypeUid((packTypeEntryDto.getItemTypeUid()));
        packTypeEntry.setStatus(packTypeEntryDto.getStatus());
        return packTypeEntryRepository.save(packTypeEntry);
    }

//    public PackTypeEntryDto getPackTypeById(Long id){
//
//        Optional<PackTypeEntry> packTypeEntryOptional = packTypeEntryRepository.findById(id);
//
//        if (!packTypeEntryOptional.isPresent()) {
//            throw new NotFoundException(String
//                    .format("Packtype is not found with id %s", id));
//        }
//        return packTypeEntryOptional.map(packTypeEntry -> new ModelMapper().map(packTypeEntry, PackTypeEntryDto.class))
//                             .orElse(new PackTypeEntryDto());
//
//    }

    public List<PackTypeEntryDto> getAllPackTypeWithoutPagination() {
        return packTypeEntryRepository.findAll().stream()
                                      .map(packTypeEntry -> new ModelMapper().map(packTypeEntry, PackTypeEntryDto.class))
                                      .collect(Collectors.toList());
    }

    public Page<PackTypeEntry> getAllPackTypeWithPagination(Integer page, Integer size) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("id").descending());
        Page<PackTypeEntry> packTypePage = packTypeEntryRepository.findAll(pageRequest);
        return packTypePage;
    }


    public void deletePackType(Long id) {
        PackTypeEntry packTypeEntry = packTypeEntryRepository.findById(id).get();
        packTypeEntryRepository.delete(packTypeEntry);
    }


}
