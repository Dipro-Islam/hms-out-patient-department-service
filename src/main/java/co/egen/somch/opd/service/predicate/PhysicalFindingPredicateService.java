package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PhysicalFindingSearchDto;
import co.egen.somch.opd.entity.QPhysicalFinding;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class PhysicalFindingPredicateService {
  private static final QPhysicalFinding physicalFinding = QPhysicalFinding.physicalFinding;

  public static Predicate getPhysicalFindingPredicate(PhysicalFindingSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getPrescriptionId())) {
      builder.and(physicalFinding.prescriptionId.eq(searchDto.getPrescriptionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAdmissionId())) {
      builder.and(physicalFinding.admissionId.eq(searchDto.getAdmissionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDynamicGroupId())) {
      builder.and(physicalFinding.dynamicGroupId.eq(searchDto.getDynamicGroupId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDynamicGroupName())) {
      builder.and(physicalFinding.dynamicGroupName.containsIgnoreCase(searchDto.getDynamicGroupName()));
    }
    if (!StringUtils.isEmpty(searchDto.getDynamicGroupDetailId())) {
      builder.and(physicalFinding.dynamicGroupDetailId.eq(searchDto.getDynamicGroupDetailId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDynamicGroupDetailName())) {
      builder.and(physicalFinding.dynamicGroupDetailName.containsIgnoreCase(searchDto.getDynamicGroupDetailName()));
    }
    if (!StringUtils.isEmpty(searchDto.getDynamicGroupDetailRelationId())) {
      builder.and(physicalFinding.dynamicGroupDetailRelationId.eq(searchDto.getDynamicGroupDetailRelationId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDynamicGroupDetailRelationName())) {
      builder.and(physicalFinding.dynamicGroupDetailRelationName.containsIgnoreCase(searchDto.getDynamicGroupDetailRelationName()));
    }
    if (!StringUtils.isEmpty(searchDto.getSerialNo())) {
      builder.and(physicalFinding.serialNo.eq(searchDto.getSerialNo()));
    }
    if (!StringUtils.isEmpty(searchDto.getEyeIndicator())) {
      builder.and(physicalFinding.eyeIndicator.containsIgnoreCase(searchDto.getEyeIndicator()));
    }
    if (!StringUtils.isEmpty(searchDto.getOtherValue())) {
      builder.and(physicalFinding.otherValue.containsIgnoreCase(searchDto.getOtherValue()));
    }

    builder.and(physicalFinding.enabled.eq(true));
    return builder;
  }
}
