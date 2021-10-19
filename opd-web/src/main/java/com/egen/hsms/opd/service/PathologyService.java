package com.egen.hsms.opd.service;

import com.egen.hsms.common.entity.Department;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.repository.DepartmentRepository;
import com.egen.hsms.opd.dto.PathologyItemDto;
import com.egen.hsms.opd.dto.mapper.PathologyMapper;
import com.egen.hsms.opd.entity.Analyzer;
import com.egen.hsms.opd.entity.DMPSample;
import com.egen.hsms.opd.entity.PathologyItem;
import com.egen.hsms.opd.entity.ReportHeaderEnum;
import com.egen.hsms.opd.repository.AnalyzerRepository;
import com.egen.hsms.opd.repository.DMPSampleRepository;
import com.egen.hsms.opd.repository.PathologyItemRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PathologyService {
    private static final String PATHOLOGY_ITEM_SAVED_SUCCESSFUL = "Pathology item saved successful!";
    private static final String PATHOLOGY_ITEM_UPDATE_SUCCESSFUL = "Pathology item updated successful!";
    private static final String PATHOLOGY_ITEM_DELETE_SUCCESSFUL = "Pathology item deleted successful";
    private static final Logger logger = LoggerFactory.getLogger(AnalyzerService.class);
    private static final String ITEM_NAME_IS_REQUIRED = "Item name is required";
    private final PathologyItemRepository pathologyItemRepository;
    private final PathologyMapper pathologyMapper;
    private final ApiResponseEntityFactory responseFactory;
    private final DepartmentRepository departmentRepository;
    private final AnalyzerRepository analyzerRepository;
    private final DMPSampleRepository dmpSampleRepository;


    @Autowired
    public PathologyService(PathologyItemRepository pathologyItemRepository, PathologyMapper pathologyMapper,
                            ApiResponseEntityFactory responseFactory, DepartmentRepository departmentRepository,
                            AnalyzerRepository analyzerRepository, DMPSampleRepository dmpSampleRepository) {
        this.pathologyItemRepository = pathologyItemRepository;
        this.pathologyMapper = pathologyMapper;
        this.responseFactory = responseFactory;
        this.departmentRepository = departmentRepository;
        this.analyzerRepository = analyzerRepository;
        this.dmpSampleRepository = dmpSampleRepository;
    }

    public ResponseEntity<?> save(PathologyItemDto pathologyItemDto) {
        DMPSample dmpSample = null;
        Department department = null;
        Analyzer analyzer = null;
        if (pathologyItemDto.getDmpSample() != null) {
            dmpSample = dmpSampleRepository.findById(pathologyItemDto.getDmpSample()).get();
        }
        if (pathologyItemDto.getDepartment() != null) {
            department = departmentRepository.findById(pathologyItemDto.getDepartment()).get();
        }
        if (pathologyItemDto.getAnalyzer() != null) {
            analyzer = analyzerRepository.findById(pathologyItemDto.getAnalyzer()).get();
        }
        // create object
        PathologyItem pathologyItem = new PathologyItem();
        if (pathologyItemDto.getItemName().equals("") || pathologyItemDto.getItemName() == null) {
            return responseFactory.notFound(ITEM_NAME_IS_REQUIRED);
        }
        pathologyItem.setItemName(pathologyItemDto.getItemName());
        pathologyItem.setDepartment(department);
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
        pathologyItem.setAnalyzer(analyzer);
        pathologyItem.setDmpSample(dmpSample);
        pathologyItem.setContainerIndicator(pathologyItemDto.getContainerIndicator());
        pathologyItem.setTestTemporaryId(pathologyItemDto.getTestTemporaryId());
        if (pathologyItemDto.getReportHeader().equals("") || pathologyItemDto.getReportHeader() == null) {
            pathologyItem.setReportHeader(ReportHeaderEnum.EMPTY);
        } else {
            pathologyItem.setReportHeader(ReportHeaderEnum.valueOf(pathologyItemDto.getReportHeader()));
        }
        pathologyItem.setInterpretation(pathologyItemDto.getInterpretation());
        pathologyItem.setNote(pathologyItemDto.getNote());
        pathologyItem.setPlainText(pathologyItemDto.getPlainText());
        pathologyItemRepository.save(pathologyItem);
        return responseFactory.saveResponse(PATHOLOGY_ITEM_SAVED_SUCCESSFUL);
    }

    public List<PathologyItemDto> getAll(Integer page, Integer size) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("id").descending());
        Page<PathologyItem> pathologyItemPage = pathologyItemRepository.findAll(pageRequest);
        List<PathologyItem> pathologyItemList = pathologyItemPage.getContent();
        return pathologyItemList.stream().map(pathologyMapper::pathologyItemDto).collect(Collectors.toList());
    }

    public ResponseEntity<?> update(PathologyItemDto pathologyItemDto) {
        DMPSample dmpSample = null;
        Department department = null;
        Analyzer analyzer = null;
        if (pathologyItemDto.getDmpSample() != null) {
            dmpSample = dmpSampleRepository.findById(pathologyItemDto.getDmpSample()).get();
        }
        if (pathologyItemDto.getDepartment() != null) {
            department = departmentRepository.findById(pathologyItemDto.getDepartment()).get();
        }
        if (pathologyItemDto.getAnalyzer() != null) {
            analyzer = analyzerRepository.findById(pathologyItemDto.getAnalyzer()).get();
        }

        // find object and update object
        PathologyItem pathologyItem = pathologyItemRepository.findById(Long.parseLong(pathologyItemDto.getId())).orElseThrow(() -> new NotFoundException("Pathology id not found !"));
        if (pathologyItemDto.getItemName().equals("") || pathologyItemDto.getItemName() == null) {
            return responseFactory.notFound(ITEM_NAME_IS_REQUIRED);
        }
        pathologyItem.setDepartment(department);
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
        pathologyItem.setAnalyzer(analyzer);
        pathologyItem.setDmpSample(dmpSample);
        pathologyItem.setContainerIndicator(pathologyItemDto.getContainerIndicator());
        pathologyItem.setTestTemporaryId(pathologyItemDto.getTestTemporaryId());
        if (pathologyItemDto.getReportHeader() == null) {
            pathologyItem.setReportHeader(ReportHeaderEnum.EMPTY);
        } else {
            pathologyItem.setReportHeader(ReportHeaderEnum.valueOf(pathologyItemDto.getReportHeader()));
        }
        pathologyItem.setInterpretation(pathologyItemDto.getInterpretation());
        pathologyItem.setNote(pathologyItemDto.getNote());
        pathologyItem.setPlainText(pathologyItemDto.getPlainText());
        pathologyItemRepository.save(pathologyItem);
        return responseFactory.saveResponse(PATHOLOGY_ITEM_UPDATE_SUCCESSFUL);
    }

    public ResponseEntity<?> delete(String id) {
        PathologyItem pathologyItem = pathologyItemRepository.findById(Long.parseLong(id)).orElseThrow(() -> new NotFoundException("Pathology id not found !"));
        pathologyItemRepository.delete(pathologyItem);
        return responseFactory.saveResponse(PATHOLOGY_ITEM_DELETE_SUCCESSFUL);
    }

}
