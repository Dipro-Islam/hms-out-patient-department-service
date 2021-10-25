package com.egen.hsms.opd.service;

import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.PathologyTestReferenceValueDto;
import com.egen.hsms.opd.dto.PathologyTestStructDto;
import com.egen.hsms.opd.dto.mapper.PathologyTestStructMapper;
import com.egen.hsms.opd.entity.PathologyItem;
import com.egen.hsms.opd.entity.PathologyTestAttributeGroup;
import com.egen.hsms.opd.entity.PathologyTestReferenceValue;
import com.egen.hsms.opd.entity.PathologyTestStruct;
import com.egen.hsms.opd.repository.PathologyItemRepository;
import com.egen.hsms.opd.repository.PathologyTestAttributeGroupRepository;
import com.egen.hsms.opd.repository.PathologyTestReferenceValueRepository;
import com.egen.hsms.opd.repository.PathologyTestStructRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PathologyTestStructService {
    private static final String PATHOLOGY_TEST_ATTRIBUTE_SAVE_SUCCESSFUL = "Pathology test attribute saved successful";
    private static final String PATHOLOGY_TEST_REFERENCE_SAVE_SUCCESSFUL = "Pathology test reference saved successful";
    private final PathologyTestStructRepository pathologyTestStructRepository;
    private final PathologyItemRepository pathologyItemRepository;
    private final ApiResponseEntityFactory responseFactory;
    private final PathologyTestAttributeGroupRepository pathologyTestAttributeGroupRepository;
    private final PathologyTestStructMapper pathologyTestStructMapper;
    private final PathologyTestReferenceValueRepository pathologyTestReferenceValueRepository;

    @Autowired
    public PathologyTestStructService(PathologyTestStructRepository pathologyTestStructRepository, ApiResponseEntityFactory responseFactory,
                                      PathologyItemRepository pathologyItemRepository, PathologyTestAttributeGroupRepository pathologyTestAttributeGroupRepository
            , PathologyTestStructMapper pathologyTestStructMapper, PathologyTestReferenceValueRepository pathologyTestReferenceValueRepository) {
        this.pathologyTestStructRepository = pathologyTestStructRepository;
        this.responseFactory = responseFactory;
        this.pathologyItemRepository = pathologyItemRepository;
        this.pathologyTestAttributeGroupRepository = pathologyTestAttributeGroupRepository;
        this.pathologyTestStructMapper = pathologyTestStructMapper;
        this.pathologyTestReferenceValueRepository = pathologyTestReferenceValueRepository;
    }

    public ResponseEntity<?> saveTestAttribute(PathologyTestStructDto pathologyTestStructDto) {
        PathologyItem pathologyItem = pathologyItemRepository.findById(Long.parseLong(pathologyTestStructDto.getPathologyItemId())).get();
        PathologyTestAttributeGroup pathologyTestAttributeGroup = pathologyTestAttributeGroupRepository.findById(Long.parseLong(pathologyTestStructDto.getTestAttrGroupId())).get();

        PathologyTestStruct pathologyTestStruct = new PathologyTestStruct();
        pathologyTestStruct.setSerialNumber(!pathologyTestStructDto.getSerialNumber().equals("") ? Integer.parseInt(pathologyTestStructDto.getSerialNumber()) : 0);
        pathologyTestStruct.setAttribute(pathologyTestStructDto.getAttribute());
        pathologyTestStruct.setUnit(pathologyTestStructDto.getUnit());
        pathologyTestStruct.setIsGS(pathologyTestStructDto.getIsGS() == null ? false : pathologyTestStructDto.getIsGS());
        pathologyTestStruct.setIsSF(pathologyTestStructDto.getIsSF() == null ? false : pathologyTestStructDto.getIsSF());
        pathologyTestStruct.setIsHP(pathologyTestStructDto.getIsHP() == null ? false : pathologyTestStructDto.getIsHP());
        pathologyTestStruct.setIsGI(pathologyTestStructDto.getIsGI() == null ? false : pathologyTestStructDto.getIsGI());
        pathologyTestStruct.setPathologyTestAttributeGroup(pathologyTestAttributeGroup);
        pathologyTestStruct.setPathologyItem(pathologyItem);
        pathologyTestStructRepository.save(pathologyTestStruct);
        return responseFactory.saveResponse(PATHOLOGY_TEST_ATTRIBUTE_SAVE_SUCCESSFUL);
    }

    public ResponseEntity<?> savePathologyTestReference(PathologyTestReferenceValueDto pathologyTestReferenceValueDto) {
        PathologyTestStruct pathologyTestStruct = pathologyTestStructRepository.findById(Long.parseLong(pathologyTestReferenceValueDto.getPathologyStructId())).get();
        PathologyTestReferenceValue pathologyTestReferenceValue = new PathologyTestReferenceValue();
        pathologyTestReferenceValue.setGender(pathologyTestReferenceValueDto.getGender());
        pathologyTestReferenceValue.setNormalResult(pathologyTestReferenceValueDto.getNormalResult());
        pathologyTestReferenceValue.setLowResult(pathologyTestReferenceValueDto.getLowResult().equals("") ? 0 : Double.parseDouble(pathologyTestReferenceValueDto.getLowResult()));
        pathologyTestReferenceValue.setHighResult(pathologyTestReferenceValueDto.getHighResult().equals("") ? 0 : Double.parseDouble(pathologyTestReferenceValueDto.getHighResult()));
        pathologyTestReferenceValue.setLowCriticalResult(pathologyTestReferenceValueDto.getLowCriticalResult().equals("") ? 0 : Double.parseDouble(pathologyTestReferenceValueDto.getLowCriticalResult()));
        pathologyTestReferenceValue.setHighCriticalResult(pathologyTestReferenceValueDto.getHighCriticalResult().equals("") ? 0 : Double.parseDouble(pathologyTestReferenceValueDto.getHighCriticalResult()));
        pathologyTestReferenceValue.setLowAgeDd(pathologyTestReferenceValueDto.getLowAgeDd().equals("") ? 0 : Double.parseDouble(pathologyTestReferenceValueDto.getLowAgeDd()));
        pathologyTestReferenceValue.setLowAgeMm(pathologyTestReferenceValueDto.getLowAgeMm().equals("") ? 0 : Double.parseDouble(pathologyTestReferenceValueDto.getLowAgeMm()));
        pathologyTestReferenceValue.setLowAgeYy(pathologyTestReferenceValueDto.getLowAgeYy().equals("") ? 0 : Double.parseDouble(pathologyTestReferenceValueDto.getLowAgeYy()));
        pathologyTestReferenceValue.setPathologyTestStruct(pathologyTestStruct);
        pathologyTestReferenceValueRepository.save(pathologyTestReferenceValue);
        return responseFactory.saveResponse(PATHOLOGY_TEST_REFERENCE_SAVE_SUCCESSFUL);
    }

    public ResponseEntity<?> getAllPathologyTestAttribute(Long pathologyItemId) {
        PathologyItem pathologyItem = pathologyItemRepository.findById(pathologyItemId).get();
        List<PathologyTestStruct> pathologyTestStructList = pathologyTestStructRepository.findByPathologyItem(pathologyItem);
        return ResponseEntity.ok(pathologyTestStructList.stream().map(pathologyTestStructMapper::pathologyTestStructDto).collect(Collectors.toList()));
    }

    public ResponseEntity<?> getAllPathologyReferenceValue(Long pathologyTestStructId) {
        PathologyTestStruct pathologyTestStruct = pathologyTestStructRepository.findById(pathologyTestStructId).get();
        List<PathologyTestReferenceValue> pathologyTestReferenceValueList = pathologyTestReferenceValueRepository.findByPathologyTestStruct(pathologyTestStruct);
        return ResponseEntity.ok(pathologyTestReferenceValueList.stream().map(pathologyTestStructMapper::pathologyTestReferenceValueDto).collect(Collectors.toList()));
    }

    public ResponseEntity<?> deletePathologyReferenceValue(Long pathologyReferenceId){
        PathologyTestReferenceValue pathologyTestReferenceValue = pathologyTestReferenceValueRepository.findById(pathologyReferenceId).get();
        pathologyTestReferenceValueRepository.delete(pathologyTestReferenceValue);
        return  responseFactory.getResponse("Pathology test reference value deleted successful!");
    }
}
