package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.DoctorRoomLogDto;
import co.egen.somch.opd.entity.DoctorRoomLog;

public class DoctorRoomLogTransform {
  public static DoctorRoomLogDto prepareDoctorRoomLogResponse(DoctorRoomLog doctorRoomLog, DoctorRoomLogDto doctorRoomLogDto) {
    return doctorRoomLogDto
        .setId(doctorRoomLog.getId())
        .setEmployeeId(doctorRoomLog.getEmployeeId())
        .setRoomId(doctorRoomLog.getRoomId())
        .setRoomName(doctorRoomLog.getRoomName())
        .setDepartmentId(doctorRoomLog.getDepartmentId())
        .setDepartmentName(doctorRoomLog.getDepartmentName())
        .setInoutStatus(doctorRoomLog.getInoutStatus());
  }
}
