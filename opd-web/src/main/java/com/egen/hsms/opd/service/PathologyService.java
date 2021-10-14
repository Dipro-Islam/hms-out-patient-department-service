package com.egen.hsms.opd.service;

import com.egen.hsms.opd.dto.PathologyItemDto;
import com.egen.hsms.opd.dto.mapper.PathologyMapper;
import com.egen.hsms.opd.entity.Hospital;
import com.egen.hsms.opd.entity.PathologyItem;
import com.egen.hsms.opd.entity.ReportHeaderEnum;
import com.egen.hsms.opd.repository.PathologyItemRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PathologyService {
    private static final String PATHOLOGY_ITEM_SAVED_SUCCESSFUL = "Pathology item saved successful !";
    private static final Logger logger = LoggerFactory.getLogger(AnalyzerService.class);
    private final PathologyItemRepository pathologyItemRepository;
    private final PathologyMapper pathologyMapper;

    @Autowired
    public PathologyService(PathologyItemRepository pathologyItemRepository, PathologyMapper pathologyMapper) {
        this.pathologyItemRepository = pathologyItemRepository;
        this.pathologyMapper = pathologyMapper;
    }

    public String save(PathologyItemDto pathologyItemDto) {
        PathologyItem pathologyItem = new PathologyItem();
        pathologyItem.setItemName(pathologyItemDto.getItemName());
        pathologyItem.setServiceUnitId(pathologyItemDto.getServiceUnitId());
        pathologyItem.setTestShortName(pathologyItemDto.getTestShortName());
        pathologyItem.setDynamicRateInd(pathologyItemDto.getDynamicRateInd());
        pathologyItem.setNormalDeliveryHour(pathologyItemDto.getNormalDeliveryHour());
        pathologyItem.setUrgentDeliveryHour(pathologyItemDto.getUrgentDeliveryHour());
        pathologyItem.setNumberOfSampleCollection(pathologyItemDto.getNumberOfSampleCollection());
        pathologyItem.setSpecialInstructions(pathologyItemDto.getSpecialInstructions());
        pathologyItem.setNumberOfLabel(pathologyItemDto.getNumberOfLabel());
        pathologyItem.setTestMethod(pathologyItemDto.getTestMethod());
        pathologyItem.setExamByGender(pathologyItemDto.getExamByGender());
        pathologyItem.setMinimumCollectionVolume(pathologyItemDto.getMinimumCollectionVolume());
        pathologyItem.setDefaultAnalyzerId(pathologyItemDto.getDefaultAnalyzerId());
        pathologyItem.setSampleId(pathologyItemDto.getSampleId());
        pathologyItem.setContainerIndicator(pathologyItemDto.getContainerIndicator());
        pathologyItem.setTestTemporaryId(pathologyItemDto.getTestTemporaryId());
        if (pathologyItemDto.getReportHeader() == "" || pathologyItemDto.getReportHeader() == null) {
            pathologyItem.setReportHeader(ReportHeaderEnum.EMPTY);
        } else {
            pathologyItem.setReportHeader(ReportHeaderEnum.valueOf(pathologyItemDto.getReportHeader()));
        }
        pathologyItem.setInterpretation(pathologyItemDto.getInterpretation());
        pathologyItem.setNote(pathologyItemDto.getNote());
        pathologyItem.setPlainText(pathologyItemDto.getPlainText());
        pathologyItemRepository.save(pathologyItem);
        return PATHOLOGY_ITEM_SAVED_SUCCESSFUL;
    }

    public List<PathologyItemDto> getAll() {
        List<PathologyItem> pathologyItemList = pathologyItemRepository.findAll();
        return pathologyItemList.stream().map(pathologyMapper::pathologyItemDto).collect(Collectors.toList());
    }

}
