package com.egen.hsms.opd.service;

import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.PathologyTestAttributeGroupDto;
import com.egen.hsms.opd.entity.PathologyTestAttributeGroup;
import com.egen.hsms.opd.repository.PathologyTestAttributeGroupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;

@Service
@Transactional
public class PathologyTestAttributeGroupService {
    private static final String DATA_SAVE_SUCCESSFUL = "Data save successful";
    private static final String DATA_UPDATE_SUCCESSFUL = "Data update successful";
    private final PathologyTestAttributeGroupRepository pathologyTestAttributeGroupRepository;
    private final ApiResponseEntityFactory responseFactory;

    @Autowired
    public PathologyTestAttributeGroupService(PathologyTestAttributeGroupRepository pathologyTestAttributeGroupRepository, ApiResponseEntityFactory responseFactory) {
        this.pathologyTestAttributeGroupRepository = pathologyTestAttributeGroupRepository;
        this.responseFactory = responseFactory;
    }

    public PathologyTestAttributeGroup saveOrUpdate(PathologyTestAttributeGroupDto pathologyTestAttributeGroupDto) {
        PathologyTestAttributeGroup pathologyTestAttributeGroup = null;
        if (pathologyTestAttributeGroupDto.getId().equals("")) {
            pathologyTestAttributeGroup = new PathologyTestAttributeGroup();
        } else {
            pathologyTestAttributeGroup = pathologyTestAttributeGroupRepository.findById(Long.parseLong(pathologyTestAttributeGroupDto.getId())).get();
        }
        pathologyTestAttributeGroup.setTestGroupUid(pathologyTestAttributeGroupDto.getTestGroupUid());
        pathologyTestAttributeGroup.setAttriroupSl(!pathologyTestAttributeGroupDto.getAttrGroupSl().equals("") ? Integer.parseInt(pathologyTestAttributeGroupDto.getAttrGroupSl()) : 0);
        pathologyTestAttributeGroup.setAttrgroup(pathologyTestAttributeGroupDto.getAttrGroup());
        if (!pathologyTestAttributeGroupDto.getStatus().equals("")) {
            pathologyTestAttributeGroup.setStatus(new Integer(0));
        } else {
            pathologyTestAttributeGroup.setStatus(new Integer(1));
        }
        return pathologyTestAttributeGroupRepository.save(pathologyTestAttributeGroup);
//        if(pathologyTestAttributeGroupDto.getId().equals("")){
//            return responseFactory.saveResponse(DATA_SAVE_SUCCESSFUL);
//        }else {
//            return responseFactory.updateResponse(DATA_UPDATE_SUCCESSFUL);
//        }
    }

    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(pathologyTestAttributeGroupRepository.findAll());
    }

}
