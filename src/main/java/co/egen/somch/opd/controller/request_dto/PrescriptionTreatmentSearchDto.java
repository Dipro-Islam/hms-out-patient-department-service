package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.time.LocalDate;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PrescriptionTreatmentSearchDto extends SearchDto {

  private String patientRegId;
  private String patientId;
  private String admissionId;
  private LocalDate createdDateFrom;
  private LocalDate createdDateTo;
  private String  prescriptionId;
  private Boolean  continueIndicator;

  private List<String> idList;


}
