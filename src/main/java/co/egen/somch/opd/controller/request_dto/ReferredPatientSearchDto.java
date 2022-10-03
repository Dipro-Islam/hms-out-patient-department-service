package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import co.egen.somch.common.enums.opd_service.ReferredType;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ReferredPatientSearchDto extends SearchDto {
    private String id;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDate referredDateTo;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDate referredDateFrom;

    private String referredById;
    private String referredByName;
    private String fromDepartmentId;
    private String fromDepartmentName;
    private String patientId;
    private String patientRegId;
    private String patientName;
    private String toDepartmentId;
    private String toDepartmentName;
    private String referredToId;
    private String referredToName;
    private String prescriptionId;
    private String prescriptionNcId;
    private String appointmentId;
    private String appointmentNcId;
    private String ticketId;
    private String ticketNcId;
    private ReferredType referredType;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate createDateFrom;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate createDateTo;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDate lastModifiedDateFrom;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDate lastModifiedDateTo;
}
