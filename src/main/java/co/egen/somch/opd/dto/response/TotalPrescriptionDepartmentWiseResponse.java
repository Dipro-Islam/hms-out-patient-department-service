package co.egen.somch.opd.dto.response;

import co.egen.somch.common.enums.registration_service.PatientTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class TotalPrescriptionDepartmentWiseResponse {

  private LocalDate startDate;
  private String startDateFormatted;
  private LocalDate endDate;
  private String endDateFormatted;
  private String departmentId;
  private String departmentName;
  private Integer totalPrescription;

}
