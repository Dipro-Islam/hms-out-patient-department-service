package co.egen.somch.opd.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AppointmentSummaryReportDto {

    private String departmentName;
    private String roomName;
    private Long totalPatient;
    private Long totalPrescribedPatient;
}
