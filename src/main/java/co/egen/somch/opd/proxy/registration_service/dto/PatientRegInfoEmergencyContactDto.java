package co.egen.somch.opd.proxy.registration_service.dto;

import co.egen.somch.registration.enums.PatientRelationTypeEnum;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class PatientRegInfoEmergencyContactDto {

    private String contactName;
    private String phoneNumber;
    private PatientRelationTypeEnum emergencyContractRelationshipEnumKey;
    private String emergencyContractRelationshipEnumValue;
    private String address;
}
