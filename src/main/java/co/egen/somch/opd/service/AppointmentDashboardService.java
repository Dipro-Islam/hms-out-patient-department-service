package co.egen.somch.opd.service;

import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.dto.response.TotalAppointmentDepartmentWiseResponse;
import co.egen.somch.opd.dto.response.TotalAppointmentResponse;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.service.cache.AppointmentDashboardCacheService;
import co.egen.somch.opd.service.query.AppointmentQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.enums.CacheEnum.*;

@Service
@RequiredArgsConstructor
public class AppointmentDashboardService {

  private final AppointmentQueryService appointmentQueryService;
  private final AppointmentDashboardCacheService appointmentDashboardCacheService;

  public TotalAppointmentResponse getTotalAppointment(AppointmentSearchDto searchDto) {
    String hashKey = appointmentDashboardCacheService.createHashKey(searchDto, OPD_DASHBOARD_TOTAL_APPOINTMENT);
    if(appointmentDashboardCacheService.isRedisConnectionAvailable() && appointmentDashboardCacheService.isKeyExists(hashKey)) {
      return appointmentDashboardCacheService.getTotalAppointmentGetCache(hashKey);
    }

    List<Appointment> appointmentList = appointmentQueryService.searchList(searchDto);
    var response = TotalAppointmentResponse.builder()
      .startDate(searchDto.getStartDate())
      .startDateFormatted(DateUtility.formatDate(searchDto.getStartDate()))
      .endDate(searchDto.getEndDate())
      .endDateFormatted(DateUtility.formatDate(searchDto.getEndDate()))
      .totalAppointment(appointmentList.size())
      .build();
    appointmentDashboardCacheService.getTotalAppointmentSetCache(hashKey, response);
    return response;
  }

  public List<TotalAppointmentDepartmentWiseResponse> getDepartmentWiseTotalAppointment(AppointmentSearchDto searchDto) {
    String hashKey = appointmentDashboardCacheService.createHashKey(searchDto, OPD_DASHBOARD_DEPARTMENT_WISE_TOTAL_APPOINTMENT);
    if(appointmentDashboardCacheService.isRedisConnectionAvailable() && appointmentDashboardCacheService.isKeyExists(hashKey)) {
      return appointmentDashboardCacheService.getDepartmentWiseTotalAppointmentGetCache(hashKey);
    }

    Map<String, List<Appointment>> patientRegInfoGroupByDepartmentId = appointmentQueryService.searchList(searchDto).stream()
        .collect(Collectors.groupingBy(Appointment::getDepartmentId));

    List<TotalAppointmentDepartmentWiseResponse> responseList = patientRegInfoGroupByDepartmentId.entrySet().stream()
      .map(itm -> TotalAppointmentDepartmentWiseResponse.builder()
        .startDate(searchDto.getStartDate())
        .startDateFormatted(DateUtility.formatDate(searchDto.getStartDate()))
        .endDate(searchDto.getEndDate())
        .endDateFormatted(DateUtility.formatDate(searchDto.getEndDate()))
        .departmentId(itm.getKey())
        .departmentName(itm.getValue().stream().findFirst().orElseThrow().getDepartmentName())
        .totalAppointment(itm.getValue().size())
        .build()).sorted(Comparator.comparing(TotalAppointmentDepartmentWiseResponse::getDepartmentName,
        Comparator.nullsFirst(Comparator.naturalOrder())))
      .collect(Collectors.toList());
    appointmentDashboardCacheService.getDepartmentWiseTotalAppointmentSetCache(hashKey,responseList);
    return responseList;
  }
}
