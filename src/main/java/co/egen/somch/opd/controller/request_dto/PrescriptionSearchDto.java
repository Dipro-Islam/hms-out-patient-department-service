package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.enums.opd_service.PrescriptionStatus;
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

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate fromDate;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate toDate;

  private String prescriptionId;
  private List<String> prescriptionIdList;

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
  private String patientRegId;
  private List<String> patientRegIdList;
  private String patientName;

  private String departmentId;
  private List<String> departmentIdList;
  private String departmentName;

  private String roomId;
  private List<String> roomIdList;
  private String roomName;

  @Enumerated(EnumType.STRING)
  private PrescriptionStatus prescriptionStatus;
  @Enumerated(EnumType.STRING)
  private PrescriptionType prescriptionTypeKey;
  private String prescriptionTypeValue;
  @Enumerated(EnumType.STRING)
  private List<PrescriptionType> prescriptionTypeKeyList;
  private List<String> prescriptionTypeValueList;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate createDateFrom;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate createDateTo;

  private Boolean enabled;
}
