package co.egen.somch.opd.proxy.registration_service.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class PatientRegInfoContactDto {

    private String phoneNumber;
    private String email;
    private Long presentDivisionId;
    private Long presentDistrictId;
    private Long presentUpazilaId;
    private Long presentThanaId;
    private String presentAddr;

    private Long permanentDivisionId;
    private Long permanentDistrictId;
    private Long permanentUpazilaId;
    private Long permanentThanaId;
    private String passportNumber;
    
    private String presentAddressDivision;
    private String presentAddressDistrict;
    private String presentAddressUpazila;
    private String presentAddressThana;
    private String presentAddress;

    private String permanentAddressDivision;
    private String permanentAddressDistrict;
    private String permanentAddressUpazila;
    private String permanentAddressThana;
    private String permanentAddress;
}
