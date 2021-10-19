package com.egen.hsms.opd.dto.mapper;

import com.egen.hsms.opd.dto.PathologyItemDto;
import com.egen.hsms.opd.entity.PathologyItem;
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
}
