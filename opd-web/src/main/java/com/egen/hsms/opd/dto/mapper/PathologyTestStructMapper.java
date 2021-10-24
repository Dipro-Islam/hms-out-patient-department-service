package com.egen.hsms.opd.dto.mapper;

import com.egen.hsms.opd.dto.PathologyTestReferenceValueDto;
import com.egen.hsms.opd.dto.PathologyTestStructDto;
import com.egen.hsms.opd.entity.PathologyTestReferenceValue;
import com.egen.hsms.opd.entity.PathologyTestStruct;
import org.springframework.stereotype.Component;

@Component
public class PathologyTestStructMapper {
    public PathologyTestStructDto pathologyTestStructDto(PathologyTestStruct pathologyTestStruct) {
        PathologyTestStructDto pathologyTestStructDto = new PathologyTestStructDto();
        pathologyTestStructDto.setId(pathologyTestStruct.getId().toString());
        pathologyTestStructDto.setTestStructureUid(pathologyTestStruct.getTestStructureUid());
        pathologyTestStructDto.setSerialNumber(pathologyTestStruct.getSerialNumber().toString());
        pathologyTestStructDto.setAttribute(pathologyTestStruct.getAttribute());
        pathologyTestStructDto.setUnit(pathologyTestStruct.getUnit());
        pathologyTestStructDto.setTestAttrGroupId(pathologyTestStruct.getPathologyTestAttributeGroup().getId().toString());
        pathologyTestStructDto.setPathologyItemId(pathologyTestStruct.getPathologyItem().getId().toString());
        pathologyTestStructDto.setIsGS(pathologyTestStruct.getIsGS());
        pathologyTestStructDto.setIsSF(pathologyTestStruct.getIsSF());
        pathologyTestStructDto.setIsHP(pathologyTestStruct.getIsHP());
        pathologyTestStructDto.setIsGI(pathologyTestStruct.getIsGI());
        return pathologyTestStructDto;
    }

    public PathologyTestReferenceValueDto pathologyTestReferenceValueDto(PathologyTestReferenceValue pathologyTestReferenceValue){
        PathologyTestReferenceValueDto pathologyTestReferenceValueDto = new PathologyTestReferenceValueDto();
        pathologyTestReferenceValueDto.setId(pathologyTestReferenceValue.getId().toString());
        pathologyTestReferenceValueDto.setGender(pathologyTestReferenceValue.getGender());
        pathologyTestReferenceValueDto.setNormalResult(pathologyTestReferenceValue.getNormalResult());
        pathologyTestReferenceValueDto.setLowResult(pathologyTestReferenceValue.getLowResult().toString());
        pathologyTestReferenceValueDto.setHighResult(pathologyTestReferenceValue.getHighResult().toString());
        pathologyTestReferenceValueDto.setLowCriticalResult(pathologyTestReferenceValue.getLowCriticalResult().toString());
        pathologyTestReferenceValueDto.setHighCriticalResult(pathologyTestReferenceValue.getHighCriticalResult().toString());
        pathologyTestReferenceValueDto.setLowAgeDd(pathologyTestReferenceValue.getLowAgeDd().toString());
        pathologyTestReferenceValueDto.setLowAgeMm(pathologyTestReferenceValue.getLowAgeMm().toString());
        pathologyTestReferenceValueDto.setLowAgeYy(pathologyTestReferenceValue.getLowAgeYy().toString());
        return pathologyTestReferenceValueDto;
    }
}
