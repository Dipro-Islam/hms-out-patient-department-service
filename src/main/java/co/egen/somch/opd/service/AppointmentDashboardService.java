package co.egen.somch.opd.service;

import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.dto.response.TotalAppointmentDepartmentWiseResponse;
import co.egen.somch.opd.dto.response.TotalAppointmentResponse;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.service.query.AppointmentQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentDashboardService {

  private final AppointmentQueryService appointmentQueryService;

  public TotalAppointmentResponse getTotalAppointment(AppointmentSearchDto searchDto) {

    List<Appointment> appointmentList = appointmentQueryService.searchList(searchDto);

    return TotalAppointmentResponse.builder()
        .startDate(searchDto.getStartDate())
        .startDateFormatted(DateUtility.formatDate(searchDto.getStartDate()))
        .endDate(searchDto.getEndDate())
        .endDateFormatted(DateUtility.formatDate(searchDto.getEndDate()))
        .totalAppointment(appointmentList.size())
        .build();

  }

  public List<TotalAppointmentDepartmentWiseResponse> getDepartmentWiseTotalAppointment(AppointmentSearchDto searchDto) {

    Map<String, List<Appointment>> patientRegInfoGroupByDepartmentId = appointmentQueryService.searchList(searchDto).stream()
        .collect(Collectors.groupingBy(Appointment::getDepartmentId));

    return patientRegInfoGroupByDepartmentId.entrySet().stream()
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
  }
}
