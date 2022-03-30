package co.egen.somch.opd.proxy.registration_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class PatientRegInfoDto {

  private String id;
  @Valid
  @NotNull
  private PatientRegInfoBasicDto patientRegInfoBasicDto;
  private PatientRegInfoOtherDto patientRegInfoOtherDto;
  private PatientRegInfoCoDto patientRegInfoCoDto;
  private PatientRegInfoContactDto patientRegInfoContactDto;
  private PatientRegInfoEmergencyContactDto patientRegInfoEmergencyContactDto;
  private Boolean enabled;
}
