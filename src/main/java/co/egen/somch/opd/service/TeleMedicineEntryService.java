package co.egen.somch.opd.service;

import co.egen.somch.common.utill.TransformUtil;
import co.egen.somch.opd.controller.request_dto.TeleMedicineEntrySearchDto;
import co.egen.somch.opd.controller.response_dto.TeleMedicineEntryDetailResponseDto;
import co.egen.somch.opd.controller.response_dto.TeleMedicineEntryDto;
import co.egen.somch.opd.entity.TeleMedicineEntry;
import co.egen.somch.opd.entity.TeleMedicineEntryDetail;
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

  @Transactional
  public TeleMedicineEntryDto saveTelemedicineEntry(TeleMedicineEntryDto teleMedicineEntryDto) {
    teleMedicineValidatorService.ifTelemedicineEntryDetailNotFoundThrow(teleMedicineEntryDto);

    TeleMedicineEntry teleMedicineEntry = TransformUtil.copyProp(teleMedicineEntryDto, TeleMedicineEntry.class);
    TeleMedicineEntry teleMedicineEntrySaved =  teleMedicineEntryRepository.save(teleMedicineEntry);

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

    return new PageImpl<>(TelemedicineEntryTransform.toTeleMedicineEntryDetailResponseDtoList(page.getContent()),
      page.getPageable(), page.getTotalElements());
  }
}
