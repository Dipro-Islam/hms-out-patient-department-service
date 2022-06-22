package co.egen.somch.opd.proxy.registration_service.dto;

import co.egen.somch.common.enums.registration_service.PatientRelationTypeEnum;
import co.egen.somch.common.enums.registration_service.PatientTypeEnum;
import co.egen.somch.common.enums.registration_service.RegistrationTypeEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class PatientInfo {

  private String id;
  private String patientRegId;
  private String patientName;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate registrationDate;

  private String dob;
  private Integer ageInDay;
  private Integer ageInMonth;
  private Integer ageInYear;
  private String genderId; //lookup detail
  private String genderName;//lookup detail
  private String bloodGroupId;//lookup detail
  private String bloodGroupName;//lookup detail
  private String maritalStatusId;//lookup detail
  private String maritalStatusName;//lookup detail
  private String govtIdType;

  @Enumerated(EnumType.STRING)
  private PatientTypeEnum patientTypeEnumKey;
  private String patientTypeEnumValue;

  @Enumerated(EnumType.STRING)
  private RegistrationTypeEnum registrationTypeEnumKey;
  private String registrationTypeEnumValue;

  @Enumerated(EnumType.STRING)
  private PatientRelationTypeEnum patientRelationTypeEnumKey;
  private String patientRelationTypeEnumValue;
  private String nationalityId;
  private String nationalityName;
  private String religionId;
  private String religionName;
  private String occupationId;
  private String occupationName;
  private String identityMark;

  private String coName;

  @Enumerated(EnumType.STRING)
  private PatientRelationTypeEnum coRelationshipEnumKey;
  private String coRelationshipEnumValue;
  private String coPhoneNumber;
  private String phoneNumber;
  private String email;
  private String passportNumber;
  private String nationalId;
  private String birthCertificateNumber;

  private String presentAddressDivision;
  private String presentAddressDistrict;
  private String presentAddressUpazila;
  private String presentAddressThana;
  private String presentAddress;

  private String presentDivisionId;
  private String presentDistrictId;
  private String presentUpazilaId;
  private String presentThanaId;

  private String permanentDivisionId;
  private String permanentDistrictId;
  private String permanentUpazilaId;
  private String permanentThanaId;

  private String permanentAddressDivision;
  private String permanentAddressDistrict;
  private String permanentAddressUpazila;
  private String permanentAddressThana;
  private String permanentAddress;

  private String emergencyContractName;
  private String emergencyContractPhoneNumber;

  @Enumerated(EnumType.STRING)
  private PatientRelationTypeEnum emergencyContractRelationshipEnumKey;
  private String emergencyContractRelationshipEnumValue;
  private String emergencyContractAddress;
  private String profileImageFileId;

}
