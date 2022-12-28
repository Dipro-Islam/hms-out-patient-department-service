package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.controller.response_dto.OpdLookupDetailByLookupEnumResponse;
import co.egen.somch.common.dto.opd_service.OpdLookupDetailDto;
import co.egen.somch.opd.entity.OpdLookupDetail;
import co.egen.somch.common.enums.opd_service.OpdLookupEnum;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class OpdLookupDetailTransformService {

  public static OpdLookupDetailDto mapLookupDetailDto(OpdLookupDetail lookupDetail, OpdLookupDetailDto lookupDetailDto) {
    return lookupDetailDto
        .setId(lookupDetail.getId())
        .setName(lookupDetail.getName())
        .setDescription(lookupDetail.getDescription())

        .setParentOpdLookupDetailDto(
            Objects.nonNull(lookupDetail.getParentOpdLookupDetail()) ?
                OpdLookupDetailTransformService.mapLookupDetailDto(lookupDetail.getParentOpdLookupDetail(), new OpdLookupDetailDto()) : null
        )
        .setParentId(lookupDetail.getParentId())
        .setSerialNo(lookupDetail.getSerialNo())
        .setOpdLookupDetailNcId(lookupDetail.getOpdLookupDetailNcId())
        .setOpdLookupEnumKey(lookupDetail.getOpdLookupEnumKey())
        .setOpdLookupEnumValue(lookupDetail.getOpdLookupEnumValue())
        .setEnabled(lookupDetail.getEnabled());
  }

  public static OpdLookupDetail mapLookupDetail(OpdLookupDetail opdLookupDetail, OpdLookupDetailDto opdLookupDetailDto) {
    var opdLookupDetail1 = opdLookupDetail
        .setId(opdLookupDetailDto.getId())
        .setName(opdLookupDetailDto.getName())
        .setDescription(opdLookupDetailDto.getDescription())
        .setParentOpdLookupDetail(
            Objects.nonNull(opdLookupDetailDto.getParentOpdLookupDetailDto()) ?
                OpdLookupDetailTransformService.mapLookupDetail(new OpdLookupDetail(), opdLookupDetailDto.getParentOpdLookupDetailDto()) : null
        )
        .setParentId(opdLookupDetailDto.getParentId())
        .setSerialNo(opdLookupDetailDto.getSerialNo())
        .setOpdLookupDetailNcId(opdLookupDetailDto.getOpdLookupDetailNcId())
        .setOpdLookupEnumKey(opdLookupDetailDto.getOpdLookupEnumKey())
        .setOpdLookupEnumValue(opdLookupDetailDto.getOpdLookupEnumValue());
    opdLookupDetail1.setEnabled(opdLookupDetailDto.getEnabled());
    return opdLookupDetail1;
  }

  public static OpdLookupDetailByLookupEnumResponse<OpdLookupDetailDto> mapToLookupDetailByLookupEnumResponse(
      OpdLookupEnum key, List<OpdLookupDetail> lookupDetailList) {

    var lookupDetailByLookupEnumResponse = new OpdLookupDetailByLookupEnumResponse<OpdLookupDetailDto>();

    lookupDetailByLookupEnumResponse.setKey(key);
    lookupDetailByLookupEnumResponse.setList(
        lookupDetailList.stream()
            .filter(l -> l.getOpdLookupEnumKey().equals(key))
            .map(l -> mapLookupDetailDto(l, new OpdLookupDetailDto()))
            //.sorted(Comparator.comparing(OpdLookupDetailDto::getSerialNo))
            .collect(Collectors.toList()));

    return lookupDetailByLookupEnumResponse;
  }
}
