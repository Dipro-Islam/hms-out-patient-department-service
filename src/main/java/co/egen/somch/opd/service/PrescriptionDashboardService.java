package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.request_dto.PrescriptionSearchDto;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.dto.response.TotalPrescriptionDepartmentWiseResponse;
import co.egen.somch.opd.dto.response.TotalPrescriptionDoctorWiseResponse;
import co.egen.somch.opd.dto.response.TotalPrescriptionResponse;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.service.cache.PrescriptionDashboardCacheService;
import co.egen.somch.opd.service.query.PrescriptionQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.enums.CacheEnum.*;

@Service
@RequiredArgsConstructor
public class PrescriptionDashboardService {

  private final PrescriptionQueryService prescriptionQueryService;
  private final PrescriptionDashboardCacheService prescriptionDashboardCacheService;

  public TotalPrescriptionResponse getTotalPrescription(PrescriptionSearchDto searchDto) {
    String hashKey = prescriptionDashboardCacheService.createHashKey(searchDto, OPD_DASHBOARD_TOTAL_PRESCRIPTION);
    if(prescriptionDashboardCacheService.isRedisConnectionAvailable() && prescriptionDashboardCacheService.isKeyExists(hashKey)) {
      return prescriptionDashboardCacheService.getTotalPrescriptionGetCache(hashKey);
    }

    List<Prescription> prescriptionList = prescriptionQueryService.getPrescriptionList(searchDto);
    var response = TotalPrescriptionResponse.builder()
      .startDate(searchDto.getFromDate())
      .startDateFormatted(DateUtility.formatDate(searchDto.getFromDate()))
      .endDate(searchDto.getToDate())
      .endDateFormatted(DateUtility.formatDate(searchDto.getToDate()))
      .totalPrescription(prescriptionList.size())
      .build();
    prescriptionDashboardCacheService.getTotalPrescriptionSetCache(hashKey, response);
    return  response;
  }

  public List<TotalPrescriptionDepartmentWiseResponse> getDepartmentWiseTotalPrescription(PrescriptionSearchDto searchDto) {
    String hashKey = prescriptionDashboardCacheService.createHashKey(searchDto, OPD_DASHBOARD_DEPARTMENT_WISE_TOTAL_PRESCRIPTION);
    if(prescriptionDashboardCacheService.isRedisConnectionAvailable() && prescriptionDashboardCacheService.isKeyExists(hashKey)) {
      return prescriptionDashboardCacheService.getDepartmentWiseTotalPrescriptionGetCache(hashKey);
    }

    Map<String, List<Prescription>> prescriptionGroupByDepartmentId = prescriptionQueryService
      .getPrescriptionList(searchDto).stream()
        .collect(Collectors.groupingBy(Prescription::getDepartmentId));
    List<TotalPrescriptionDepartmentWiseResponse> responseList  = prescriptionGroupByDepartmentId.entrySet().stream()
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
    prescriptionDashboardCacheService.getDepartmentWiseTotalPrescriptionSetCache(hashKey, responseList);
    return responseList;
  }

  public List<TotalPrescriptionDoctorWiseResponse> getDoctorWiseTotalPrescription(PrescriptionSearchDto searchDto) {
    String hashKey = prescriptionDashboardCacheService.createHashKey(searchDto, OPD_DASHBOARD_DOCTOR_WISE_TOTAL_PRESCRIPTION);
    if(prescriptionDashboardCacheService.isRedisConnectionAvailable() && prescriptionDashboardCacheService.isKeyExists(hashKey)) {
      return prescriptionDashboardCacheService.getDoctorWiseTotalPrescriptionGetCache(hashKey);
    }
    Map<String, List<Prescription>> prescriptionGroupByPrescribedById = prescriptionQueryService
      .getPrescriptionList(searchDto).stream()
        .collect(Collectors.groupingBy(Prescription::getPrescribedById));
    List<TotalPrescriptionDoctorWiseResponse> responseList = prescriptionGroupByPrescribedById.entrySet().stream()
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
    prescriptionDashboardCacheService.getDoctorWiseTotalPrescriptionSetCache(hashKey, responseList);
    return responseList;
  }

}
