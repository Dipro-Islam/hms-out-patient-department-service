package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.DoctorRoomLogSearchDto;
import co.egen.somch.opd.entity.QDoctorRoomLog;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang.StringUtils;

import java.util.Objects;

public class DoctorRoomLogPredicateService {
  private static final QDoctorRoomLog doctorRoomLog = QDoctorRoomLog.doctorRoomLog;

  public static Predicate getDoctorRoomLogPredicate(DoctorRoomLogSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getId())) {
      builder.and(doctorRoomLog.id.eq(searchDto.getId()));
    }
    if (!StringUtils.isEmpty(searchDto.getEmployeeId())) {
      builder.and(doctorRoomLog.employeeId.eq(searchDto.getEmployeeId()));
    }
    if (!StringUtils.isEmpty(searchDto.getRoomId())) {
      builder.and(doctorRoomLog.roomId.eq(searchDto.getRoomId()));
    }
    if (!StringUtils.isEmpty(searchDto.getRoomName())) {
      builder.and(doctorRoomLog.roomName.containsIgnoreCase(searchDto.getRoomName()));
    }
    if (!StringUtils.isEmpty(searchDto.getDepartmentId())) {
      builder.and(doctorRoomLog.departmentId.eq(searchDto.getDepartmentId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDepartmentName())) {
      builder.and(doctorRoomLog.departmentName.containsIgnoreCase(searchDto.getDepartmentName()));
    }
    if (Objects.nonNull(searchDto.getInoutStatus())) {
      builder.and(doctorRoomLog.inoutStatus.eq(searchDto.getInoutStatus()));
    }

    builder.and(doctorRoomLog.enabled.eq(true));
    return builder;
  }
}
