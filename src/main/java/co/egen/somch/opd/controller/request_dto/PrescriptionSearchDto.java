package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.enums.opd_service.PrescriptionType;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import co.egen.somch.common.dto.SearchDto;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Accessors(chain = true)
public class PrescriptionSearchDto extends SearchDto {

  private String id;
  private List<String> idList;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate fromDate;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate toDate;

  private String prescriptionNcId;
  private List<String> prescriptionNcIdList;
  private String prescriptionNcIdSearchTerm;

  private String appointmentId;
  private String appointmentNcId;
  private List<String> appointmentNcIdList;

  private String ticketId;
  private String ticketNcId;
  private List<String> ticketNcIdList;

  private String prescribedById;
  private String prescribedByName;

  private String patientId;
  private List<String> patientIdList;
  private String patientRegId;
  private List<String> patientRegIdList;
  private String patientName;

  private String departmentId;
  private List<String> departmentIdList;
  private String departmentName;

  private String roomId;
  private List<String> roomIdList;
  private String roomName;

  private String emergencyPatientType;

  private String  medicoLegalId;
  private List<String> medicoLegalIdList;

  private String clinicalId;
  private List<String> clinicalIdList;

  @Enumerated(EnumType.STRING)
  private PrescriptionType prescriptionTypeKey;
  private String prescriptionTypeValue;

  @Enumerated(EnumType.STRING)
  private List<PrescriptionType> prescriptionTypeKeyList;
  private List<String> prescriptionTypeValueList;

  private Boolean policeCaseFlag;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate createDateFrom;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate createDateTo;

  private String createdBy;

  private Boolean enabled;
}
