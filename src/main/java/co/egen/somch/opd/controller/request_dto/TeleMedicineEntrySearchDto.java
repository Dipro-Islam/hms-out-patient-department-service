package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TeleMedicineEntrySearchDto extends SearchDto {
  private LocalDate fromDate;
  private LocalDate toDate;
  private String doctorId;
  private String healthComplexName;
  private String multiSearchProp;
}
