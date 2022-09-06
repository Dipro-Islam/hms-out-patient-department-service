package co.egen.somch.opd.ehr.controller.response_dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PatientTimelineResponseDto {
  private LocalDateTime createdDate;
  private String event;
  private String id;
}
