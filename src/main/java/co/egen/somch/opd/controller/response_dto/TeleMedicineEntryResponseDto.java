package co.egen.somch.opd.controller.response_dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class TeleMedicineEntryResponseDto {
  private String id;
  private LocalDate telemedicineDate;
  private String telemedicineDateFormatted;
  private String doctorId;
  private String doctorName;
  private String healthComplexName;
  private String departmentNames;
  private List<TeleMedicineEntryDetailResponseDto> teleMedicineEntryDetailResponseDtoList;
}
