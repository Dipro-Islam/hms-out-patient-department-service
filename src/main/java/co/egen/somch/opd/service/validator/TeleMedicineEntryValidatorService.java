package co.egen.somch.opd.service.validator;

import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.opd.controller.response_dto.TeleMedicineEntryDto;
import lombok.RequiredArgsConstructor;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TeleMedicineEntryValidatorService {

  public void ifTelemedicineEntryDetailNotFoundThrow(TeleMedicineEntryDto teleMedicineEntryDto) {
    if (CollectionUtils.isEmpty(teleMedicineEntryDto.getTeleMedicineEntryDetailDtoList())) {
      throw new UserInformException("No telemedicine entry detail found !!!");
    }
  }

}
