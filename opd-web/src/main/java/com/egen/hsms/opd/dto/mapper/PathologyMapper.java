package com.egen.hsms.opd.dto.mapper;

import com.egen.hsms.opd.dto.MedicineItemDto;
import com.egen.hsms.opd.dto.PathologyItemDto;
import com.egen.hsms.opd.entity.PathologyItem;
import com.google.inject.internal.cglib.core.$TypeUtils;
import org.springframework.stereotype.Component;

@Component
public class PathologyMapper {
    public PathologyItemDto pathologyItemDto(PathologyItem pathologyItem) {
        PathologyItemDto pathologyItemDto = new PathologyItemDto();
        pathologyItemDto.setId(pathologyItem.getId().toString());
        pathologyItemDto.setItemName(pathologyItem.getItemName());
        pathologyItemDto.setDepartment(pathologyItem.getDepartment() == null ? 0 : pathologyItem.getDepartment().getId());
        pathologyItemDto.setDepartmentName(pathologyItem.getDepartment() == null ? "" : pathologyItem.getDepartment().getSuName());
        pathologyItemDto.setTestShortName(pathologyItem.getTestShortName());
        pathologyItemDto.setDynamicRateInd(pathologyItem.getDynamicRateInd());

        pathologyItemDto.setNormalDeliveryHour(pathologyItem.getNormalDeliveryHour());
        pathologyItemDto.setUrgentDeliveryHour(pathologyItem.getUrgentDeliveryHour());
        pathologyItemDto.setNumberOfSampleCollection(pathologyItem.getNumberOfSampleCollection());
        pathologyItemDto.setSpecialInstructions(pathologyItem.getSpecialInstructions());

        pathologyItemDto.setNumberOfLabel(pathologyItem.getNumberOfLabel());
        pathologyItemDto.setTestMethod(pathologyItem.getTestMethod());
        pathologyItemDto.setExamByGender(pathologyItem.getExamByGender());
        pathologyItemDto.setMinimumCollectionVolume(pathologyItem.getMinimumCollectionVolume());

        pathologyItemDto.setAnalyzer(pathologyItem.getAnalyzer() == null ? 0 : pathologyItem.getAnalyzer().getId());
        pathologyItemDto.setAnalyzerName(pathologyItem.getAnalyzer() == null ? "" : pathologyItem.getAnalyzer().getAnalyzerName());
        pathologyItemDto.setDmpSample(pathologyItem.getDmpSample() == null ? 0 : pathologyItem.getDmpSample().getId());
        pathologyItemDto.setSampleName(pathologyItem.getDmpSample() == null ? "" : pathologyItem.getDmpSample().getSampleName());
        pathologyItemDto.setContainerIndicator(pathologyItem.getContainerIndicator());
        pathologyItemDto.setPrescriptionTemplate(pathologyItem.getPrescriptionTemplate() == null ? 0 : pathologyItem.getPrescriptionTemplate().getId());

        pathologyItemDto.setReportHeader(pathologyItem.getReportHeader().name());
        pathologyItemDto.setInterpretation(pathologyItem.getInterpretation());
        pathologyItemDto.setNote(pathologyItem.getNote());
        pathologyItemDto.setPlainText(pathologyItem.getPlainText());
        return pathologyItemDto;
    }

    public MedicineItemDto medicineItemDto(PathologyItem pathologyItem) {
        MedicineItemDto medicineItemDto = new MedicineItemDto();
        medicineItemDto.setId(pathologyItem.getId().toString());
        medicineItemDto.setPackType(pathologyItem.getPackType() != null ? pathologyItem.getPackType().getId().toString() : "");
        medicineItemDto.setPackTypeName(pathologyItem.getPackType() != null?pathologyItem.getPackType().getLookupListName():"");
        medicineItemDto.setDepartment(pathologyItem.getDepartment() != null ? pathologyItem.getDepartment().getId().toString() : "");
        medicineItemDto.setDepartmentName(pathologyItem.getDepartment() != null ? pathologyItem.getDepartment().getSuName():"");
        medicineItemDto.setSupplier(pathologyItem.getSupplier() != null ? pathologyItem.getSupplier().getId().toString() : "");
        medicineItemDto.setSupplierName(pathologyItem.getSupplier() != null ?pathologyItem.getSupplier().getSupplierName():"");
        medicineItemDto.setItemName(pathologyItem.getItemName());
        medicineItemDto.setGeneric(pathologyItem.getGeneric() != null ? pathologyItem.getGeneric().getId().toString() : "");
        medicineItemDto.setGenericName(pathologyItem.getGeneric() != null ?pathologyItem.getGeneric().getGenericName():"");
        medicineItemDto.setManufacturer(pathologyItem.getManufacturer() != null ? pathologyItem.getManufacturer().getId().toString() : "");
        medicineItemDto.setManufacturerName(pathologyItem.getManufacturer() != null ?pathologyItem.getManufacturer().getSupplierName():"");
        medicineItemDto.setUnitOfMeasurement(pathologyItem.getUnitOfMeasurement() != null ? pathologyItem.getUnitOfMeasurement().getId().toString() : "");
        medicineItemDto.setUnitOfMeasurementName(pathologyItem.getUnitOfMeasurement() != null ?pathologyItem.getUnitOfMeasurement().getLookupListName():"");
        medicineItemDto.setSalesPrice(pathologyItem.getSalesPrice().toString());
        medicineItemDto.setReOrderLevel(pathologyItem.getReOrderLevel().toString());
        medicineItemDto.setForeignInd(pathologyItem.getForeignInd() == 0 ? true : false);
        medicineItemDto.setSingleMedicineQtyIndicator(pathologyItem.getSingleMedicineQtyIndicator() == 0 ? true : false);
        medicineItemDto.setDemandIndicator(pathologyItem.getDemandIndicator() == 0 ? true : false);
        medicineItemDto.setEdsimsFlag(pathologyItem.getEdsimsFlag() == 0 ? true : false);
        medicineItemDto.setExpireable(pathologyItem.getExpireable() == 0 ? true : false);
        medicineItemDto.setQuantityAdjustExcludeIndicator(pathologyItem.getQuantityAdjustExcludeIndicator() == 0 ? true : false);
        medicineItemDto.setStatus(pathologyItem.getStatus() == 0 ? true : false);
        return medicineItemDto;
    }
}
