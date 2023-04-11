package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import co.egen.somch.common.enums.opd_service.ReferredType;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ReferredAppointmentInfoSearchDto extends SearchDto {
  private String id;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate referredDateTo;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate referredDateFrom;

  private String referredById;
  private String referredByName;
  private String fromDepartmentId;
  private String fromDepartmentName;
  private String patientId;
  private String patientRegId;
  private String patientName;
  private String toDepartmentId;
  private List<String> toDepartmentIdList;
  private String toDepartmentName;
  private String referredToId;
  private String referredToName;
  private String referredToHospitalId;
  private String referredToHospitalName;
  private String prescriptionId;
  private String prescriptionNcId;
  private String appointmentId;
  private String appointmentNcId;
  private String ticketId;
  private String ticketNcId;
  private List<ReferredType> referredTypeList;
  private String searchTerm;
  private Boolean isAppointed;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate createDateFrom;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate createDateTo;

}
