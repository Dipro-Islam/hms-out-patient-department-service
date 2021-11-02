package com.egen.hsms.opd.service;

import com.egen.hsms.common.entity.Department;
import com.egen.hsms.common.entity.QDepartment;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.repository.DepartmentRepository;
import com.egen.hsms.opd.dto.PathologyItemDto;
import com.egen.hsms.opd.dto.mapper.PathologyMapper;
import com.egen.hsms.opd.entity.*;
import com.egen.hsms.opd.repository.*;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.transaction.Transactional;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;


@Transactional
@Service
@Slf4j
public class PathologyService {

    private static final String PATHOLOGY_ITEM_DELETE_SUCCESSFUL = "Pathology item deleted successful";
    private static final String ITEM_NAME_IS_REQUIRED = "Item name is required";
    private final PathologyItemRepository pathologyItemRepository;
    private final PathologyMapper pathologyMapper;
    private final ApiResponseEntityFactory responseFactory;
    private final DepartmentRepository departmentRepository;
    private final AnalyzerRepository analyzerRepository;
    private final DMPSampleRepository dmpSampleRepository;
    private final PrescriptionTemplateRepository prescriptionTemplateRepository;
    private final EntityManager entityManager;
    private final SGCItemTypeRepository sgcItemTypeRepository;


    @Autowired
    public PathologyService(PathologyItemRepository pathologyItemRepository, PathologyMapper pathologyMapper,
                            ApiResponseEntityFactory responseFactory, DepartmentRepository departmentRepository,
                            AnalyzerRepository analyzerRepository, DMPSampleRepository dmpSampleRepository,
                            PrescriptionTemplateRepository prescriptionTemplateRepository,
                            EntityManager entityManager, SGCItemTypeRepository sgcItemTypeRepository) {
        this.pathologyItemRepository = pathologyItemRepository;
        this.pathologyMapper = pathologyMapper;
        this.responseFactory = responseFactory;
        this.departmentRepository = departmentRepository;
        this.analyzerRepository = analyzerRepository;
        this.dmpSampleRepository = dmpSampleRepository;
        this.prescriptionTemplateRepository = prescriptionTemplateRepository;
        this.entityManager = entityManager;
        this.sgcItemTypeRepository = sgcItemTypeRepository;
    }

