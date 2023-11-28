package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import co.egen.somch.common.dto.registration_service.PrintTypeEnum;
import co.egen.somch.common.enums.LanguageEnum;
import co.egen.somch.common.enums.opd_service.AppointmentStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Accessors(chain = true)
public class DoctorQueueDisplaySearchDto extends SearchDto {

  private String id;
  private String patientId;
  private String patientName;

  private String doctorId;
  private String doctorName;

  private String roomId;
  private String roomName;
  private String searchTerm;

  private String doctorComputerIp;
  private String queueDisplayId;

  private String device_ip;  // for DoctorQueueDisplayForEslController

}
