package co.egen.somch.opd.service;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.opd.proxy.registration_service.dto.EmployeeDepartmentProjection;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.service.common.ReportResourceService;
import co.egen.somch.opd.service.enums.ReportResourceEnum;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PrescriptionReportService {

  private final ReportResourceService reportResourceService;
  private final PrescriptionService prescriptionService;
  private final RegistrationSupport registrationSupport;

  public byte[] printPrescriptionGeneral(String id) throws Exception {

    InputStream reportFile = this.getClass()
        .getResourceAsStream("/reports/jrxml/general_prescriptionV1.jrxml");

    PrescriptionDto prescriptionDto = prescriptionService.getPrescriptionById(id);
    PatientRegInfoDto patientRegInfoDto = registrationSupport.getPatientRegInfo(PatientRegistrationSearch.builder()
        .patientRegId(prescriptionDto.getPatientRegId())
        .build());
    EmployeeDto employeeDto = registrationSupport.getEmployeeById(prescriptionDto.getPrescribedById());
    List<EmployeeDepartmentProjection> employeeDepartmentProjectionList = registrationSupport.getAllEmployeeDepartmentByEmployeeId();
    var params = new HashMap<String, Object>();

    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("eGenerationLogo", reportResourceService.getResource(ReportResourceEnum.E_GENERATION_LOGO));
    params.put("marsLogo", reportResourceService.getResource(ReportResourceEnum.MARS_LOGO));
    params.put("serviceId", prescriptionDto.getPatientRegId());
    params.put("patientName", prescriptionDto.getPatientName());
    params.put("gender", patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName());
    params.put("ageYear", patientRegInfoDto.getPatientRegInfoBasicDto().getAgeInYear());
    params.put("ageMonth", patientRegInfoDto.getPatientRegInfoBasicDto().getAgeInMonth());
    params.put("ageDay", patientRegInfoDto.getPatientRegInfoBasicDto().getAgeInDay());
    params.put("doctorName", prescriptionDto.getPrescribedByName());
    params.put("doctorDegree1", employeeDto.getDegree1());
    params.put("doctorDegree2", employeeDto.getDegree2());
    params.put("doctorDegree3", employeeDto.getDegree3());

    for (int i = 0; i < employeeDepartmentProjectionList.size(); i++) {
      params.put("doctorDept" + (i + 1), employeeDepartmentProjectionList.get(i).getDepartmentName());
    }

    params.put("disposalName", prescriptionDto.getDisposalName());
    params.put("disposalDuration", prescriptionDto.getDisposalDuration());
    params.put("disposalDurationUnitName", prescriptionDto.getDisposalDurationUnitName());

    params.put("referredDepartment", prescriptionDto.getReferredDepartmentName());
    params.put("referredDoctor", prescriptionDto.getReferredDoctorName());
    params.put("noteOrExamination", prescriptionDto.getNote());
    params.put("followupDate", prescriptionDto.getFollowupDate());
    params.put("followupDuration", prescriptionDto.getFollowupDuration());
    params.put("followupDurationUnitName", prescriptionDto.getFollowupDurationUnitName());

    params.put("doctorChamber", "SOMCH");
    params.put("departmentName", prescriptionDto.getDepartmentName());
    params.put("prescriptionId", prescriptionDto.getPrescriptionNcId());
    params.put("visitDateTime", prescriptionDto.getPrescriptionDate().toString());

    params.put("AdviceList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionAdviceDtoList()));
    params.put("VitalList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionVitalDtoList()));
    params.put("AllergyList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionAllergyDtoList()));
    params.put("ChiefComplaintList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionChiefComplaintDtoList()));
    params.put("ChronicDiseaseList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionChronicDiseaseDtoList()));
    params.put("DiagnosisList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionDiagnosisDtoList()));
    params.put("InvestigationList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionInvestigationDtoList()));
    params.put("pastHistoryList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionPastHistoryDtoList()));
    params.put("ProcedureList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionProcedureDtoList()));
    params.put("MedicationDoseList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionMedicationDoseDtoList()));

    JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
    JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());

    return JasperExportManager.exportReportToPdf(jasperPrint);
  }


}
