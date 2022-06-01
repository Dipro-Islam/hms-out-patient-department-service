package co.egen.somch.opd.controller.response_dto;

import co.egen.somch.opd.dto.TicketDto;
import co.egen.somch.opd.enums.AppointmentStatus;
import co.egen.somch.opd.enums.PatientRelationTypeEnum;
import co.egen.somch.opd.enums.PatientTypeEnum;
import co.egen.somch.opd.enums.RegistrationTypeEnum;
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

    private String chiefComplain;
    private String priorityId;
    private String priorityDetail;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdDate;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime lastModifiedDate;

    //patient info
    private String patientRegId;
    private String patientName;
    private String phoneNumber;
    private String dob;
    private Integer ageInDay;
    private Integer ageInMonth;
    private Integer ageInYear;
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

    private String dateOfBirth;

    public String getDateOfBirth() {
        this.dateOfBirth = new StringBuilder()
                .append(ageInYear != null && ageInYear > 0 ? ageInYear + "Y " : "")
                .append(ageInMonth != null && ageInMonth > 0 ? ageInMonth + "M " : "")
                .append(ageInDay != null && ageInDay > 0 ? ageInDay + "D" : "")
                .toString();
        return dateOfBirth;
    }
}
