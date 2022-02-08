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
    private String registrationNo;
    
    private Integer page;
    private Integer size = 10;
}
