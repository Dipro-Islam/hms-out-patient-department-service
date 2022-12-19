package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import co.egen.somch.opd.entity.Prescription;
import lombok.*;
import lombok.experimental.Accessors;

import javax.persistence.Column;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import java.time.LocalDate;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PrescriptionTherapySearchDto extends SearchDto {


  private String id;

  private String prescriptionId;

  private String prescriptionNcId;

  private String userInput;
  private String opdLookupDetailId;
  private String opdLookupDetailName;
  private String opdLookupDetailNcId;

  private Double durationForTherapy;
  private String durationUnitIdForTherapy;
  private String durationUnitNameForTherapy;
  private Double durationForSession;

  private String durationUnitIdForSession;
  private String durationUnitNameForSession;

  private Integer numberOfSession;


}
