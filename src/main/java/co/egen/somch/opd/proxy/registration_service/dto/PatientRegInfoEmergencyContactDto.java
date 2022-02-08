package co.egen.somch.opd.proxy.registration_service.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class PatientRegInfoEmergencyContactDto {

    private String contactName;
    private String phoneNumber;
    private String relationship;
    private String address;
}
