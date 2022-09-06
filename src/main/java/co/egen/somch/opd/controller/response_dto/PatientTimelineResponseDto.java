package co.egen.somch.opd.controller.response_dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PatientTimelineResponseDto {
  private LocalDate date;
  private String event;
  private String id;
}
