package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.dto.opd_service.request_dto.PrescriptionSearchDto;
import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.enums.opd_service.DiagnosisType;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.service.common.ReportResourceService;
import co.egen.somch.opd.service.enums.ReportResourceEnum;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Objects;
import java.util.function.Function;

import static co.egen.somch.common.utill.AgeUtil.AGE_SHORT_FORMATTER;
import static co.egen.somch.common.utill.AgeUtil.getAge;
import static co.egen.somch.common.utill.DateUtility.getDate;
import static co.egen.somch.common.utill.DateUtility.today;
import static co.egen.somch.opd.service.PrescriptionReportUtil.*;

@Service
@RequiredArgsConstructor
public class PrescriptionEyeReportService {

    private final ReportResourceService reportResourceService;
    private final PrescriptionService prescriptionService;
    private final RegistrationSupport registrationSupport;
    private Function<String, InputStream> function = this.getClass()::getResourceAsStream;

    public byte[] printEyePrescription(String id) throws Exception {
        InputStream reportFile = this.function.apply("/reports/jrxml/eye_prescriptionPart1V1.jrxml");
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
        params.put("followupDate", LocalDate.now().toString());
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
        params.put("rightOphthalmologyDtoList", new JRBeanCollectionDataSource(putRightOphthalmologyExaminationValue(prescriptionDto.getPrescriptionEyeDto())));
        params.put("leftOphthalmologyDtoList", new JRBeanCollectionDataSource(putLeftOphthalmologyExaminationValue(prescriptionDto.getPrescriptionEyeDto())));
        params.put("rightOcularExaminationList", new JRBeanCollectionDataSource(putRightOcularExaminationList(prescriptionDto.getPrescriptionEyeDto())));
        params.put("leftOcularExaminationList", new JRBeanCollectionDataSource(putLeftOcularExaminationList(prescriptionDto.getPrescriptionEyeDto())));
        params.put("ocularExaminationRemarksList", new JRBeanCollectionDataSource(getOcularExaminationRemarksList(prescriptionDto.getPrescriptionEyeDto())));
        params.put("ocularSpectacleUseHistory", Objects.nonNull(prescriptionDto.getPrescriptionEyeDto()) ? prescriptionDto.getPrescriptionEyeDto().getOcularSpectacleUseHistory() : null);
        params.put("ocularEyeExam", Objects.nonNull(prescriptionDto.getPrescriptionEyeDto()) ? prescriptionDto.getPrescriptionEyeDto().getOcularEyeExam() : null);
        params.put("ocularRemarks", Objects.nonNull(prescriptionDto.getPrescriptionEyeDto()) ? prescriptionDto.getPrescriptionEyeDto().getOcularRemarks() : null);
        params.put("ipdTransferDepartment", PrescriptionReportUtil.getIpdTransferRequestDepartmentNameTo(prescriptionDto));
        JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());
        return JasperExportManager.exportReportToPdf(jasperPrint);
    }

}