    public PathologyItem save(PathologyItemDto pathologyItemDto) throws Exception {
        PathologyItem pathologyItem = new PathologyItem();
        DMPSample dmpSample = null;
        Department department = null;
        Analyzer analyzer = null;
        PrescriptionTemplate prescriptionTemplate = null;

        SGCItemType sgcItemType = sgcItemTypeRepository.findByItemTypeUid("PATH");

        if (pathologyItemDto.getDmpSample() != null) {
            dmpSample = dmpSampleRepository.findById(pathologyItemDto.getDmpSample()).get();
        }
        if (pathologyItemDto.getDepartment() != null) {
            department = departmentRepository.findById(pathologyItemDto.getDepartment()).get();
        }
        if (pathologyItemDto.getAnalyzer() != null) {
            analyzer = analyzerRepository.findById(pathologyItemDto.getAnalyzer()).get();
        }
        if (pathologyItemDto.getPrescriptionTemplate() != null) {
            prescriptionTemplate = prescriptionTemplateRepository.findById(pathologyItemDto.getPrescriptionTemplate()).get();
        }

        if (pathologyItemDto.getItemName().equals("") || pathologyItemDto.getItemName() == null) {
            throw new Exception(ITEM_NAME_IS_REQUIRED);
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
        pathologyItem.setSgcItemType(sgcItemType);
        pathologyItem.setContainerIndicator(pathologyItemDto.getContainerIndicator());
        pathologyItem.setPrescriptionTemplate(prescriptionTemplate);
        if (pathologyItemDto.getReportHeader().equals("") || pathologyItemDto.getReportHeader() == null) {
            pathologyItem.setReportHeader(ReportHeaderEnum.EMPTY);
        } else {
            pathologyItem.setReportHeader(ReportHeaderEnum.valueOf(pathologyItemDto.getReportHeader()));
        }
        pathologyItem.setInterpretation(pathologyItemDto.getInterpretation());
        pathologyItem.setNote(pathologyItemDto.getNote());
        pathologyItem.setPlainText(pathologyItemDto.getPlainText());
        return pathologyItemRepository.save(pathologyItem);
    }

    public Page<PathologyItemDto> getAll(Integer page, Integer size) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("id").descending());
        SGCItemType sgcItemType = sgcItemTypeRepository.findByItemTypeUid("PATH");
        Page<PathologyItem> pathologyItemPage = pathologyItemRepository.findBySgcItemType(sgcItemType, pageRequest);
        return pathologyItemPage.map(pathologyMapper::pathologyItemDto);
    }

    public PathologyItem update(PathologyItemDto pathologyItemDto) throws Exception {
        DMPSample dmpSample = null;
        Department department = null;
        Analyzer analyzer = null;
        PrescriptionTemplate prescriptionTemplate = null;

        SGCItemType sgcItemType = sgcItemTypeRepository.findByItemTypeUid("PATH");

        if (pathologyItemDto.getDmpSample() != null) {
            dmpSample = dmpSampleRepository.findById(pathologyItemDto.getDmpSample()).get();
        }
        if (pathologyItemDto.getDepartment() != null) {
            department = departmentRepository.findById(pathologyItemDto.getDepartment()).get();
        }
        if (pathologyItemDto.getAnalyzer() != null) {
            analyzer = analyzerRepository.findById(pathologyItemDto.getAnalyzer()).get();
        }
        if (pathologyItemDto.getPrescriptionTemplate() != null && pathologyItemDto.getPrescriptionTemplate() != 0) {
            prescriptionTemplate = prescriptionTemplateRepository.findById(pathologyItemDto.getPrescriptionTemplate()).get();
        }
        // find object and update object
        PathologyItem pathologyItem = pathologyItemRepository.findById(Long.parseLong(pathologyItemDto.getId())).orElseThrow(() -> new NotFoundException("Pathology id not found !"));
        if (pathologyItemDto.getItemName().equals("") || pathologyItemDto.getItemName() == null) {
            throw new Exception(ITEM_NAME_IS_REQUIRED);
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
        pathologyItem.setSgcItemType(sgcItemType);
        pathologyItem.setContainerIndicator(pathologyItemDto.getContainerIndicator());
        pathologyItem.setPrescriptionTemplate(prescriptionTemplate);
        if (pathologyItemDto.getReportHeader() == null) {
            pathologyItem.setReportHeader(ReportHeaderEnum.EMPTY);
        } else {
            pathologyItem.setReportHeader(ReportHeaderEnum.valueOf(pathologyItemDto.getReportHeader()));
        }
        pathologyItem.setInterpretation(pathologyItemDto.getInterpretation());
        pathologyItem.setNote(pathologyItemDto.getNote());
        pathologyItem.setPlainText(pathologyItemDto.getPlainText());
        return pathologyItemRepository.save(pathologyItem);
    }

    public ResponseEntity<?> delete(String id) {
        PathologyItem pathologyItem = pathologyItemRepository.findById(Long.parseLong(id)).orElseThrow(() -> new NotFoundException("Pathology id not found !"));
        pathologyItemRepository.delete(pathologyItem);
        return responseFactory.saveResponse(PATHOLOGY_ITEM_DELETE_SUCCESSFUL);
    }

    public ResponseEntity<?> search(Map<String, String> dMap) {
        QPathologyItem qPathologyItem = QPathologyItem.pathologyItem;
        QDMPSample qdmpSample = QDMPSample.dMPSample;
        QPrescriptionTemplate qPrescriptionTemplate = QPrescriptionTemplate.prescriptionTemplate;
        QDepartment qDepartment = QDepartment.department;

        BooleanBuilder where = new BooleanBuilder();
        if (!Objects.isNull(dMap.get("departmentId"))) {
            Long departmentId = Long.parseLong(dMap.get("departmentId"));
            where.or(qPathologyItem.department.id.eq(departmentId));
        }
        if (!Objects.isNull(dMap.get("templateId"))) {
            Long templateId = Long.parseLong(dMap.get("templateId"));
            where.or(qPathologyItem.prescriptionTemplate.id.eq(templateId));
        }
        if (!Objects.isNull(dMap.get("sampleId"))) {
            Long sampleId = Long.parseLong(dMap.get("sampleId"));
            where.or(qPathologyItem.dmpSample.id.eq(sampleId));
        }
        if (!Objects.isNull(dMap.get("itemName"))) {
            String itemName = dMap.get("itemName");
            where.or(qPathologyItem.itemName.containsIgnoreCase(itemName));
        }
        final JPAQuery<PathologyItem> query = new JPAQuery<PathologyItem>(entityManager);
        query.from(qPathologyItem)
                .leftJoin(qPathologyItem.dmpSample, qdmpSample)
                .leftJoin(qPathologyItem.prescriptionTemplate, qPrescriptionTemplate)
                .leftJoin(qPathologyItem.department, qDepartment)
                .where(where);

        List<PathologyItemDto> pathologyItemDtoList = query.fetch().stream().map(pathologyMapper::pathologyItemDto).collect(Collectors.toList());
        return ResponseEntity.ok(pathologyItemDtoList);
    }
}
