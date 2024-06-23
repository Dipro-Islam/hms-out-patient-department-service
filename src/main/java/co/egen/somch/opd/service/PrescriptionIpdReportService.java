package co.egen.somch.opd.service;

import co.egen.somch.common.dto.clinical_service.OtMedicationDto;
import co.egen.somch.common.dto.clinical_service.OtRequisitionDto;
import co.egen.somch.common.dto.clinical_service.OtherServiceRequestDto;
import co.egen.somch.common.dto.clinical_service.PatientAdmissionInfoDto;
import co.egen.somch.common.dto.clinical_service.request_dto.OtRequisitionSearchDto;
import co.egen.somch.common.dto.clinical_service.request_dto.PatientAdmissionInfoSearchDto;
import co.egen.somch.common.dto.opd_service.PrescriptionChronicDiseaseDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.dto.opd_service.request_dto.PrescriptionSearchDto;
import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.enums.clinical_service.OtMedicationTypeEnum;
import co.egen.somch.common.enums.opd_service.DiagnosisType;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.dto.prescription_report.PrescriptionLabelReportDto;
import co.egen.somch.opd.proxy.clinical_service.support.ClinicalSupport;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.service.common.ReportResourceService;
import co.egen.somch.opd.service.enums.ReportResourceEnum;
import co.egen.somch.opd.service.validator.PrescriptionIpdReportValidatorService;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.AgeUtil.AGE_SHORT_FORMATTER;
import static co.egen.somch.common.utill.AgeUtil.getAge;
import static co.egen.somch.common.utill.DateUtility.getDate;
import static co.egen.somch.common.utill.DateUtility.today;
import static co.egen.somch.opd.service.PrescriptionReportUtil.*;
import static co.egen.somch.opd.service.PrescriptionReportUtil.putMedicineListValue;

@Service
@RequiredArgsConstructor
public class PrescriptionIpdReportService {

  private final ReportResourceService reportResourceService;
  private final PrescriptionService prescriptionService;
  private final RegistrationSupport registrationSupport;
  private final ClinicalSupport clinicalSupport;
  private final PrescriptionIpdReportValidatorService prescriptionIpdReportValidatorService;
  private Function<String, InputStream> function = this.getClass()::getResourceAsStream;

