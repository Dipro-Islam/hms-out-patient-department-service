package co.egen.somch.opd.proxy.registration_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientRegistrationSearch {
    private String patientRegId;
    
    private Integer page;
}
