package com.egen.hsms.common.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import com.egen.hsms.common.dto.ServiceUnitDto;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.utill.common.ObjectUtils;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.egen.hsms.common.entity.ServiceUnit;
import com.egen.hsms.common.repository.ServiceUnitRepository;

@Service
@Transactional
public class ServiceUnitService {

    private static final Logger logger = LoggerFactory.getLogger(ServiceUnitService.class);

    private final ServiceUnitRepository serviceUnitRepository;

    @Autowired
    public ServiceUnitService(ServiceUnitRepository serviceUnitRepository) {
        this.serviceUnitRepository = serviceUnitRepository;
    }

    public void createNewServiceUnit(ServiceUnitDto serviceUnitDto) {
        ServiceUnit serviceUnit = new ModelMapper().map(serviceUnitDto, ServiceUnit.class);
        serviceUnit.setSuUid(UUID.randomUUID().toString());
        serviceUnitRepository.save(serviceUnit);
    }

    public ServiceUnitDto getServiceUnitById(Long id) {

        Optional<ServiceUnit> serviceUnitOptional = serviceUnitRepository.findById(id);

        if(!serviceUnitOptional.isPresent()) {
            throw new NotFoundException(String.format("Service unit not found with id [%s]", id));
        }

        return serviceUnitOptional.map(unit -> new ModelMapper().map(unit, ServiceUnitDto.class))
                .orElse(new ServiceUnitDto());
    }

    public void updateServiceUnit(Long id, ServiceUnitDto serviceUnitDto) {

        Optional<ServiceUnit> serviceUnitOptional = serviceUnitRepository.findById(id);

        if(!serviceUnitOptional.isPresent()) {
            throw new NotFoundException(String.format("Service unit not found with id [%s]", id));
        }

        serviceUnitOptional.ifPresent(suUpdate -> {
            suUpdate.setSuParentId(Optional.ofNullable(serviceUnitDto.getSuParentId()).orElse(null));
            suUpdate.setSuName(serviceUnitDto.getSuName());
            suUpdate.setSuUid(ObjectUtils.defaultIfNull(serviceUnitDto.getSuUid()));
            suUpdate.setReportHeader(Optional.ofNullable(serviceUnitDto.getReportHeader()).orElse(null));
            suUpdate.setSuHod(Optional.ofNullable(serviceUnitDto.getSuHod()).orElse(null));
            suUpdate.setClinicalSuInd(Optional.ofNullable(serviceUnitDto.getClinicalSuInd()).orElse(null));
            suUpdate.setMedStoreInd(Optional.ofNullable(serviceUnitDto.getMedStoreInd()).orElse(null));
            suUpdate.setRadiologyInd(Optional.ofNullable(serviceUnitDto.getRadiologyInd()).orElse(null));
            suUpdate.setPathologyInd(Optional.ofNullable(serviceUnitDto.getPathologyInd()).orElse(null));
            suUpdate.setIpdInd(Optional.ofNullable(serviceUnitDto.getIpdInd()).orElse(null));
            suUpdate.setOtInd(Optional.ofNullable(serviceUnitDto.getOtInd()).orElse(null));
            suUpdate.setDentalInd(Optional.ofNullable(serviceUnitDto.getDentalInd()).orElse(null));
            suUpdate.setEyeInd(Optional.ofNullable(serviceUnitDto.getEyeInd()).orElse(null));
            suUpdate.setInvStoreInd(Optional.ofNullable(serviceUnitDto.getInvStoreInd()).orElse(null));
            suUpdate.setDefaultInd(Optional.ofNullable(serviceUnitDto.getDefaultInd()).orElse(null));
            suUpdate.setCashPointInd(Optional.ofNullable(serviceUnitDto.getCashPointInd()).orElse(null));
            suUpdate.setStatus(ObjectUtils.requireNonNullElse(serviceUnitDto.getStatus(), 1));
            serviceUnitRepository.save(suUpdate);
        });
    }


    public void deleteServiceUnit(Long id) {
        Optional<ServiceUnit> serviceUnitOptional = serviceUnitRepository.findById(id);
        if (!serviceUnitOptional.isPresent()) {
            throw new NotFoundException(String.format("Service unit not found with id [%s]", id));
        }
        serviceUnitRepository.deleteById(id);
    }


    public void changeServiceUnitStatus(Long id) {

        Optional<ServiceUnit> serviceUnitOptional = serviceUnitRepository.findById(id);

        if (!serviceUnitOptional.isPresent()) {
            throw new NotFoundException(String.format("Service unit not found with id [%s]", id));
        }

        serviceUnitOptional.ifPresent(unit-> {
            unit.setStatus(0);
            serviceUnitRepository.save(unit);
        });
    }

    public List<ServiceUnit> findAll() {
        return serviceUnitRepository.findAll();
    }

    public List<ServiceUnitDto> getAllActiveServiceUnit() {
        return serviceUnitRepository.findAll().stream()
                .filter(o-> o.getStatus() == 1)
                .map(unit -> new ModelMapper().map(unit, ServiceUnitDto.class))
                .collect(Collectors.toList());
    }

    public Page<ServiceUnit> getAllActiveServiceUnit(Integer page, Integer size) {
        PageRequest pageRequest = PageRequest.of(page,size, Sort.by("suName"));
        return serviceUnitRepository.findAllByStatus(1, pageRequest);
    }
}
