package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.*;
import co.egen.somch.opd.entity.PhysicalFinding;

import java.util.Objects;

import static co.egen.somch.opd.service.transform.DynamicGroupDetailRelationTransform.prepareDynamicGroupDetailRelationDto;
import static co.egen.somch.opd.service.transform.DynamicGroupDetailTransform.prepareDynamicGroupDetailDto;
import static co.egen.somch.opd.service.transform.DynamicGroupTransform.prepareDynamicGroupDto;
import static co.egen.somch.opd.service.transform.PrescriptionTransform.preparePrescriptionDto;

public class PhysicalFindingTransform {
  public static PhysicalFindingDto preparePhysicalFindingDto(PhysicalFinding physicalFinding, PhysicalFindingDto.PhysicalFindingDtoBuilder builderDto) {
    return builderDto
        .id(physicalFinding.getId())
        .prescriptionId(physicalFinding.getPrescriptionId())
        .admissionId(physicalFinding.getAdmissionId())
        .dynamicGroupId(physicalFinding.getDynamicGroupId())
        .dynamicGroupName(physicalFinding.getDynamicGroupName())
        .dynamicGroupDetailId(physicalFinding.getDynamicGroupDetailId())
        .dynamicGroupDetailName(physicalFinding.getDynamicGroupDetailName())
        .dynamicGroupDetailRelationId(physicalFinding.getDynamicGroupDetailRelationId())
        .dynamicGroupDetailRelationName(physicalFinding.getDynamicGroupDetailRelationName())
        .serialNo(physicalFinding.getSerialNo())
        .eyeIndicator(physicalFinding.getEyeIndicator())
        .otherValue(physicalFinding.getOtherValue())
        .prescriptionDto(
            Objects.nonNull(physicalFinding.getPrescription()) ?
                preparePrescriptionDto(physicalFinding.getPrescription(), PrescriptionDto.builder()) : null
        )
        .dynamicGroupDto(
            Objects.nonNull(physicalFinding.getDynamicGroup()) ?
                prepareDynamicGroupDto(physicalFinding.getDynamicGroup(), DynamicGroupDto.builder()) : null
        )
        .dynamicGroupDetailDto(
            Objects.nonNull(physicalFinding.getDynamicGroupDetail()) ?
                prepareDynamicGroupDetailDto(physicalFinding.getDynamicGroupDetail(), DynamicGroupDetailDto.builder()) : null
        )
        .dynamicGroupDetailRelationDto(
            Objects.nonNull(physicalFinding.getPrescription()) ?
                prepareDynamicGroupDetailRelationDto(physicalFinding.getDynamicGroupDetailRelation(), DynamicGroupDetailRelationDto.builder()) : null
        )
        .createdDate(physicalFinding.getCreatedDate())
        .lastModifiedDate(physicalFinding.getLastModifiedDate())
        .build();
  }
}
