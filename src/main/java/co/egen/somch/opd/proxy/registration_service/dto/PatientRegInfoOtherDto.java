package co.egen.somch.opd.proxy.registration_service.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class PatientRegInfoOtherDto {

    private String nationality;
    private String religion;
    private String occupation;
    private String identityMark;

}
