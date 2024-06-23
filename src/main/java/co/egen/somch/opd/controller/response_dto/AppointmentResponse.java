package co.egen.somch.opd.controller.response_dto;

import co.egen.somch.common.dto.opd_service.ReferredAppointmentInfoDto;
import co.egen.somch.common.enums.registration_service.PatientRelationTypeEnum;
import co.egen.somch.common.enums.registration_service.PatientTypeEnum;
import co.egen.somch.common.enums.registration_service.RegistrationTypeEnum;
import co.egen.somch.common.dto.opd_service.TicketDto;
import co.egen.somch.common.enums.opd_service.AppointmentStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class AppointmentResponse {

    private String id;
    private String appointmentNcId;
    private Integer serialNo;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate appointmentDate;

    @Enumerated(EnumType.STRING)
    private AppointmentStatus appointmentStatus;

    private TicketDto ticket;
    private String ticketId;
    private String ticketNcId;

    private String departmentId;
    private String departmentName;
    private String doctorId;
    private String doctorName;
    private String roomId;
    private String roomName;

    private String userInputForChiefComplaint;
    private String opdLookupDetailIdForChiefComplaint;
    private String opdLookupDetailNameForChiefComplaint;
    private String opdLookupDetailNcIdForChiefComplaint;

    private String priorityId;
    private String priorityDetail;
    private ReferredAppointmentInfoDto referredAppointmentInfoDto;
    private String referredAppointmentInfoDtoId;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdDate;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime lastModifiedDate;

    //patient info
    private String dghsHealthId;
    private String patientId;
    private String patientRegId;
    private String patientName;
    private String phoneNumber;
    private String dob;
    private String genderId;
    private String genderName;
    private String bloodGroupId;
    private String bloodGroupName;
    private String profileImageFileId;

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
    private LocalDateTime prescribedAt;
    private String prescribedById;
    private String prescribedByName;

    private String referenceReferredAppointmentId;

    private String dghsHealthId;

}
