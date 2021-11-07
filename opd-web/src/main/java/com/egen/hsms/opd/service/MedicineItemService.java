package com.egen.hsms.opd.service;

import com.egen.hsms.common.entity.Department;
import com.egen.hsms.common.repository.DepartmentRepository;
import com.egen.hsms.opd.dto.MedicineItemDto;
import com.egen.hsms.opd.dto.mapper.PathologyMapper;
import com.egen.hsms.opd.entity.*;
import com.egen.hsms.opd.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;

@Slf4j
@Transactional
@Service
@RequiredArgsConstructor
public class MedicineItemService {
    private final PrescriptionLookupListRepository prescriptionLookupListRepository;
    private final SGCItemTypeRepository sgcItemTypeRepository;
    private final SupplierRepository supplierRepository;
    private final DepartmentRepository departmentRepository;
    private final GenericRepository genericRepository;
    private final PathologyItemRepository pathologyItemRepository;
    private final PathologyMapper pathologyMapper;

    public PathologyItem saveOrUpdateMedicineItem(MedicineItemDto medicineItemDto) throws Exception {
        PrescriptionLookupList packType = null;
        PrescriptionLookupList unitOfMeasurement = null;
        Supplier supplier = null;
        Supplier manufacturer = null;
        Department department = null;
        Generic generic = null;

        PathologyItem pathologyItem = null;
        if (!medicineItemDto.getId().equals("")) {
            pathologyItem = pathologyItemRepository.findById(Long.parseLong(medicineItemDto.getId())).get();
        } else {
            pathologyItem = new PathologyItem();
        }

        SGCItemType sgcItemType = sgcItemTypeRepository.findByItemTypeUid("MED"); // not change this.
        if (!medicineItemDto.getPackType().equals("")) {
            packType = prescriptionLookupListRepository.findById(Long.parseLong(medicineItemDto.getPackType())).get();
        }
        if (!medicineItemDto.getUnitOfMeasurement().equals("")) {
            unitOfMeasurement = prescriptionLookupListRepository.findById(Long.parseLong(medicineItemDto.getUnitOfMeasurement())).get();
        }
        if (!medicineItemDto.getSupplier().equals("")) {
            supplier = supplierRepository.findById(Long.parseLong(medicineItemDto.getSupplier())).get();
        }
        if (!medicineItemDto.getManufacturer().equals("")) {
            manufacturer = supplierRepository.findById(Long.parseLong(medicineItemDto.getManufacturer())).get();
        }
        if (!medicineItemDto.getDepartment().equals("")) {
            department = departmentRepository.findById(Long.parseLong(medicineItemDto.getDepartment())).get();
        }
        if (!medicineItemDto.getGeneric().equals("")) {
            generic = genericRepository.findById(Long.parseLong(medicineItemDto.getGeneric())).get();
        }
        if(medicineItemDto.getItemName().trim().equals("")){
            throw new Exception("Please select the required field");
        }
        pathologyItem.setItemName(medicineItemDto.getItemName());
        pathologyItem.setSgcItemType(sgcItemType);
        pathologyItem.setPackType(packType);
        pathologyItem.setDepartment(department);
        pathologyItem.setSupplier(supplier);
        pathologyItem.setGeneric(generic);
        pathologyItem.setManufacturer(manufacturer);
        pathologyItem.setUnitOfMeasurement(unitOfMeasurement);
        pathologyItem.setSalesPrice(medicineItemDto.getSalesPrice().equals("") ? 0 : Double.parseDouble(medicineItemDto.getSalesPrice()));
        pathologyItem.setReOrderLevel(medicineItemDto.getReOrderLevel().equals("") ? 0 : Double.parseDouble(medicineItemDto.getReOrderLevel()));
        pathologyItem.setForeignInd(medicineItemDto.getForeignInd() ? 0 : 1);
        pathologyItem.setSingleMedicineQtyIndicator(medicineItemDto.getSingleMedicineQtyIndicator() ? 0 : 1);
        pathologyItem.setDemandIndicator(medicineItemDto.getDemandIndicator() ? 0 : 1);
        pathologyItem.setEdsimsFlag(medicineItemDto.getEdsimsFlag() ? 0 : 1);
        pathologyItem.setExpireable(medicineItemDto.getExpireable() ? 0 : 1);
        pathologyItem.setQuantityAdjustExcludeIndicator(medicineItemDto.getQuantityAdjustExcludeIndicator() ? 0 : 1);
        pathologyItem.setStatus(medicineItemDto.getStatus() ? 0 : 1);
        return pathologyItemRepository.save(pathologyItem);
    }

    public Page<MedicineItemDto> getMedicineItemWithPagination(Integer page, Integer size) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("id").descending());
        SGCItemType sgcItemType = sgcItemTypeRepository.findByItemTypeUid("MED"); // not change this.
        Page<PathologyItem> pathologyItemPage = pathologyItemRepository.findBySgcItemType(sgcItemType, pageRequest);
        return pathologyItemPage.map(pathologyMapper::medicineItemDto);
    }
}
