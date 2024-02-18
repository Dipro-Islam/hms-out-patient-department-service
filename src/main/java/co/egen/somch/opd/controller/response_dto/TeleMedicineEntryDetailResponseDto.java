package co.egen.somch.opd.controller.response_dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class TeleMedicineEntryDetailResponseDto {
  private String id;
  private TeleMedicineEntryResponseDto teleMedicineEntryResponseDto;
  private String telemedicineEntryId;
  private String patientName;
  private String mobileNo;
  private String genderId;
  private String genderName;
  private String age;
  private String address;
  private String duration;
  private String unit;
}
