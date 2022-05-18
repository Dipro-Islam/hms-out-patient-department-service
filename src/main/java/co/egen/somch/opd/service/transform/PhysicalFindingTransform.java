package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.*;
import co.egen.somch.opd.entity.PhysicalFinding;

import java.util.Objects;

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
                PrescriptionTransform.preparePrescriptionDto(physicalFinding.getPrescription(), PrescriptionDto.builder()) : null
        )
        .dynamicGroupDto(
            Objects.nonNull(physicalFinding.getDynamicGroup()) ?
                DynamicGroupTransform.prepareDynamicGroupDto(physicalFinding.getDynamicGroup(), new DynamicGroupDto()) : null
        )
        .dynamicGroupDetailDto(
            Objects.nonNull(physicalFinding.getDynamicGroupDetail()) ?
                DynamicGroupDetailTransform.prepareDynamicGroupDetailDto(physicalFinding.getDynamicGroupDetail(), new DynamicGroupDetailDto()) : null
        )
        .dynamicGroupDetailRelationDto(
            Objects.nonNull(physicalFinding.getPrescription()) ?
                DynamicGroupDetailRelationTransform.prepareDynamicGroupDetailRelationDto(physicalFinding.getDynamicGroupDetailRelation(), new DynamicGroupDetailRelationDto()) : null
        )
        .build();
  }
}
