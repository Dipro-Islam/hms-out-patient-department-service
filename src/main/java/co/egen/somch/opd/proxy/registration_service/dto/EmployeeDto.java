package co.egen.somch.opd.proxy.registration_service.dto;

import co.egen.somch.opd.enums.EmployeeTypeEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
public class EmployeeDto {

  private String id;
  private String keycloakEmployeeId;
  @NotBlank
  private String username;
  @NotBlank
  private String employeeId;

  //basic
  private String salutation;
  @NotBlank
  private String fullName;
  private String firstName;
  private String lastName;

  private String jobTitleId;
  private String jobTitleName;
  private String jobTypeId;
  private String jobTypeName;

  @NotBlank
  private String fatherName;
  @NotBlank
  private String motherName;
  private String spouseName;
  private String genderName;
  private String genderId;
  private String maritalStatus;
  private String maritalStatusId;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate dob;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate joinDate;
  private String placeOfBirth;

  @NotBlank
  private String contactNumber;

  //other
  private String religion;
  private String religionId;
  private String bloodGroup;
  private String bloodGroupId;
  private String nationality;

  @NotNull
  @Enumerated(EnumType.STRING)
  private EmployeeTypeEnum employeeTypeEnumKey;
  private String employeeTypeEnumValue;

  private String emailPersonal;
  private String emailOfficial;
  private String cardNo;
  private Double opdConsultationFee;
  private Double ipdConsultationFee;
  private String degree1;
  private String degree2;
  private String degree3;
  private String degree4;
  private String tinNo;
  private String drivingLicenceNo;
  private String passportNo;
  private String reportingTo;
  private String phoneHome;
  private String phoneOffice;

  //present address
  private String presentAddress1;
  private String presentAddress2;
  private String presentAddress3;
  private String presentAddressPost;
  private String presentAddressCountry;
  private String presentAddressDivision;
  private String presentAddressDistrict;
  private String presentAddressUpazila;
  private String presentCountryId;
  private String presentDivisionId;
  private String presentDistrictId;
  private String presentUpazilaId;
  private String presentCareOfAddress;


  //permanent address
  private String permanentAddress1;
  private String permanentAddress2;
  private String permanentAddress3;
  private String permanentAddressPost;

  private String permanentAddressCountry;
  private String permanentAddressDivision;
  private String permanentAddressDistrict;
  private String permanentAddressUpazila;
  private String permanentCountryId;
  private String permanentDivisionId;
  private String permanentDistrictId;
  private String permanentUpazilaId;


  private String profileImageFileId;
  private String signatureFileId;

  public EmployeeDto(String id) {
    this.id = id;
  }
}
