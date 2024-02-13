package co.egen.somch.opd.service.transform;


import co.egen.somch.common.dto.registration_service.EmployeeDepartmentDto;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.common.utill.TransformUtil;
import co.egen.somch.opd.controller.response_dto.TeleMedicineEntryDetailDto;
import co.egen.somch.opd.controller.response_dto.TeleMedicineEntryDetailResponseDto;
import co.egen.somch.opd.controller.response_dto.TeleMedicineEntryDto;
import co.egen.somch.opd.controller.response_dto.TeleMedicineEntryResponseDto;
import co.egen.somch.opd.entity.TeleMedicineEntry;
import co.egen.somch.opd.entity.TeleMedicineEntryDetail;
import org.springframework.beans.BeanUtils;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TelemedicineEntryTransform {

  public static TeleMedicineEntryDto transformTelemedicineEntryDto(TeleMedicineEntry teleMedicineEntry,
                                                                   List<TeleMedicineEntryDetail> teleMedicineEntryDetailList) {

    TeleMedicineEntryDto teleMedicineEntryDto = TransformUtil.copyProp(teleMedicineEntry, TeleMedicineEntryDto.class);
    List<TeleMedicineEntryDetailDto> teleMedicineEntryDetailDtoList = teleMedicineEntryDetailList.stream()
      .map(e -> {
        return TransformUtil.copyProp(e, TeleMedicineEntryDetailDto.class);
      }).collect(Collectors.toList());
    teleMedicineEntryDto.setTeleMedicineEntryDetailDtoList(teleMedicineEntryDetailDtoList);
    return teleMedicineEntryDto;
  }

  public static List<TeleMedicineEntryDetailResponseDto> toTeleMedicineEntryDetailResponseDtoList(List<TeleMedicineEntryDetail> list) {
    return list.stream()
      .map(TelemedicineEntryTransform::teleMedicineEntryDetailResponseDto)
      .collect(Collectors.toList());
  }

  public static TeleMedicineEntryDetailResponseDto teleMedicineEntryDetailResponseDto (
    TeleMedicineEntryDetail teleMedicineEntryDetail) {
    var dto = new TeleMedicineEntryDetailResponseDto();
    BeanUtils.copyProperties(teleMedicineEntryDetail, dto);
    dto.setTeleMedicineEntryResponseDto(TelemedicineEntryTransform.toTeleMedicineEntryResponseDto(
      teleMedicineEntryDetail.getTeleMedicineEntry())
    );
    return dto;
  }

  public static TeleMedicineEntryResponseDto toTeleMedicineEntryResponseDto (TeleMedicineEntry teleMedicineEntry) {
    var dto = new TeleMedicineEntryResponseDto();
    BeanUtils.copyProperties(teleMedicineEntry, dto);
    dto.setTelemedicineDateFormatted(DateUtility.getStringFromDate(teleMedicineEntry.getTelemedicineDate(), "dd/MM/yyyy"));
    return dto;
  }

  public static List<TeleMedicineEntryDetailResponseDto> toTransformWithAddedDepartments(
    List<TeleMedicineEntryDetailResponseDto> transformList, List<EmployeeDepartmentDto> employeeDepartmentDtoList) {
    Map<String, List<EmployeeDepartmentDto>> groupByEmployeeId = employeeDepartmentDtoList.stream()
      .collect(Collectors.groupingBy(itm-> itm.getEmployeeId()));

    Map<String, String> mappedDept = groupByEmployeeId.entrySet().stream()
      .collect(Collectors.toMap(
        itm-> itm.getKey(),
        itm-> itm.getValue().stream().map(dto-> dto.getDepartmentDto().getName())
          .collect(Collectors.joining(", "))));

    return transformList.stream()
      .filter(e -> mappedDept.containsKey(e.getTeleMedicineEntryResponseDto().getDoctorId()))
      .map(o -> {
        o.getTeleMedicineEntryResponseDto().setDepartmentNames(mappedDept.get(o.getTeleMedicineEntryResponseDto().getDoctorId()));
        return o;
      }).collect(Collectors.toList());
  }

}
