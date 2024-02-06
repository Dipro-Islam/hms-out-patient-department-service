package co.egen.somch.opd.service.transform;


import co.egen.somch.common.utill.TransformUtil;
import co.egen.somch.opd.controller.response_dto.TeleMedicineEntryDetailDto;
import co.egen.somch.opd.controller.response_dto.TeleMedicineEntryDto;
import co.egen.somch.opd.entity.TeleMedicineEntry;
import co.egen.somch.opd.entity.TeleMedicineEntryDetail;

import java.util.List;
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

}
