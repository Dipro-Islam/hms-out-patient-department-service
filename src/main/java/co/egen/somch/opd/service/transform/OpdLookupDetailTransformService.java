package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.controller.response_dto.OpdLookupDetailByLookupEnumResponse;
import co.egen.somch.common.dto.opd_service.OpdLookupDetailDto;
import co.egen.somch.opd.entity.OpdLookupDetail;
import co.egen.somch.common.enums.opd_service.OpdLookupEnum;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class OpdLookupDetailTransformService {

  public static OpdLookupDetailDto toOpdLookupDetailDto(OpdLookupDetail opdLookupDetail) {
    return new OpdLookupDetailDto()
        .setId(opdLookupDetail.getId())
        .setName(opdLookupDetail.getName())
        .setDescription(opdLookupDetail.getDescription())
        .setParentOpdLookupDetailDto(
            Objects.nonNull(opdLookupDetail.getParentOpdLookupDetail()) ?
                OpdLookupDetailTransformService.toOpdLookupDetailDto(opdLookupDetail.getParentOpdLookupDetail()) : null
        )
        .setParentId(opdLookupDetail.getParentId())
        .setSerialNo(opdLookupDetail.getSerialNo())
        .setOpdLookupDetailNcId(opdLookupDetail.getOpdLookupDetailNcId())
        .setOpdLookupEnumKey(opdLookupDetail.getOpdLookupEnumKey())
        .setOpdLookupEnumValue(opdLookupDetail.getOpdLookupEnumValue())
        .setEnabled(opdLookupDetail.getEnabled());
  }

  public static OpdLookupDetail toOpdLookupDetail(OpdLookupDetailDto opdLookupDetailDto) {

    var opdLookupDetail1 = new OpdLookupDetail()
        .setId(opdLookupDetailDto.getId())
        .setName(opdLookupDetailDto.getName())
        .setDescription(opdLookupDetailDto.getDescription())
        .setParentOpdLookupDetail(
            Objects.nonNull(opdLookupDetailDto.getParentOpdLookupDetailDto()) ?
                OpdLookupDetailTransformService.toOpdLookupDetail( opdLookupDetailDto.getParentOpdLookupDetailDto()) : null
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
            .filter(e -> e.getOpdLookupEnumKey().equals(key))
            .map(e -> toOpdLookupDetailDto(e))
            .sorted(Comparator.comparing(OpdLookupDetailDto::getSerialNo,Comparator.nullsFirst(Comparator.naturalOrder())))
            .collect(Collectors.toList()));

    return lookupDetailByLookupEnumResponse;
  }
}
