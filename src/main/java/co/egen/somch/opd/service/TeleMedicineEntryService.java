package co.egen.somch.opd.service;

import co.egen.somch.common.dto.registration_service.EmployeeDepartmentDto;
import co.egen.somch.common.utill.TransformUtil;
import co.egen.somch.opd.controller.request_dto.TeleMedicineEntrySearchDto;
import co.egen.somch.opd.controller.response_dto.TeleMedicineEntryDetailResponseDto;
import co.egen.somch.opd.controller.response_dto.TeleMedicineEntryDto;
import co.egen.somch.opd.entity.TeleMedicineEntry;
import co.egen.somch.opd.entity.TeleMedicineEntryDetail;
import co.egen.somch.opd.proxy.registration_service.dto.EmployeeDepartmentSearchDto;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.repository.TeleMedicineEntryDetailRepository;
import co.egen.somch.opd.repository.TeleMedicineEntryRepository;
import co.egen.somch.opd.service.query.TeleMedicineEntryQueryService;
import co.egen.somch.opd.service.transform.TelemedicineEntryTransform;
import co.egen.somch.opd.service.validator.TeleMedicineEntryValidatorService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TeleMedicineEntryService {

  private final TeleMedicineEntryValidatorService teleMedicineValidatorService;
  private final TeleMedicineEntryRepository teleMedicineEntryRepository;
  private final TeleMedicineEntryDetailRepository teleMedicineEntryDetailRepository;
  private final TeleMedicineEntryQueryService teleMedicineEntryQueryService;
  private final RegistrationSupport registrationSupport;

  @org.springframework.transaction.annotation.Transactional
  public TeleMedicineEntryDto saveTelemedicineEntry(TeleMedicineEntryDto teleMedicineEntryDto) {
    teleMedicineValidatorService.ifTelemedicineEntryDetailNotFoundThrow(teleMedicineEntryDto);
    TeleMedicineEntry teleMedicineEntry = TransformUtil.copyProp(teleMedicineEntryDto, TeleMedicineEntry.class);
    TeleMedicineEntry teleMedicineEntrySaved = teleMedicineEntryRepository.save(teleMedicineEntry);

    List<TeleMedicineEntryDetail> teleMedicineEntryDetailList = teleMedicineEntryDto.
      getTeleMedicineEntryDetailDtoList().stream().map(e -> {
        return TransformUtil.copyProp(e, TeleMedicineEntryDetail.class)
          .setTeleMedicineEntry(teleMedicineEntrySaved);
      }).collect(Collectors.toList());
    teleMedicineEntryDetailRepository.saveAll(teleMedicineEntryDetailList);
    return TelemedicineEntryTransform.transformTelemedicineEntryDto(teleMedicineEntry, teleMedicineEntryDetailList);
  }

  public Page<TeleMedicineEntryDetailResponseDto> search(TeleMedicineEntrySearchDto searchDto) {
    Page<TeleMedicineEntryDetail> page = teleMedicineEntryQueryService.searchPage(searchDto);

    List<TeleMedicineEntryDetailResponseDto> transformList = TelemedicineEntryTransform.toTeleMedicineEntryDetailResponseDtoList(page.getContent());
    List<String> employeeIdList = transformList.stream()
      .map(e -> e.getTeleMedicineEntryResponseDto().getDoctorId())
      .distinct()
      .collect(Collectors.toList());
    List<EmployeeDepartmentDto> employeeDepartmentDtoList = registrationSupport.searchEmployeeDepartment(
      new EmployeeDepartmentSearchDto().builder()
        .employeeIdList(employeeIdList)
        .page(0)
        .size(50)
        .build()
    ).getContent();
    List<TeleMedicineEntryDetailResponseDto> transformWithDepartmentList = TelemedicineEntryTransform
      .toTransformWithAddedDepartments(transformList, employeeDepartmentDtoList);
    return new PageImpl<>(transformWithDepartmentList, page.getPageable(), page.getTotalElements());
  }
}
