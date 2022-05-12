package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.*;
import co.egen.somch.opd.entity.PhysicalFinding;

import java.util.Objects;

public class PhysicalFindingTransform {
  public static PhysicalFindingDto preparePhysicalFindingDto(PhysicalFinding physicalFinding, PhysicalFindingDto physicalFindingDto) {
    return physicalFindingDto
        .setId(physicalFinding.getId())
        .setPrescriptionId(physicalFinding.getPrescriptionId())
        .setAdmissionId(physicalFinding.getAdmissionId())
        .setDynamicGroupId(physicalFinding.getDynamicGroupId())
        .setDynamicGroupName(physicalFinding.getDynamicGroupName())
        .setDynamicGroupDetailId(physicalFinding.getDynamicGroupDetailId())
        .setDynamicGroupDetailName(physicalFinding.getDynamicGroupDetailName())
        .setDynamicGroupDetailRelationId(physicalFinding.getDynamicGroupDetailRelationId())
        .setDynamicGroupDetailRelationName(physicalFinding.getDynamicGroupDetailRelationName())
        .setSerialNo(physicalFinding.getSerialNo())
        .setEyeIndicator(physicalFinding.getEyeIndicator())
        .setOtherValue(physicalFinding.getOtherValue())
        .setPrescriptionDto(
            Objects.nonNull(physicalFinding.getPrescription()) ?
                PrescriptionTransform.preparePrescriptionDto(physicalFinding.getPrescription(), new PrescriptionDto()) : null
        )
        .setDynamicGroupDto(
            Objects.nonNull(physicalFinding.getDynamicGroup()) ?
                DynamicGroupTransform.prepareDynamicGroupDto(physicalFinding.getDynamicGroup(), new DynamicGroupDto()) : null
        )
        .setDynamicGroupDetailDto(
            Objects.nonNull(physicalFinding.getDynamicGroupDetail()) ?
                DynamicGroupDetailTransform.prepareDynamicGroupDetailDto(physicalFinding.getDynamicGroupDetail(), new DynamicGroupDetailDto()) : null
        )
        .setDynamicGroupDetailRelationDto(
            Objects.nonNull(physicalFinding.getPrescription()) ?
                DynamicGroupDetailRelationTransform.prepareDynamicGroupDetailRelationDto(physicalFinding.getDynamicGroupDetailRelation(), new DynamicGroupDetailRelationDto()) : null
        );
  }
}
