package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.IpdReferredInfoSearchDto;
import co.egen.somch.opd.entity.QIpdReferredInfo;
import com.querydsl.core.BooleanBuilder;
import org.springframework.util.CollectionUtils;
import org.thymeleaf.util.StringUtils;

import java.util.Objects;

public class IpdReferredInfoPredicate {

  private static final QIpdReferredInfo qIpdReferredInfo = QIpdReferredInfo.ipdReferredInfo;

  public static BooleanBuilder makePredicate(IpdReferredInfoSearchDto searchDto) {

    BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(searchDto.getAdmissionId())) {
      builder.and(qIpdReferredInfo.admissionId.eq(searchDto.getAdmissionId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getReferredDepartmentIdList())) {
      builder.and(qIpdReferredInfo.referredDepartmentId.in(searchDto.getReferredDepartmentIdList()));
    }
    if (!StringUtils.isEmpty(searchDto.getReferredDepartmentId())) {
      builder.and(qIpdReferredInfo.referredDepartmentId.eq(searchDto.getReferredDepartmentId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getDepartmentIdList())) {
      builder.and(qIpdReferredInfo.departmentId.in(searchDto.getDepartmentIdList()));
    }
    if (!StringUtils.isEmpty(searchDto.getDepartmentId())) {
      builder.and(qIpdReferredInfo.departmentId.eq(searchDto.getDepartmentId()));
    }
    if (!StringUtils.isEmpty(searchDto.getWardId())) {
      builder.and(qIpdReferredInfo.wardId.eq(searchDto.getWardId()));
    }
    if (!StringUtils.isEmpty(searchDto.getIpdUnitId())) {
      builder.and(qIpdReferredInfo.ipdUnitId.eq(searchDto.getIpdUnitId()));
    }
    if (Objects.nonNull(searchDto.getFromDate()) && Objects.nonNull(searchDto.getToDate())) {
      builder.and(qIpdReferredInfo.createdDate.between(searchDto.getFromDate(),
        searchDto.getToDate()));
    }
    return builder;
  }

}