  public byte[] printIpdPrescription(String id) throws Exception {
    InputStream reportFile = function.apply("/reports/jrxml/ipd_general_prescriptionV1.jrxml");
    PrescriptionDto prescriptionDto = prescriptionService.getOnePrescription(new PrescriptionSearchDto().setId(id).setEnabled(true));
    PatientRegInfoDto patientRegInfoDto = registrationSupport.getPatientRegInfo(PatientRegistrationSearch.builder()
      .patientRegId(prescriptionDto.getPatientRegId())
      .build());
    EmployeeDto employeeDto = registrationSupport.getEmployeeById(prescriptionDto.getPrescribedById());
    var params = new HashMap<String, Object>();
    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("rxLogo", reportResourceService.getResource(ReportResourceEnum.RX_LOGO));
    params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());
    params.put("signatory", employeeDto.getSignatory());
    params.put("healthId", prescriptionDto.getDghsHealthId());
    params.put("patientRegId", prescriptionDto.getPatientRegId());
    params.put("patientName", prescriptionDto.getPatientName());
    params.put("coName", patientRegInfoDto.getPatientRegInfoCoDto().getCoName());
    params.put("departmentName", prescriptionDto.getDepartmentName());
    params.put("prescriptionId", prescriptionDto.getPrescriptionNcId());
    params.put("visitDateTime", DateUtility.getStringFromDateTime(prescriptionDto.getPrescriptionDate(), "dd/MM/yyyy hh:mm a"));
    params.put("gender", patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName());
    params.put("age", getAge(getDate(patientRegInfoDto.getPatientRegInfoBasicDto().getDob()), today(), AGE_SHORT_FORMATTER));
    params.put("referredHospital", prescriptionDto.getReferredHospitalName());
    params.put("referredDoctor", StringUtils.capitalize(prescriptionDto.getReferredDoctorName()));
    params.put("referredDepartment", formatReferredDepartment(prescriptionDto));
    params.put("noteOrExamination", capitalizeSentenceCase(prescriptionDto.getNote()));
    params.put("clinicalName", prescriptionDto.getClinicalName());
    params.put("medicoLegalName", prescriptionDto.getMedicoLegalName());
    params.put("deathName", prescriptionDto.getDeathTypeEnumValue());
    params.put("isPoliceCase", prescriptionDto.getPoliceCaseFlag());
    params.put("policeCaseReason", StringUtils.isNotEmpty(prescriptionDto.getPoliceCaseReason()) ? prescriptionDto.getPoliceCaseReason() : null);
    params.put("chiefComplaintList", new JRBeanCollectionDataSource(putChiefComplaintListValue(prescriptionDto)));
    params.put("pastHistoryList", new JRBeanCollectionDataSource(putPastHistoryListValue(prescriptionDto)));
    params.put("chronicDiseaseList", new JRBeanCollectionDataSource(putChronicDiseaseListValue(prescriptionDto)));
    params.put("allergyList", new JRBeanCollectionDataSource(putAllergyListValue(prescriptionDto)));
    params.put("vitalList", new JRBeanCollectionDataSource(putVitalListValue(prescriptionDto)));
    params.put("investigationPathologyList", new JRBeanCollectionDataSource(putInvestigationPathologyListValue(prescriptionDto)));
    params.put("investigationRadiologyList", new JRBeanCollectionDataSource(putInvestigationRadiologyListValue(prescriptionDto)));
    params.put("investigationFindingsList", new JRBeanCollectionDataSource(putInvestigationFindingsListValue(prescriptionDto)));
    params.put("diagnosisList", new JRBeanCollectionDataSource(putDiagnosisListValue(prescriptionDto)));
    params.put("provisionalDiagnosisList", new JRBeanCollectionDataSource(putDiagnosisListValue(prescriptionDto, DiagnosisType.PROVISIONAL)));
    params.put("finalDiagnosisList", new JRBeanCollectionDataSource(putDiagnosisListValue(prescriptionDto, DiagnosisType.FINAL)));
    params.put("procedureList", new JRBeanCollectionDataSource(putProcedureListValue(prescriptionDto)));
    params.put("adviceList", new JRBeanCollectionDataSource(putAdviceListValue(prescriptionDto)));
    String disposal = putDisposalValue(prescriptionDto);
    params.put("disposal", StringUtils.isNotEmpty(disposal) ? disposal : null);
    params.put("admissionRequestDepartment", PrescriptionReportUtil.getAdmissionRequestDepartmentName(prescriptionDto));
    params.put("followupDate", putFollowupValue(prescriptionDto));
    params.put("medicalHistoryList", new JRBeanCollectionDataSource(getPrescriptionMedicalHistoryList(prescriptionDto)));
    params.put("physicalExaminationList", new JRBeanCollectionDataSource(getPrescriptionPhysicalExaminationList(prescriptionDto)));
    params.put("historyList", new JRBeanCollectionDataSource(putHistoryListValue(prescriptionDto)));
    params.put("medicinesList", new JRBeanCollectionDataSource(putMedicineListValue(prescriptionDto)));
    params.put("dietName", PrescriptionReportUtil.getDietText(prescriptionDto));
    params.put("otDepartment", PrescriptionReportUtil.getOtSetupName(prescriptionDto));
    params.put("proposedOtDate", PrescriptionReportUtil.getProposedOtDate(prescriptionDto));
    params.put("ipdTransferDepartment", PrescriptionReportUtil.getIpdTransferRequestDepartmentNameTo(prescriptionDto));
    params.put("ipdTransferWard", PrescriptionReportUtil.getIpdTransferRequestWardNameTo(prescriptionDto));
    JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
    JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());
    return JasperExportManager.exportReportToPdf(jasperPrint);
  }

  public byte[] printDischargeSummaryReport(String id) throws Exception {
    InputStream reportFile = function.apply("/reports/jrxml/ipd_discharge_summary_reportV1.jrxml");
    PrescriptionDto prescriptionDto = prescriptionService.getOnePrescription(new PrescriptionSearchDto().setId(id).setEnabled(true));
    PatientRegInfoDto patientRegInfoDto = registrationSupport.getPatientRegInfo(PatientRegistrationSearch.builder()
      .patientRegId(prescriptionDto.getPatientRegId())
      .build());
    PatientAdmissionInfoDto patientAdmissionInfoDto = clinicalSupport.getOneAdmissionInfoByPatient(
      new PatientAdmissionInfoSearchDto().setPatientId(prescriptionDto.getPatientId()));
    List<OtRequisitionDto> otRequisitionDtoList = clinicalSupport
      .searchWithMedication(OtRequisitionSearchDto.builder().admissionId(patientAdmissionInfoDto.getId()).build());
    Optional<OtRequisitionDto> otRequisitionDtoOpt = otRequisitionDtoList.stream().findFirst();
    EmployeeDto employeeDto = registrationSupport.getEmployeeById(prescriptionDto.getPrescribedById());
    var params = new HashMap<String, Object>();
    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());
    params.put("signatory", employeeDto.getSignatory());
    params.put("prescriptionId", prescriptionDto.getPrescriptionNcId());
    params.put("patientRegId", prescriptionDto.getPatientRegId());
    params.put("patientName", prescriptionDto.getPatientName());
    params.put("age", getAge(getDate(patientRegInfoDto.getPatientRegInfoBasicDto().getDob()), today(), AGE_SHORT_FORMATTER));
    params.put("gender", patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName());
    params.put("bloodGroup", patientRegInfoDto.getPatientRegInfoBasicDto().getBloodGroupName());
    params.put("mobileNo", patientRegInfoDto.getPatientRegInfoContactDto().getPhoneNumber());
    params.put("admissionNcId", patientAdmissionInfoDto.getAdmissionNcId());
    params.put("admissionDate", DateUtility.formatDate(patientAdmissionInfoDto.getAdmissionDateTime().toLocalDate()));
    params.put("departmentName", patientAdmissionInfoDto.getDepartmentName());
    params.put("wardNo", patientAdmissionInfoDto.getWardName());
    params.put("bedNo", patientAdmissionInfoDto.getBedName());
    params.put("doctorName", prescriptionDto.getPrescribedByName());
    params.put("diagnosis", putDiagnosisListValue(prescriptionDto).stream().map(PrescriptionLabelReportDto::getText).collect(Collectors.joining(", ")));
    params.put("dischargeType", prescriptionDto.getDischargeTypeEnumValue());
    params.put("diseases", getDiseases(prescriptionDto));
    params.put("examinationFindings", prescriptionDto.getGeneralExamination());
    params.put("dischargeNote", prescriptionDto.getDischargeNote());
    params.put("chiefComplaintList", new JRBeanCollectionDataSource(putChiefComplaintListValue(prescriptionDto)));
    params.put("pastHistoryList", new JRBeanCollectionDataSource(putPastHistoryListValue(prescriptionDto)));
    params.put("investigationPathologyList", new JRBeanCollectionDataSource(getInvestigationPathologyList(prescriptionDto)));
    params.put("investigationRadiologyList", new JRBeanCollectionDataSource(getInvestigationRadiologyList(prescriptionDto)));
    params.put("investigationFindingsList", new JRBeanCollectionDataSource(putInvestigationFindingsListValue(prescriptionDto)));
    otRequisitionDtoOpt.ifPresent(otRequisitionDto -> {
      params.put("preOtBn", prescriptionIpdReportValidatorService.validateAndReturnPreOtBn(otRequisitionDto));
      params.put("preOtWn", prescriptionIpdReportValidatorService.validateAndReturnPreOtWn(otRequisitionDto));
      params.put("preOtRn", prescriptionIpdReportValidatorService.validateAndReturnPreOtRn(otRequisitionDto));
      params.put("preOtDx", prescriptionIpdReportValidatorService.validateAndReturnPreOtDx(otRequisitionDto));
      params.put("preOtInstructionNpo", prescriptionIpdReportValidatorService.validateAndReturnPreOtNpo(otRequisitionDto));
      params.put("preOtInstructionCleanAndShave", prescriptionIpdReportValidatorService.validateAndReturnPreOtCleanAndShave(otRequisitionDto));
      params.put("preOtInstructionPreOtBath", prescriptionIpdReportValidatorService.validateAndReturnPreOtBath(otRequisitionDto));
      params.put("preOtMedicationList", new JRBeanCollectionDataSource(prescriptionIpdReportValidatorService.validateAndReturnPreOtMedicationList(otRequisitionDto)));
      params.put("postOtNbm", prescriptionIpdReportValidatorService.validateAndReturnNmbPostOperativeOrder(otRequisitionDto));
      params.put("postOtInhalation", prescriptionIpdReportValidatorService.validateAndReturnInhalationPostOperativeOrder(otRequisitionDto));
      params.put("postOpSuction", prescriptionIpdReportValidatorService.validateAndReturnOpSuctionPostOperativeOrder(otRequisitionDto));
      params.put("postNgSuction", prescriptionIpdReportValidatorService.validateAndReturnNgSuctionPostOperativeOrder(otRequisitionDto));
      params.put("postOtMedicationList", new JRBeanCollectionDataSource(prescriptionIpdReportValidatorService.validateAndReturnPostOtMedicationList(otRequisitionDto)));
    });
    params.put("medicinesList", new JRBeanCollectionDataSource(putMedicineListValue(prescriptionDto)));
    params.put("adviceList", new JRBeanCollectionDataSource(putAdviceListValue(prescriptionDto)));
    params.put("disposal", putDisposalValue(prescriptionDto));
    params.put("followupDate", putFollowupValue(prescriptionDto));
    params.put("followupNote", prescriptionDto.getNote());
    params.put("lifeStyles", prescriptionDto.getLifeStyle());
    JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
    JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());
    return JasperExportManager.exportReportToPdf(jasperPrint);
  }

  public static String getDiseases(PrescriptionDto prescriptionDto) {
    if (CollectionUtils.isEmpty(prescriptionDto.getPrescriptionChronicDiseaseDtoList())) {
      return "";
    }
    return prescriptionDto.getPrescriptionChronicDiseaseDtoList().stream()
      .map(PrescriptionChronicDiseaseDto::getOpdLookupDetailName)
      .collect(Collectors.joining(", "));
  }

}
