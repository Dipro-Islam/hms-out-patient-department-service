package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.DoctorQueueDisplaySearchDto;
import co.egen.somch.opd.entity.QDoctorQueueDisplay;
import com.querydsl.core.BooleanBuilder;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class DoctorQueueDisplayPredicate {

  static final QDoctorQueueDisplay qDoctorQueueDisplay = QDoctorQueueDisplay.doctorQueueDisplay;

  public static BooleanBuilder makePredicate(DoctorQueueDisplaySearchDto searchDto) {

    BooleanBuilder builder = new BooleanBuilder();

    if (StringUtils.isNotEmpty(searchDto.getId())) {
      builder.and(qDoctorQueueDisplay.id.eq(searchDto.getId()));
    }
    if (StringUtils.isNotEmpty(searchDto.getDoctorId())) {
      builder.and(qDoctorQueueDisplay.doctorId.eq(searchDto.getDoctorId()));
    }
    if (StringUtils.isNotEmpty(searchDto.getDoctorName())) {
      builder.and(qDoctorQueueDisplay.doctorName.containsIgnoreCase(searchDto.getDoctorName()));
    }
    if (StringUtils.isNotEmpty(searchDto.getPatientId())) {
      builder.and(qDoctorQueueDisplay.patientId.eq(searchDto.getPatientId()));
    }
    if (StringUtils.isNotEmpty(searchDto.getPatientName())) {
      builder.and(qDoctorQueueDisplay.patientName.containsIgnoreCase(searchDto.getPatientName()));
    }
    if (StringUtils.isNotEmpty(searchDto.getQueueDisplayId())) {
      builder.and(qDoctorQueueDisplay.queueDisplayId.eq(searchDto.getQueueDisplayId()));
    }
    if (StringUtils.isNotEmpty(searchDto.getDoctorComputerIp())) {
      builder.and(qDoctorQueueDisplay.doctorComputerIp.eq(searchDto.getDoctorComputerIp()));
    }
    if (StringUtils.isNotEmpty(searchDto.getRoomId())) {
      builder.and(qDoctorQueueDisplay.roomId.eq(searchDto.getRoomId()));
    }
    if (StringUtils.isNotEmpty(searchDto.getDevice_ip())) {
      builder.and(qDoctorQueueDisplay.doctorComputerIp.eq(searchDto.getDevice_ip()));
    }
  /*  if (Objects.nonNull(searchDto.getEnabled())) {
      builder.and(qDoctorQueueDisplay.enabled.eq(searchDto.getEnabled()));
    }*/
 /*   if (StringUtils.isNotBlank(searchDto.getMultiSearchProp())) {
      BooleanBuilder booleanBuilder = new BooleanBuilder();
      booleanBuilder.or(qDoctorQueueDisplay.name.containsIgnoreCase(searchDto.getMultiSearchProp()));
      builder.and(booleanBuilder);
    }*/
    return builder;
  }

}
