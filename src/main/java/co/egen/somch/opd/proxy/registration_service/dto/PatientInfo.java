package co.egen.somch.opd.proxy.registration_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientInfo {
    private String id;
    private String patientRegId;
    private String patientName;
    private LocalDate dob;
    private Integer age;
    private String genderId;
    private String genderName;
    private String bloodGroupId;
    private String bloodGroupName;
    private String nationalId;
    private String maritalStatusId;
    private String maritalStatusName;
    private String registrationType;
    private String patientType;
    private String phoneNumber;
    private String nationalityId;
    private String nationalityName;
    private String religionId;
    private String religionName;
    private String occupation;
    private String identityMark;
    private String coName;
    private String coRelationship;
    private String email;
    private String passportNumber;
    private String presentAddressDivision;
    private String presentAddressDistrict;
    private String presentAddressUpazila;
    private String presentAddressThana;
    private String presentAddress;
    private Long presentDivisionId;
    private Long presentDistrictId;
    private Long presentUpazilaId;
    private Long permanentDivisionId;
    private Long permanentDistrictId;
    private Long permanentUpazilaId;
    private String permanentAddressDivision;
    private String permanentAddressDistrict;
    private String permanentAddressUpazila;
    private String permanentAddressThana;
    private String permanentAddress;
    private String emergencyContractName;
    private String emergencyContractPhoneNumber;
    private String emergencyContractRelationship;
    private String emergencyContractAddress;
}
