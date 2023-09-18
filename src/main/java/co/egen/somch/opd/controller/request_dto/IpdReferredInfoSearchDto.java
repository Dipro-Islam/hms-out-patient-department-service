package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class IpdReferredInfoSearchDto extends SearchDto {

  private String prescriptionId;
  private String prescriptionNcId;

  private String patientName;
  private String patientRegId;
  private String admissionId;
  private String departmentId;
  private List<String> departmentIdList;
  private String referredDepartmentId;
  private List<String> referredDepartmentIdList;
  private String wardId;
  private String ipdUnitId;
  private String bedId;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime fromDate;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime toDate;
}
