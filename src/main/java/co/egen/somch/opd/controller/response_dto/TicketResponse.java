package co.egen.somch.opd.controller.response_dto;

import co.egen.somch.common.enums.opd_service.TicketType;
import co.egen.somch.common.enums.registration_service.PatientRelationTypeEnum;
import co.egen.somch.common.enums.registration_service.PatientTypeEnum;
import co.egen.somch.common.enums.registration_service.RegistrationTypeEnum;
import co.egen.somch.common.dto.opd_service.AppointmentDto;
import co.egen.somch.common.enums.opd_service.TicketStatus;
import co.egen.somch.opd.dto.enums.TransactionStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class TicketResponse {

  private String id;
  private String ticketNcId;
  private Double price;
  private String departmentId;
  private String departmentName;
  private String previousDepartmentId;
  private String previousDepartmentName;

  private String userInputForChiefComplaint;
  private String opdLookupDetailIdForChiefComplaint;
  private String opdLookupDetailNameForChiefComplaint;
  private String opdLookupDetailNcIdForChiefComplaint;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate ticketDate;
  private String patientId;
  private String patientRegId;

  @Enumerated(EnumType.STRING)
  private TicketStatus ticketStatus;
  private String phoneNumber;

  private String invoiceId;
  private String invoiceNcId;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime invoiceDate;
  @Enumerated(EnumType.STRING)
  private TicketType ticketType;

  private String patientName;
  private String dob;
  private String genderId;
  private String genderName;
  private String bloodGroupId;
  private String bloodGroupName;

  @Enumerated(EnumType.STRING)
  private PatientTypeEnum patientTypeEnumKey;
  private String patientTypeEnumValue;

  @Enumerated(EnumType.STRING)
  private RegistrationTypeEnum registrationTypeEnumKey;
  private String registrationTypeEnumValue;

  @Enumerated(EnumType.STRING)
  private PatientRelationTypeEnum patientRelationTypeEnumKey;
  private String patientRelationTypeEnumValue;

  private String presentAddressDivision;
  private String presentAddressDistrict;
  private String presentAddressUpazila;
  private String presentAddress;

  private String presentDivisionId;
  private String presentDistrictId;
  private String presentUpazilaId;

  private String permanentDivisionId;
  private String permanentDistrictId;
  private String permanentUpazilaId;

  private String permanentAddressDivision;
  private String permanentAddressDistrict;
  private String permanentAddressUpazila;
  private String permanentAddress;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime createdDate;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime lastModifiedDate;

  private List<AppointmentDto> appointmentList;

  private Boolean paidFlag;

  private String onlineTransactionId;

  private TransactionStatus onlineTransactionStatus;

  private String dghsHealthId;
}
