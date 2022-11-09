package co.egen.somch.opd.proxy.registration_service.dto;

import co.egen.somch.common.enums.registration_service.PatientTypeEnum;
import co.egen.somch.common.enums.registration_service.RegistrationTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class PatientRegistrationSearch {

  private LocalDate startDate;
  private LocalDate endDate;
  private String patientRegId;
  private String phone;
  private String bloodGroup;
  private String nid;
  private String searchTerm;
  private List<String> patientRegIdList;

  private String id;
  private List<String> idList;
  private String email;
  private String dob;
  private String patientAccountId;
  private RegistrationTypeEnum registrationTypeEnumKey;
  private PatientTypeEnum patientTypeEnumKey;
  private List<PatientTypeEnum> patientTypeEnumKeyList;
  private List<PatientTypeEnum> privilegePatientTypeList;

  private Integer page;
  private Integer size = 10;
}
