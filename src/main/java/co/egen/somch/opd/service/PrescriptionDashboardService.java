package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.request_dto.PrescriptionSearchDto;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.dto.response.TotalPrescriptionDepartmentWiseResponse;
import co.egen.somch.opd.dto.response.TotalPrescriptionDoctorWiseResponse;
import co.egen.somch.opd.dto.response.TotalPrescriptionResponse;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.service.query.PrescriptionQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PrescriptionDashboardService {

  private final PrescriptionQueryService prescriptionQueryService;

  public TotalPrescriptionResponse getTotalPrescription(PrescriptionSearchDto searchDto) {
    List<Prescription> prescriptionList = prescriptionQueryService.getPrescriptionList(searchDto);
    return TotalPrescriptionResponse.builder()
        .startDate(searchDto.getFromDate())
        .startDateFormatted(DateUtility.formatDate(searchDto.getFromDate()))
        .endDate(searchDto.getToDate())
        .endDateFormatted(DateUtility.formatDate(searchDto.getToDate()))
        .totalPrescription(prescriptionList.size())
        .build();
  }

  public List<TotalPrescriptionDepartmentWiseResponse> getDepartmentWiseTotalPrescription(PrescriptionSearchDto searchDto) {
    Map<String, List<Prescription>> prescriptionGroupByDepartmentId = prescriptionQueryService
      .getPrescriptionList(searchDto).stream()
        .collect(Collectors.groupingBy(Prescription::getDepartmentId));
    return prescriptionGroupByDepartmentId.entrySet().stream()
        .map(itm -> TotalPrescriptionDepartmentWiseResponse.builder()
            .startDate(searchDto.getFromDate())
            .startDateFormatted(DateUtility.formatDate(searchDto.getFromDate()))
            .endDate(searchDto.getToDate())
            .endDateFormatted(DateUtility.formatDate(searchDto.getToDate()))
            .departmentId(itm.getKey())
            .departmentName(itm.getValue().stream().findFirst().orElseThrow().getDepartmentName())
            .totalPrescription(itm.getValue().size())
            .build()).sorted(Comparator.comparing(TotalPrescriptionDepartmentWiseResponse::getDepartmentName,
            Comparator.nullsFirst(Comparator.naturalOrder())))
        .collect(Collectors.toList());
  }

  public List<TotalPrescriptionDoctorWiseResponse> getDoctorWiseTotalPrescription(PrescriptionSearchDto searchDto) {
    Map<String, List<Prescription>> prescriptionGroupByPrescribedById = prescriptionQueryService
      .getPrescriptionList(searchDto).stream()
        .collect(Collectors.groupingBy(Prescription::getPrescribedById));
    return prescriptionGroupByPrescribedById.entrySet().stream()
        .map(itm -> TotalPrescriptionDoctorWiseResponse.builder()
            .startDate(searchDto.getFromDate())
            .startDateFormatted(DateUtility.formatDate(searchDto.getFromDate()))
            .endDate(searchDto.getToDate())
            .endDateFormatted(DateUtility.formatDate(searchDto.getToDate()))
            .doctorId(itm.getKey())
            .doctorName(itm.getValue().stream().findFirst().orElseThrow().getPrescribedByName())
            .totalPrescription(itm.getValue().size())
            .build()).sorted(Comparator.comparing(TotalPrescriptionDoctorWiseResponse::getDoctorName,
            Comparator.nullsFirst(Comparator.naturalOrder())))
        .collect(Collectors.toList());
  }

}
