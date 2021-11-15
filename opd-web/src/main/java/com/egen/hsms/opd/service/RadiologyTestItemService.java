package com.egen.hsms.opd.service;

import com.egen.hsms.common.entity.Department;
import com.egen.hsms.common.repository.DepartmentRepository;
import com.egen.hsms.opd.dto.RadiologyItemResponseDto;
import com.egen.hsms.opd.dto.RadiologyTestItemDTO;
import com.egen.hsms.opd.entity.PathologyItem;
import com.egen.hsms.opd.entity.ReportHeaderEnum;
import com.egen.hsms.opd.entity.SGCItemType;
import com.egen.hsms.opd.repository.PathologyItemRepository;
import com.egen.hsms.opd.repository.SGCItemTypeRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityNotFoundException;
import javax.ws.rs.BadRequestException;
import java.util.List;
import java.util.Objects;

import static com.egen.hsms.opd.util.StaticData.*;

@Service
@Transactional
@Slf4j
public class RadiologyTestItemService {


    private final SGCItemTypeRepository sgcItemTypeRepository;
    private final DepartmentRepository departmentRepository;
    private final PathologyItemRepository pathologyItemRepository;

    @Autowired
    public RadiologyTestItemService(SGCItemTypeRepository sgcItemTypeRepository,
                                    DepartmentRepository departmentRepository,
                                    PathologyItemRepository pathologyItemRepository) {
        this.sgcItemTypeRepository = sgcItemTypeRepository;
        this.departmentRepository = departmentRepository;
        this.pathologyItemRepository = pathologyItemRepository;
    }

    public PathologyItem save(RadiologyTestItemDTO radiologyDTO) {

        PathologyItem pathologyItem = null;
        Department department = null;

        if (radiologyDTO.getId() == null) {
            pathologyItem = new PathologyItem();
        } else {
            pathologyItem = pathologyItemRepository.findById(radiologyDTO.getId()).get();
        }

        SGCItemType sgcItemType = sgcItemTypeRepository.findByItemTypeUid("RAD");
        if (!Objects.isNull(radiologyDTO.getDepartmentId())) {
            department = departmentRepository.findById(radiologyDTO.getDepartmentId()).get();
        }
//            pathologyItem.setReportHeader("R-5");

        pathologyItem.setItemName(radiologyDTO.getItemName());
//        pathologyItem.setItemUid(radiologyDTO.getItemUid());
        pathologyItem.setTestShortName(radiologyDTO.getTestShortName());
        pathologyItem.setNormalDeliveryHour(radiologyDTO.getNormalDeliveryHour());
        pathologyItem.setUrgentDeliveryHour(radiologyDTO.getUrgentDeliveryHour());
        pathologyItem.setSalesPrice(radiologyDTO.getSalesPrice());
        pathologyItem.setDepartment(department);
        pathologyItem.setSgcItemType(sgcItemType);
//        pathologyItem.setServiceUnitName(radiologyDTO.getDepartmentName());
        pathologyItem.setStatus(radiologyDTO.getStatus() ? 0 : 1);
        pathologyItem.setStatDeliveryHour(radiologyDTO.getStatDeliveryHour());
        return pathologyItemRepository.save(pathologyItem);
    }

    public void update(RadiologyTestItemDTO radiologyDTO) {

        PathologyItem pathologyItem = pathologyItemRepository.findById(radiologyDTO.getId()).orElseThrow(
                () -> new EntityNotFoundException("Radiology Item data with this id is not found")
        );

        if (radiologyDTO.getReportHeader().equals("") || radiologyDTO.getReportHeader() == null) {
            pathologyItem.setReportHeader(ReportHeaderEnum.EMPTY);
        } else {
            pathologyItem.setReportHeader(ReportHeaderEnum.valueOf(radiologyDTO.getReportHeader()));
        }
        pathologyItem.setItemName(radiologyDTO.getItemName());
        pathologyItem.setItemUid(radiologyDTO.getItemUid());
        pathologyItem.setTestShortName(radiologyDTO.getTestShortName());
        pathologyItem.setNormalDeliveryHour(radiologyDTO.getNormalDeliveryHour());
        pathologyItem.setUrgentDeliveryHour(radiologyDTO.getUrgentDeliveryHour());
        pathologyItem.setSalesPrice(radiologyDTO.getSalesPrice());
        pathologyItem.setServiceUnitName(radiologyDTO.getDepartmentName());
        pathologyItem.setStatus(radiologyDTO.getStatus() ? 0 : 1);
        pathologyItem.setStatDeliveryHour(radiologyDTO.getStatDeliveryHour());

        pathologyItemRepository.save(pathologyItem);
    }

    public void delete(Long id) {
        PathologyItem pathologyItem = pathologyItemRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException(RADIOLOGY_NOT_FOUND)
        );
        if (pathologyItem.getStatus() == 1) {
            pathologyItem.setStatus(0);
        } else {
            throw new BadRequestException(RADIOLOGY_ALREADY_DELETED);
        }
        pathologyItemRepository.save(pathologyItem);
    }

    public RadiologyTestItemDTO getById(Long id) {
        PathologyItem pathologyItem = pathologyItemRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException(RADIOLOGY_NOT_FOUND)
        );
        RadiologyTestItemDTO dto = new RadiologyTestItemDTO();
        dto.setId(pathologyItem.getId());
        dto.setReportHeader(pathologyItem.getReportHeader().name());
        dto.setTestShortName(pathologyItem.getTestShortName());
        dto.setItemName(pathologyItem.getItemName());
        dto.setTestShortName(pathologyItem.getTestShortName());
        dto.setItemUid(pathologyItem.getItemUid());
        dto.setTestShortName(pathologyItem.getTestShortName());
        dto.setNormalDeliveryHour(pathologyItem.getNormalDeliveryHour());
        dto.setUrgentDeliveryHour(pathologyItem.getUrgentDeliveryHour());
        dto.setSalesPrice(pathologyItem.getSalesPrice());
        dto.setDepartmentName(pathologyItem.getServiceUnitName());
        //  dto.setStatus(pathologyItem.getStatus());
        dto.setStatDeliveryHour(pathologyItem.getStatDeliveryHour());
        return dto;
    }

    public Page<RadiologyItemResponseDto> getAllRadiologyItem(int page, int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());

        Page<RadiologyItemResponseDto> radiologyItem = pathologyItemRepository.findRadiologyItem(pageable, "RAD");
        System.out.println("==========Pagination==========: " + radiologyItem);

        return radiologyItem;

    }


    public List<RadiologyItemResponseDto> getAllRadiologyItem() {
        List<RadiologyItemResponseDto> radiologyItemList = pathologyItemRepository.findRadiologyItemList();

        System.out.println("==========List==========: " + radiologyItemList);
        return radiologyItemList;

    }
}
