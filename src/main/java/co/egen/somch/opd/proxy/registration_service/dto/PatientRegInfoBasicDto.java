package co.egen.somch.opd.proxy.registration_service.dto;

import co.egen.somch.opd.enums.PatientRelationTypeEnum;
import co.egen.somch.opd.enums.PatientTypeEnum;
import co.egen.somch.opd.enums.RegistrationTypeEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

@Getter
@Setter
@ToString
public class PatientRegInfoBasicDto {

  private String patientRegId;

  @NotBlank(message = "patient name must not be blank")
  @Size(min = 2, message = "must be greater then 2 letter")
  private String patientName;

  @NotBlank(message = "date of birth must not be blank")
  @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$",
    message = "date of birth must be in format yyyy-MM-dd")
  private String dob;

  //@NotNull(message = "age must not be null")
  //@Min(value = 0, message = "can not be less then zero")
  //@Max(value = 150, message = "can not be greater then 150")
  private Integer ageInDay;
  private Integer ageInMonth;
  private Integer ageInYear;

  @NotBlank(message = "gender id must not be blank")
  private String genderId;
  @NotBlank(message = "gender name must not be blank")
  private String genderName;

  private String bloodGroupId;
  private String bloodGroupName;

  private String nationalId;

  private String maritalStatusId;
  private String maritalStatusName;

  private String govtIdType;

  @NotNull
  @Enumerated(EnumType.STRING)
  private PatientTypeEnum patientTypeEnumKey;
  private String patientTypeEnumValue;

  @NotNull
  @Enumerated(EnumType.STRING)
  private RegistrationTypeEnum registrationTypeEnumKey;
  private String registrationTypeEnumValue;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  protected LocalDateTime registrationDate;

  private String profileImageFileId;

  @NotNull
  @Enumerated(EnumType.STRING)
  private PatientRelationTypeEnum patientRelationTypeEnumKey;
  private String patientRelationTypeEnumValue;

  private Boolean privilegedPatientApproved;
}
