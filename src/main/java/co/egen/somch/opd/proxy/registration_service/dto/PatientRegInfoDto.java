package co.egen.somch.opd.proxy.registration_service.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;

@Data
@NoArgsConstructor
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
    private List<PatientRegDocDto> patientRegDocDtoList;
    private Boolean enabled;
    
}
