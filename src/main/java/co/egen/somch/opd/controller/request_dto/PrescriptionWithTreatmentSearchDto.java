package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import co.egen.somch.common.enums.opd_service.PrescriptionType;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Accessors(chain = true)
public class PrescriptionWithTreatmentSearchDto extends SearchDto {

  private String id;

  private String patientId;
  private String patientRegId;
  private List<String> patientRegIdList;

  private Boolean hasTreatmentFlag;

  private Boolean enabled;
}
