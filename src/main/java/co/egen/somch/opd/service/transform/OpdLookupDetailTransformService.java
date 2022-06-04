package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.controller.response_dto.OpdLookupDetailByLookupEnumResponse;
import co.egen.somch.opd.dto.OpdLookupDetailDto;
import co.egen.somch.opd.entity.OpdLookupDetail;
import co.egen.somch.opd.enums.OpdLookupEnum;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class OpdLookupDetailTransformService {
	
	public static OpdLookupDetailDto mapLookupDetailDto(OpdLookupDetail lookupDetail, OpdLookupDetailDto lookupDetailDto){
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
			.setLookupEnumKey(lookupDetail.getLookupEnumKey())
			.setLookupEnumValue(lookupDetail.getLookupEnumValue())
			.setEnabled(lookupDetail.getEnabled());
	}

	public static OpdLookupDetail mapLookupDetail(OpdLookupDetail lookupDetail, OpdLookupDetailDto lookupDetailDto) {
		return lookupDetail
			.setId(lookupDetailDto.getId())
			.setName(lookupDetailDto.getName())
			.setDescription(lookupDetailDto.getDescription())
      .setParentOpdLookupDetail(
        Objects.nonNull(lookupDetailDto.getParentOpdLookupDetailDto()) ?
          OpdLookupDetailTransformService.mapLookupDetail(new OpdLookupDetail(), lookupDetailDto.getParentOpdLookupDetailDto()) : null
      )
      .setParentId(lookupDetailDto.getParentId())
			.setSerialNo(lookupDetailDto.getSerialNo())
      .setLookupEnumKey(lookupDetailDto.getLookupEnumKey())
      .setLookupEnumValue(lookupDetailDto.getLookupEnumValue());
	}

	public static OpdLookupDetailByLookupEnumResponse<OpdLookupDetailDto> mapToLookupDetailByLookupEnumResponse(
    OpdLookupEnum key, List<OpdLookupDetail> lookupDetailList) {
		
		OpdLookupDetailByLookupEnumResponse<OpdLookupDetailDto> lookupDetailByLookupEnumResponse
			= new OpdLookupDetailByLookupEnumResponse<OpdLookupDetailDto>();
		
		lookupDetailByLookupEnumResponse.setKey(key);
		
		lookupDetailByLookupEnumResponse.setList(
			lookupDetailList.stream()
				.filter(l -> l.getLookupEnumKey().equals(key))
				.map(l -> mapLookupDetailDto(l, new OpdLookupDetailDto()))
        //.sorted(Comparator.comparing(OpdLookupDetailDto::getSerialNo))
				.collect(Collectors.toList()));
		
		return lookupDetailByLookupEnumResponse;
	}
}
