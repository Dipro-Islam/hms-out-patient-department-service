package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.dto.opd_service.PrescriptionEyeDto;
import co.egen.somch.common.dto.opd_service.PrescriptionVitalDto;
import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.enums.opd_service.HeightType;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.controller.request_dto.PrescriptionSearchDto;
import co.egen.somch.opd.dto.prescription_report.PrescriptionLabelReportDto;
import co.egen.somch.opd.dto.report.PrescriptionDentalTreatmentPlanReportDto;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.service.common.ReportResourceService;
import co.egen.somch.opd.service.enums.ReportResourceEnum;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.AgeUtil.AGE_SHORT_FORMATTER;
import static co.egen.somch.common.utill.AgeUtil.getAge;
import static co.egen.somch.common.utill.DateUtility.*;

@Service
@RequiredArgsConstructor
public class PrescriptionReportService {
    private final ReportResourceService reportResourceService;
    private final PrescriptionService prescriptionService;
    private final RegistrationSupport registrationSupport;
    private static final DecimalFormat df = new DecimalFormat("0.00");
    private Function<String, InputStream> function = this.getClass()::getResourceAsStream;

    public byte[] printGeneralPrescription(String id) throws Exception {

        InputStream reportFile = function.apply("/reports/jrxml/opd_general_prescriptionV1.jrxml");

        PrescriptionDto prescriptionDto = prescriptionService.getOnePrescription(new PrescriptionSearchDto().setId(id).setEnabled(true));
        PatientRegInfoDto patientRegInfoDto = registrationSupport.getPatientRegInfo(PatientRegistrationSearch.builder()
                .patientRegId(prescriptionDto.getPatientRegId())
                .build());

        EmployeeDto employeeDto = registrationSupport.getEmployeeById(prescriptionDto.getPrescribedById());

        var params = new HashMap<String, Object>();

        params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
        params.put("eGenerationLogo", reportResourceService.getResource(ReportResourceEnum.E_GENERATION_LOGO));
        params.put("marsLogo", reportResourceService.getResource(ReportResourceEnum.MARS_LOGO));
        params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());
        params.put("signatory", employeeDto.getSignatory());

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
        params.put("referredDepartment", StringUtils.capitalize(prescriptionDto.getReferredDepartmentName()));
        params.put("noteOrExamination", capitalizeSentenceCase(prescriptionDto.getNote()));

        params.put("clinicalName", prescriptionDto.getClinicalName());
        params.put("medicoLegalName", prescriptionDto.getMedicoLegalName());
        params.put("deathName", prescriptionDto.getDeathName());
        params.put("isPoliceCase", prescriptionDto.getPoliceCaseFlag());
        params.put("policeCaseReason", StringUtils.isNotEmpty(prescriptionDto.getPoliceCaseReason()) ? prescriptionDto.getPoliceCaseReason() : null);

        //todo: has to be mapped by Mahua Apu
        params.put("chiefComplaintList", new JRBeanCollectionDataSource(putChiefComplaintListValue(prescriptionDto)));
        params.put("pastHistoryList", new JRBeanCollectionDataSource(putPastHistoryListValue(prescriptionDto)));
        params.put("chronicDiseaseList", new JRBeanCollectionDataSource(putChronicDiseaseListValue(prescriptionDto)));
        params.put("allergyList", new JRBeanCollectionDataSource(putAllergyListValue(prescriptionDto)));
        params.put("vitalList", new JRBeanCollectionDataSource(putVitalListValue(prescriptionDto)));
        params.put("investigationPathologyList", new JRBeanCollectionDataSource(putInvestigationPathologyListValue(prescriptionDto)));
        params.put("investigationRadiologyList", new JRBeanCollectionDataSource(putInvestigationRadiologyListValue(prescriptionDto)));
        params.put("investigationFindingsList", new JRBeanCollectionDataSource(putInvestigationFindingsListValue(prescriptionDto)));
        params.put("diagnosisList", new JRBeanCollectionDataSource(putDiagnosisListValue(prescriptionDto)));
        params.put("procedureList", new JRBeanCollectionDataSource(putProcedureListValue(prescriptionDto)));
        params.put("adviceList", new JRBeanCollectionDataSource(putAdviceListValue(prescriptionDto)));
        String disposal = putDisposalValue(prescriptionDto);
        params.put("disposal", StringUtils.isNotEmpty(disposal) ? disposal : null);
        params.put("followupDate", putFollowupValue(prescriptionDto));
        params.put("historyList", new JRBeanCollectionDataSource(putHistoryListValue(prescriptionDto)));
        params.put("medicinesList", new JRBeanCollectionDataSource(putMedicineListValue(prescriptionDto)));

        JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }

    public byte[] printEmergencyPrescription(String id) throws Exception {

        InputStream reportFile = function.apply("/reports/jrxml/emergency_prescriptionV1.jrxml");

        PrescriptionDto prescriptionDto = prescriptionService.getOnePrescription(new PrescriptionSearchDto().setId(id).setEnabled(true));
        PatientRegInfoDto patientRegInfoDto = registrationSupport.getPatientRegInfo(PatientRegistrationSearch.builder()
                .patientRegId(prescriptionDto.getPatientRegId())
                .build());

        EmployeeDto employeeDto = registrationSupport.getEmployeeById(prescriptionDto.getPrescribedById());

        var params = new HashMap<String, Object>();

        params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
        params.put("eGenerationLogo", reportResourceService.getResource(ReportResourceEnum.E_GENERATION_LOGO));
        params.put("marsLogo", reportResourceService.getResource(ReportResourceEnum.MARS_LOGO));
        params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());
        params.put("signatory", employeeDto.getSignatory());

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
        params.put("referredDepartment", StringUtils.capitalize(prescriptionDto.getReferredDepartmentName()));
        params.put("noteOrExamination", capitalizeSentenceCase(prescriptionDto.getNote()));

        params.put("clinicalName", prescriptionDto.getClinicalName());
        params.put("medicoLegalName", prescriptionDto.getMedicoLegalName());
        params.put("deathName", prescriptionDto.getDeathName());
        params.put("isPoliceCase", prescriptionDto.getPoliceCaseFlag());
        params.put("policeCaseReason", StringUtils.isNotEmpty(prescriptionDto.getPoliceCaseReason()) ? prescriptionDto.getPoliceCaseReason() : null);

        //todo: has to be mapped by Mahua Apu
        params.put("chiefComplaintList", new JRBeanCollectionDataSource(putChiefComplaintListValue(prescriptionDto)));
        params.put("pastHistoryList", new JRBeanCollectionDataSource(putPastHistoryListValue(prescriptionDto)));
        params.put("chronicDiseaseList", new JRBeanCollectionDataSource(putChronicDiseaseListValue(prescriptionDto)));
        params.put("allergyList", new JRBeanCollectionDataSource(putAllergyListValue(prescriptionDto)));
        params.put("vitalList", new JRBeanCollectionDataSource(putVitalListValue(prescriptionDto)));
        params.put("investigationPathologyList", new JRBeanCollectionDataSource(putInvestigationPathologyListValue(prescriptionDto)));
        params.put("investigationRadiologyList", new JRBeanCollectionDataSource(putInvestigationRadiologyListValue(prescriptionDto)));
        params.put("investigationFindingsList", new JRBeanCollectionDataSource(putInvestigationFindingsListValue(prescriptionDto)));
        params.put("diagnosisList", new JRBeanCollectionDataSource(putDiagnosisListValue(prescriptionDto)));
        params.put("procedureList", new JRBeanCollectionDataSource(putProcedureListValue(prescriptionDto)));
        params.put("adviceList", new JRBeanCollectionDataSource(putAdviceListValue(prescriptionDto)));
        String disposal = putDisposalValue(prescriptionDto);
        params.put("disposal", StringUtils.isNotEmpty(disposal) ? disposal : null);
        params.put("followupDate", putFollowupValue(prescriptionDto));
        params.put("historyList", new JRBeanCollectionDataSource(putHistoryListValue(prescriptionDto)));
        params.put("medicinesList", new JRBeanCollectionDataSource(putMedicineListValue(prescriptionDto)));


        JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }

    public byte[] printEyePrescription(String id) throws Exception {

        InputStream reportFile = this.function.apply("/reports/jrxml/eye_prescriptionPart1V1.jrxml");

        PrescriptionDto prescriptionDto = prescriptionService.getOnePrescription(new PrescriptionSearchDto().setId(id).setEnabled(true));
        PatientRegInfoDto patientRegInfoDto = registrationSupport.getPatientRegInfo(PatientRegistrationSearch.builder()
                .patientRegId(prescriptionDto.getPatientRegId())
                .build());

        EmployeeDto employeeDto = registrationSupport.getEmployeeById(prescriptionDto.getPrescribedById());

        var params = new HashMap<String, Object>();

        params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
        params.put("eGenerationLogo", reportResourceService.getResource(ReportResourceEnum.E_GENERATION_LOGO));
        params.put("marsLogo", reportResourceService.getResource(ReportResourceEnum.MARS_LOGO));
        params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());
        params.put("signatory", employeeDto.getSignatory());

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
        params.put("referredDepartment", StringUtils.capitalize(prescriptionDto.getReferredDepartmentName()));
        params.put("noteOrExamination", capitalizeSentenceCase(prescriptionDto.getNote()));

        params.put("clinicalName", prescriptionDto.getClinicalName());
        params.put("medicoLegalName", prescriptionDto.getMedicoLegalName());
        params.put("deathName", prescriptionDto.getDeathName());
        params.put("isPoliceCase", prescriptionDto.getPoliceCaseFlag());
        params.put("policeCaseReason", StringUtils.isNotEmpty(prescriptionDto.getPoliceCaseReason()) ? prescriptionDto.getPoliceCaseReason() : null);
        params.put("followupDate", LocalDate.now().toString());

        //todo: has to be mapped by Mahua Apu
        params.put("chiefComplaintList", new JRBeanCollectionDataSource(putChiefComplaintListValue(prescriptionDto)));
        params.put("pastHistoryList", new JRBeanCollectionDataSource(putPastHistoryListValue(prescriptionDto)));
        params.put("chronicDiseaseList", new JRBeanCollectionDataSource(putChronicDiseaseListValue(prescriptionDto)));
        params.put("allergyList", new JRBeanCollectionDataSource(putAllergyListValue(prescriptionDto)));
        params.put("vitalList", new JRBeanCollectionDataSource(putVitalListValue(prescriptionDto)));
        params.put("investigationPathologyList", new JRBeanCollectionDataSource(putInvestigationPathologyListValue(prescriptionDto)));
        params.put("investigationRadiologyList", new JRBeanCollectionDataSource(putInvestigationRadiologyListValue(prescriptionDto)));
        params.put("investigationFindingsList", new JRBeanCollectionDataSource(putInvestigationFindingsListValue(prescriptionDto)));
        params.put("diagnosisList", new JRBeanCollectionDataSource(putDiagnosisListValue(prescriptionDto)));
        params.put("procedureList", new JRBeanCollectionDataSource(putProcedureListValue(prescriptionDto)));
        params.put("adviceList", new JRBeanCollectionDataSource(putAdviceListValue(prescriptionDto)));
        String disposal = putDisposalValue(prescriptionDto);
        params.put("disposal", StringUtils.isNotEmpty(disposal) ? disposal : null);
        params.put("followupDate", putFollowupValue(prescriptionDto));
        params.put("historyList", new JRBeanCollectionDataSource(putHistoryListValue(prescriptionDto)));
        params.put("medicinesList", new JRBeanCollectionDataSource(putMedicineListValue(prescriptionDto)));

        params.put("rightOphthalmologyDtoList", new JRBeanCollectionDataSource(putRightOphthalmologyExaminationValue(prescriptionDto.getPrescriptionEyeDto())));
        params.put("leftOphthalmologyDtoList", new JRBeanCollectionDataSource(putLeftOphthalmologyExaminationValue(prescriptionDto.getPrescriptionEyeDto())));

        JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }

    public byte[] printEyePrescriptionSpectacles(String id) throws Exception {

        InputStream reportFile = this.getClass().getResourceAsStream("/reports/jrxml/eye_prescriptionPart2V1.jrxml");

        PrescriptionDto prescriptionDto = prescriptionService.getOnePrescription(new PrescriptionSearchDto().setId(id).setEnabled(true));
        PatientRegInfoDto patientRegInfoDto = registrationSupport.getPatientRegInfo(PatientRegistrationSearch.builder()
                .patientRegId(prescriptionDto.getPatientRegId())
                .build());

        EmployeeDto employeeDto = registrationSupport.getEmployeeById(prescriptionDto.getPrescribedById());

        var params = new HashMap<String, Object>();

        params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
        params.put("eGenerationLogo", reportResourceService.getResource(ReportResourceEnum.E_GENERATION_LOGO));
        params.put("marsLogo", reportResourceService.getResource(ReportResourceEnum.MARS_LOGO));
        params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());
        params.put("serviceId", prescriptionDto.getPatientRegId());
        params.put("patientName", prescriptionDto.getPatientName());
        params.put("coName", patientRegInfoDto.getPatientRegInfoCoDto().getCoName());
        params.put("gender", patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName());
        params.put("age", getAge(getDate(patientRegInfoDto.getPatientRegInfoBasicDto().getDob()), today(), AGE_SHORT_FORMATTER));
        params.put("signatory", employeeDto.getSignatory());
        params.put("departmentName", prescriptionDto.getDepartmentName());
        params.put("prescriptionId", prescriptionDto.getPrescriptionNcId());
        params.put("visitDateTime", DateUtility.getStringFromDateTime(prescriptionDto.getPrescriptionDate(), "dd/MM/yyyy hh:mm a"));
        params.put("prescriptionEyeDto", prescriptionDto.getPrescriptionEyeDto());

        params.put("rightSphDv", prescriptionDto.getPrescriptionEyeDto().getRightSphDv());
        params.put("rightSphNv", prescriptionDto.getPrescriptionEyeDto().getRightSphNv());
        params.put("rightCylDv", prescriptionDto.getPrescriptionEyeDto().getRightCylDv());
        params.put("rightCylNv", prescriptionDto.getPrescriptionEyeDto().getRightCylNv());
        params.put("rightAxisDv", prescriptionDto.getPrescriptionEyeDto().getRightAxisDv());
        params.put("rightAxisNv", prescriptionDto.getPrescriptionEyeDto().getRightAxisNv());
        params.put("rightVaDv", prescriptionDto.getPrescriptionEyeDto().getRightVaDv());
        params.put("rightVaNv", prescriptionDto.getPrescriptionEyeDto().getRightVaNv());

        params.put("leftSphDv", prescriptionDto.getPrescriptionEyeDto().getLeftSphDv());
        params.put("leftSphNv", prescriptionDto.getPrescriptionEyeDto().getLeftSphNv());
        params.put("leftCylDv", prescriptionDto.getPrescriptionEyeDto().getLeftCylDv());
        params.put("leftCylNv", prescriptionDto.getPrescriptionEyeDto().getLeftCylNv());
        params.put("leftAxisDv", prescriptionDto.getPrescriptionEyeDto().getLeftAxisDv());
        params.put("leftAxisNv", prescriptionDto.getPrescriptionEyeDto().getLeftAxisNv());
        params.put("leftVaDv", prescriptionDto.getPrescriptionEyeDto().getLeftVaDv());
        params.put("leftVaNv", prescriptionDto.getPrescriptionEyeDto().getLeftVaNv());

        params.put("additionalRight", prescriptionDto.getPrescriptionEyeDto().getRightAdd());
        params.put("additionalLeft", prescriptionDto.getPrescriptionEyeDto().getLeftAdd());

        params.put("ipd", prescriptionDto.getPrescriptionEyeDto().getIPd());

        params.put("remarks", prescriptionDto.getPrescriptionEyeDto().getSpectacleRemarks());

        params.put("glassType", prescriptionDto.getPrescriptionEyeDto().getGlassTypeName());
        params.put("usageType", prescriptionDto.getPrescriptionEyeDto().getUsageTypeName());

        JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }

    public byte[] printDentalPrescription(String id) throws Exception {

        InputStream reportFile = this.getClass().getResourceAsStream("/reports/jrxml/dental_prescriptionV1.jrxml");

        PrescriptionDto prescriptionDto = prescriptionService.getOnePrescription(new PrescriptionSearchDto().setId(id).setEnabled(true));
        PatientRegInfoDto patientRegInfoDto = registrationSupport.getPatientRegInfo(PatientRegistrationSearch.builder()
                .patientRegId(prescriptionDto.getPatientRegId())
                .build());

        EmployeeDto employeeDto = registrationSupport.getEmployeeById(prescriptionDto.getPrescribedById());

        var params = new HashMap<String, Object>();

        params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
        params.put("eGenerationLogo", reportResourceService.getResource(ReportResourceEnum.E_GENERATION_LOGO));
        params.put("marsLogo", reportResourceService.getResource(ReportResourceEnum.MARS_LOGO));
        params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());
        params.put("serviceId", prescriptionDto.getPatientRegId());
        params.put("patientName", prescriptionDto.getPatientName());
        params.put("coName", patientRegInfoDto.getPatientRegInfoCoDto().getCoName());
        params.put("gender", patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName());
        params.put("signatory", employeeDto.getSignatory());

        params.put("age", getAge(getDate(patientRegInfoDto.getPatientRegInfoBasicDto().getDob()), today(), AGE_SHORT_FORMATTER));

        params.put("clinicalId", prescriptionDto.getClinicalId());
        params.put("clinicalName", prescriptionDto.getClinicalName());
        params.put("medicoLegalId", prescriptionDto.getMedicoLegalId());
        params.put("medicoLegalName", prescriptionDto.getMedicoLegalName());
        params.put("deathId", prescriptionDto.getDeathId());
        params.put("deathName", prescriptionDto.getDeathName());
        params.put("isPoliceCase", prescriptionDto.getPoliceCaseFlag());
        params.put("policeCaseReason", StringUtils.isNotEmpty(prescriptionDto.getPoliceCaseReason()) ? prescriptionDto.getPoliceCaseReason() : null);

        params.put("referredHospital", prescriptionDto.getReferredHospitalName());
        params.put("referredDepartment", StringUtils.capitalize(prescriptionDto.getReferredDepartmentName()));
        params.put("referredDoctor", StringUtils.capitalize(prescriptionDto.getReferredDoctorName()));
        params.put("noteOrExamination", capitalizeSentenceCase(prescriptionDto.getNote()));

        params.put("doctorChamber", "SOMCH");
        params.put("departmentName", prescriptionDto.getDepartmentName());
        params.put("prescriptionId", prescriptionDto.getPrescriptionNcId());
        params.put("visitDateTime", DateUtility.getStringFromDateTime(prescriptionDto.getPrescriptionDate(), "dd/MM/yyyy hh:mm a"));

        // teeth 52
//        List<OpdLookupEnum> lookupEnumKeyList = new ArrayList<>();
//        lookupEnumKeyList.add(OpdLookupEnum.TOOTH);
//        Page<OpdLookupDetailDto> opdLookupDetailDtoPage = opdLookupDetailService.getAllLookupDetail(OpdLookupDetailSearchDto.builder()
//                .lookupEnumKeyList(lookupEnumKeyList)
//                .build());
//        List<String> teethNameList = opdLookupDetailDtoPage.stream().map(opdLookupDetailDto -> opdLookupDetailDto.getName()).collect(Collectors.toList());
//        for(String teethName: teethNameList){
//            params.put(teethName, false);
//        }
//        for(PrescriptionDentalTreatmentPlanDto dto: prescriptionDto.getPrescriptionDentalTreatmentPlanDtoList()) {
//            params.put(dto.getTeethName(), dto.getTreat().booleanValue());
//        }

        params.put("teeth18", isTeethTreated(prescriptionDto, "Teeth - 18"));
        params.put("teeth17", isTeethTreated(prescriptionDto, "Teeth - 17"));
        params.put("teeth16", isTeethTreated(prescriptionDto, "Teeth - 16"));
        params.put("teeth15", isTeethTreated(prescriptionDto, "Teeth - 15"));
        params.put("teeth14", isTeethTreated(prescriptionDto, "Teeth - 14"));
        params.put("teeth13", isTeethTreated(prescriptionDto, "Teeth - 13"));
        params.put("teeth12", isTeethTreated(prescriptionDto, "Teeth - 12"));
        params.put("teeth11", isTeethTreated(prescriptionDto, "Teeth - 11"));

        params.put("teeth21", isTeethTreated(prescriptionDto, "Teeth - 21"));
        params.put("teeth22", isTeethTreated(prescriptionDto, "Teeth - 22"));
        params.put("teeth23", isTeethTreated(prescriptionDto, "Teeth - 23"));
        params.put("teeth24", isTeethTreated(prescriptionDto, "Teeth - 24"));
        params.put("teeth25", isTeethTreated(prescriptionDto, "Teeth - 25"));
        params.put("teeth26", isTeethTreated(prescriptionDto, "Teeth - 26"));
        params.put("teeth27", isTeethTreated(prescriptionDto, "Teeth - 27"));
        params.put("teeth28", isTeethTreated(prescriptionDto, "Teeth - 28"));

        params.put("teeth51", isTeethTreated(prescriptionDto, "Teeth - 51"));
        params.put("teeth52", isTeethTreated(prescriptionDto, "Teeth - 52"));
        params.put("teeth53", isTeethTreated(prescriptionDto, "Teeth - 53"));
        params.put("teeth54", isTeethTreated(prescriptionDto, "Teeth - 54"));
        params.put("teeth55", isTeethTreated(prescriptionDto, "Teeth - 55"));

        params.put("teeth61", isTeethTreated(prescriptionDto, "Teeth - 61"));
        params.put("teeth62", isTeethTreated(prescriptionDto, "Teeth - 62"));
        params.put("teeth63", isTeethTreated(prescriptionDto, "Teeth - 63"));
        params.put("teeth64", isTeethTreated(prescriptionDto, "Teeth - 64"));
        params.put("teeth65", isTeethTreated(prescriptionDto, "Teeth - 65"));

        params.put("teeth81", isTeethTreated(prescriptionDto, "Teeth - 81"));
        params.put("teeth82", isTeethTreated(prescriptionDto, "Teeth - 82"));
        params.put("teeth83", isTeethTreated(prescriptionDto, "Teeth - 83"));
        params.put("teeth84", isTeethTreated(prescriptionDto, "Teeth - 84"));
        params.put("teeth85", isTeethTreated(prescriptionDto, "Teeth - 85"));

        params.put("teeth71", isTeethTreated(prescriptionDto, "Teeth - 71"));
        params.put("teeth72", isTeethTreated(prescriptionDto, "Teeth - 72"));
        params.put("teeth73", isTeethTreated(prescriptionDto, "Teeth - 73"));
        params.put("teeth74", isTeethTreated(prescriptionDto, "Teeth - 74"));
        params.put("teeth75", isTeethTreated(prescriptionDto, "Teeth - 75"));

        params.put("teeth41", isTeethTreated(prescriptionDto, "Teeth - 41"));
        params.put("teeth42", isTeethTreated(prescriptionDto, "Teeth - 42"));
        params.put("teeth43", isTeethTreated(prescriptionDto, "Teeth - 43"));
        params.put("teeth44", isTeethTreated(prescriptionDto, "Teeth - 44"));
        params.put("teeth45", isTeethTreated(prescriptionDto, "Teeth - 45"));
        params.put("teeth46", isTeethTreated(prescriptionDto, "Teeth - 46"));
        params.put("teeth47", isTeethTreated(prescriptionDto, "Teeth - 47"));
        params.put("teeth48", isTeethTreated(prescriptionDto, "Teeth - 48"));

        params.put("teeth31", isTeethTreated(prescriptionDto, "Teeth - 31"));
        params.put("teeth32", isTeethTreated(prescriptionDto, "Teeth - 32"));
        params.put("teeth33", isTeethTreated(prescriptionDto, "Teeth - 33"));
        params.put("teeth34", isTeethTreated(prescriptionDto, "Teeth - 34"));
        params.put("teeth35", isTeethTreated(prescriptionDto, "Teeth - 35"));
        params.put("teeth36", isTeethTreated(prescriptionDto, "Teeth - 36"));
        params.put("teeth37", isTeethTreated(prescriptionDto, "Teeth - 37"));
        params.put("teeth38", isTeethTreated(prescriptionDto, "Teeth - 38"));

        params.put("chiefComplaintList", new JRBeanCollectionDataSource(putChiefComplaintListValue(prescriptionDto)));
        params.put("pastHistoryList", new JRBeanCollectionDataSource(putPastHistoryListValue(prescriptionDto)));
        params.put("chronicDiseaseList", new JRBeanCollectionDataSource(putChronicDiseaseListValue(prescriptionDto)));
        params.put("allergyList", new JRBeanCollectionDataSource(putAllergyListValue(prescriptionDto)));
        params.put("vitalList", new JRBeanCollectionDataSource(putVitalListValue(prescriptionDto)));
        params.put("investigationPathologyList", new JRBeanCollectionDataSource(putInvestigationPathologyListValue(prescriptionDto)));
        params.put("investigationRadiologyList", new JRBeanCollectionDataSource(putInvestigationRadiologyListValue(prescriptionDto)));
        params.put("investigationFindingsList", new JRBeanCollectionDataSource(putInvestigationFindingsListValue(prescriptionDto)));
        params.put("diagnosisList", new JRBeanCollectionDataSource(putDiagnosisListValue(prescriptionDto)));
        params.put("procedureList", new JRBeanCollectionDataSource(putProcedureListValue(prescriptionDto)));
        params.put("adviceList", new JRBeanCollectionDataSource(putAdviceListValue(prescriptionDto)));
        String disposal = putDisposalValue(prescriptionDto);
        params.put("disposal", StringUtils.isNotEmpty(disposal) ? disposal : null);
        params.put("followupDate", putFollowupValue(prescriptionDto));
        params.put("historyList", new JRBeanCollectionDataSource(putHistoryListValue(prescriptionDto)));
        params.put("medicinesList", new JRBeanCollectionDataSource(putMedicineListValue(prescriptionDto)));
        params.put("dentalFindingsList", new JRBeanCollectionDataSource(putDentalFindingsListValue(prescriptionDto)));

        //todo: will be fixed by Mahua apu
        params.put("dentalTreatmentPlanAndExecutionList", new JRBeanCollectionDataSource(putDentalTreatmentPlanAndExecutionListValue(prescriptionDto)));

        JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }

    public byte[] printTherapyPrescription(String id) throws Exception {

        InputStream reportFile = this.function.apply("/reports/jrxml/therapy_prescriptionV1.jrxml");

        PrescriptionDto prescriptionDto = prescriptionService.getOnePrescription(new PrescriptionSearchDto().setId(id).setEnabled(true));
        PatientRegInfoDto patientRegInfoDto = registrationSupport.getPatientRegInfo(PatientRegistrationSearch.builder()
                .patientRegId(prescriptionDto.getPatientRegId())
                .build());

        EmployeeDto employeeDto = registrationSupport.getEmployeeById(prescriptionDto.getPrescribedById());

        var params = new HashMap<String, Object>();

        params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
        params.put("eGenerationLogo", reportResourceService.getResource(ReportResourceEnum.E_GENERATION_LOGO));
        params.put("marsLogo", reportResourceService.getResource(ReportResourceEnum.MARS_LOGO));
        params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());
        params.put("signatory", employeeDto.getSignatory());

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
        params.put("referredDepartment", StringUtils.capitalize(prescriptionDto.getReferredDepartmentName()));
        params.put("noteOrExamination", capitalizeSentenceCase(prescriptionDto.getNote()));

        params.put("clinicalName", prescriptionDto.getClinicalName());
        params.put("medicoLegalName", prescriptionDto.getMedicoLegalName());
        params.put("deathName", prescriptionDto.getDeathName());
        params.put("isPoliceCase", prescriptionDto.getPoliceCaseFlag());
        params.put("policeCaseReason", StringUtils.isNotEmpty(prescriptionDto.getPoliceCaseReason()) ? prescriptionDto.getPoliceCaseReason() : null);

        //todo: has to be mapped by Mahua Apu
        params.put("chiefComplaintList", new JRBeanCollectionDataSource(putChiefComplaintListValue(prescriptionDto)));
        params.put("pastHistoryList", new JRBeanCollectionDataSource(putPastHistoryListValue(prescriptionDto)));
        params.put("chronicDiseaseList", new JRBeanCollectionDataSource(putChronicDiseaseListValue(prescriptionDto)));
        params.put("allergyList", new JRBeanCollectionDataSource(putAllergyListValue(prescriptionDto)));
        params.put("vitalList", new JRBeanCollectionDataSource(putVitalListValue(prescriptionDto)));
        params.put("investigationPathologyList", new JRBeanCollectionDataSource(putInvestigationPathologyListValue(prescriptionDto)));
        params.put("investigationRadiologyList", new JRBeanCollectionDataSource(putInvestigationRadiologyListValue(prescriptionDto)));
        params.put("investigationFindingsList", new JRBeanCollectionDataSource(putInvestigationFindingsListValue(prescriptionDto)));
        params.put("diagnosisList", new JRBeanCollectionDataSource(putDiagnosisListValue(prescriptionDto)));
        params.put("procedureList", new JRBeanCollectionDataSource(putProcedureListValue(prescriptionDto)));
        params.put("adviceList", new JRBeanCollectionDataSource(putAdviceListValue(prescriptionDto)));
        String disposal = putDisposalValue(prescriptionDto);
        params.put("disposal", StringUtils.isNotEmpty(disposal) ? disposal : null);
        params.put("followupDate", putFollowupValue(prescriptionDto));
        params.put("historyList", new JRBeanCollectionDataSource(putHistoryListValue(prescriptionDto)));
        params.put("medicinesList", new JRBeanCollectionDataSource(putMedicineListValue(prescriptionDto)));
        params.put("therapyReportDtoList", new JRBeanCollectionDataSource(putPrescriptionTherapyListValue(prescriptionDto)));

        JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }

    private List<PrescriptionLabelReportDto> putChiefComplaintListValue(PrescriptionDto prescriptionDto) {
        return prescriptionDto.getPrescriptionChiefComplaintDtoList().stream()
                .map(prescriptionChiefComplaintDto -> {
                    PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
                    if (Objects.nonNull(prescriptionChiefComplaintDto.getUserInput())) {
                        prescriptionLabelReportDto.setText(capitalizeSentenceCase(prescriptionChiefComplaintDto.getUserInput()));
                    } else {
                        prescriptionLabelReportDto.setText(capitalizeSentenceCase(prescriptionChiefComplaintDto.getOpdLookupDetailName()));
                    }

                    if (Objects.nonNull(prescriptionChiefComplaintDto.getDuration())) {
                        prescriptionLabelReportDto.setText(prescriptionLabelReportDto.getText() + " " + prescriptionChiefComplaintDto.getDuration().intValue() + " " + capitalizeSentenceCase(prescriptionChiefComplaintDto.getDurationUnitName()));
                    }
                    return prescriptionLabelReportDto;
                }).collect(Collectors.toList());
    }

    private List<PrescriptionLabelReportDto> putPastHistoryListValue(PrescriptionDto prescriptionDto) {
        return prescriptionDto.getPrescriptionPastHistoryDtoList().stream()
                .map(prescriptionPastHistoryDto -> {
                    PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
                    if (Objects.nonNull(prescriptionPastHistoryDto.getUserInput())) {
                        prescriptionLabelReportDto.setText(capitalizeSentenceCase(prescriptionPastHistoryDto.getUserInput()));
                    } else {
                        prescriptionLabelReportDto.setText(capitalizeSentenceCase(prescriptionPastHistoryDto.getOpdLookupDetailName()));
                    }
                    if (Objects.nonNull(prescriptionPastHistoryDto.getDuration())) {
                        prescriptionLabelReportDto.setText(prescriptionLabelReportDto.getText() + " " + prescriptionPastHistoryDto.getDuration().intValue() + " " + capitalizeSentenceCase(prescriptionPastHistoryDto.getDurationUnitName()));
                    }
                    return prescriptionLabelReportDto;
                }).collect(Collectors.toList());
    }

    private List<PrescriptionLabelReportDto> putChronicDiseaseListValue(PrescriptionDto prescriptionDto) {
        return prescriptionDto.getPrescriptionChronicDiseaseDtoList().stream()
                .map(prescriptionChronicDiseaseDto -> {
                            PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
                            if (Objects.nonNull(prescriptionChronicDiseaseDto.getUserInput())) {
                                prescriptionLabelReportDto.setText(capitalizeSentenceCase(prescriptionChronicDiseaseDto.getUserInput()));
                            } else {
                                prescriptionLabelReportDto.setText(capitalizeSentenceCase(prescriptionChronicDiseaseDto.getOpdLookupDetailName()));
                            }
                            if (Objects.nonNull(prescriptionChronicDiseaseDto.getDuration())) {
                                prescriptionLabelReportDto.setText(prescriptionLabelReportDto.getText() + " " + prescriptionChronicDiseaseDto.getDuration().intValue() + " " + capitalizeSentenceCase(prescriptionChronicDiseaseDto.getDurationUnitName()));
                            }
                            return prescriptionLabelReportDto;
                        }
                ).collect(Collectors.toList());
    }

    private List<PrescriptionLabelReportDto> putAllergyListValue(PrescriptionDto prescriptionDto) {
        return prescriptionDto.getPrescriptionAllergyDtoList().stream()
                .map(prescriptionAllergyDto -> {
                    PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
                    if (Objects.nonNull(prescriptionAllergyDto.getUserInput())) {
                        prescriptionLabelReportDto.setText(capitalizeSentenceCase(prescriptionAllergyDto.getUserInput()));
                    } else {
                        prescriptionLabelReportDto.setText(capitalizeSentenceCase(prescriptionAllergyDto.getOpdLookupDetailName()));
                    }
                    prescriptionLabelReportDto.setText(prescriptionLabelReportDto.getText() + " " + prescriptionAllergyDto.getAllergySeverityName());
                    return prescriptionLabelReportDto;
                }).collect(Collectors.toList());
    }

    private List<PrescriptionLabelReportDto> putVitalListValue(PrescriptionDto prescriptionDto) {
        return prescriptionDto.getPrescriptionVitalDtoList().stream()
                .map(prescriptionVitalDto -> {
                    Map<String, String> map = getVitalFormattedText(prescriptionVitalDto);
                    if (StringUtils.isNotEmpty(map.get("part1")) || StringUtils.isNotEmpty(map.get("part2"))) {
                        PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
                        prescriptionLabelReportDto.setText(map.get("part1").concat(map.get("part2")));
                        return prescriptionLabelReportDto;
                    } else return null;
                }).filter(Objects::nonNull).collect(Collectors.toList());
    }

    private List<PrescriptionLabelReportDto> putInvestigationPathologyListValue(PrescriptionDto prescriptionDto) {
        return prescriptionDto.getPrescriptionInvestigationDtoList().stream()
                .filter(prescriptionInvestigationDto -> (prescriptionInvestigationDto.getInvestigationFindingNote() == null) &&
                        (Objects.nonNull(prescriptionInvestigationDto.getDepartmentType()) && prescriptionInvestigationDto.getDepartmentType().equals("Pathology")))
                .map(prescriptionInvestigationDto -> {
                    PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
                    prescriptionLabelReportDto.setText(prescriptionInvestigationDto.getInvestigationName() + "(" + prescriptionInvestigationDto.getDepartmentName() + ")");
                    return prescriptionLabelReportDto;
                })
                .collect(Collectors.toList());
    }

    private List<PrescriptionLabelReportDto> putInvestigationRadiologyListValue(PrescriptionDto prescriptionDto) {
        return prescriptionDto.getPrescriptionInvestigationDtoList().stream()
                .filter(prescriptionInvestigationDto -> (prescriptionInvestigationDto.getInvestigationFindingNote() == null) &&
                        (Objects.nonNull(prescriptionInvestigationDto.getDepartmentType()) && prescriptionInvestigationDto.getDepartmentType().equals("Radiology")))
                .map(prescriptionInvestigationDto -> {
                    PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
                    prescriptionLabelReportDto.setText(prescriptionInvestigationDto.getInvestigationName() + "(" + prescriptionInvestigationDto.getDepartmentName() + ")");
                    return prescriptionLabelReportDto;
                }).collect(Collectors.toList());
    }

    private List<PrescriptionLabelReportDto> putInvestigationFindingsListValue(PrescriptionDto prescriptionDto) {
        return prescriptionDto.getPrescriptionInvestigationDtoList().stream()
                .filter(prescriptionInvestigationDto -> prescriptionInvestigationDto.getInvestigationFindingNote() != null)
                .map(prescriptionInvestigationDto -> {
                    PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
                    prescriptionLabelReportDto.setText(prescriptionInvestigationDto.getInvestigationName() + " " + prescriptionInvestigationDto.getInvestigationFindingNote());
                    return prescriptionLabelReportDto;
                }).collect(Collectors.toList());
    }

    private static List<PrescriptionLabelReportDto> putDiagnosisListValue(PrescriptionDto prescriptionDto) {
        return prescriptionDto.getPrescriptionDiagnosisDtoList().stream()
                .map(prescriptionDiagnosisDto -> {
                    PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
                    if (Objects.nonNull(prescriptionDiagnosisDto.getUserInput())) {
                        prescriptionLabelReportDto.setText(prescriptionDiagnosisDto.getUserInput());
                    } else {
                        prescriptionLabelReportDto.setText(prescriptionDiagnosisDto.getOpdLookupDetailName());
                    }
                    return prescriptionLabelReportDto;
                })
                .collect(Collectors.toList());
    }

    private static List<PrescriptionLabelReportDto> putProcedureListValue(PrescriptionDto prescriptionDto) {
        return prescriptionDto.getPrescriptionProcedureDtoList().stream()
                .map(prescriptionProcedureDto -> {
                    PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
                    if (Objects.nonNull(prescriptionProcedureDto.getUserInput())) {
                        prescriptionLabelReportDto.setText(prescriptionProcedureDto.getUserInput());
                    } else {
                        prescriptionLabelReportDto.setText(prescriptionProcedureDto.getOpdLookupDetailName());
                    }
                    return prescriptionLabelReportDto;
                })
                .collect(Collectors.toList());
    }

    private List<PrescriptionLabelReportDto> putAdviceListValue(PrescriptionDto prescriptionDto) {
        return prescriptionDto.getPrescriptionAdviceDtoList().stream()
                .map(prescriptionAdviceDto -> {
                    PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
                    if (Objects.nonNull(prescriptionAdviceDto.getUserInput())) {
                        prescriptionLabelReportDto.setText(capitalizeSentenceCase(prescriptionAdviceDto.getUserInput()));
                    } else {
                        prescriptionLabelReportDto.setText(capitalizeSentenceCase(prescriptionAdviceDto.getOpdLookupDetailName()));
                    }
                    return prescriptionLabelReportDto;
                }).collect(Collectors.toList());
    }

    private static List<PrescriptionLabelReportDto> putHistoryListValue(PrescriptionDto prescriptionDto) {
        List<PrescriptionLabelReportDto> historyList = new ArrayList<>();

        PrescriptionLabelReportDto familyHistoryDto = new PrescriptionLabelReportDto();
        familyHistoryDto.setText("Family History - " + prescriptionDto.getFamilyHistory());
        historyList.add(familyHistoryDto);

        PrescriptionLabelReportDto drugHistoryDto = new PrescriptionLabelReportDto();
        drugHistoryDto.setText("Drug History - " + prescriptionDto.getDrugHistory());
        historyList.add(drugHistoryDto);

        PrescriptionLabelReportDto personalHistoryDto = new PrescriptionLabelReportDto();
        personalHistoryDto.setText("Personal History - " + prescriptionDto.getPersonalHistory());
        historyList.add(personalHistoryDto);

        PrescriptionLabelReportDto travelHistoryDto = new PrescriptionLabelReportDto();
        travelHistoryDto.setText("Travel History - " + prescriptionDto.getTravelHistory());
        historyList.add(travelHistoryDto);
        return historyList;
    }

    private static String putFollowupValue(PrescriptionDto prescriptionDto) {
        if (Objects.nonNull(prescriptionDto.getFollowupDate())) {
            return getStringFromDate(prescriptionDto.getFollowupDate(), "dd/MM/yyyy");
        } else {
            String followupDate = null;
            if (Objects.nonNull(prescriptionDto.getFollowupDuration())) {
                followupDate = prescriptionDto.getFollowupDuration() + " ";
                if (Objects.nonNull(prescriptionDto.getFollowupDurationUnitName())) {
                    followupDate = followupDate + prescriptionDto.getFollowupDurationUnitName();
                }
            }
            return followupDate;
        }
    }

    private String putDisposalValue(PrescriptionDto prescriptionDto) {
        String disposal = "";
        if (Objects.nonNull(prescriptionDto.getDisposalName())) {
            disposal = disposal + capitalizeSentenceCase(prescriptionDto.getDisposalName()) + " ";
            if (Objects.nonNull(prescriptionDto.getDisposalDuration())) {
                disposal = disposal + prescriptionDto.getDisposalDuration() + " ";
            }
            if (Objects.nonNull(prescriptionDto.getDisposalDurationUnitName())) {
                disposal = disposal + capitalizeSentenceCase(prescriptionDto.getDisposalDurationUnitName());
            }
        }
        return disposal;
    }

    private List<PrescriptionLabelReportDto> putMedicineListValue(PrescriptionDto prescriptionDto) {
        return prescriptionDto.getPrescriptionTreatmentDtoList().stream().map(
                prescriptionTreatmentDto -> {
                    PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
                    String medication = "";
                    if (Objects.nonNull(prescriptionTreatmentDto.getPackTypeEnumValue())) {
                        medication = medication + prescriptionTreatmentDto.getPackTypeEnumValue() + " ";
                    }
                    if (Objects.nonNull(prescriptionTreatmentDto.getMedicineName())) {
                        medication = medication + prescriptionTreatmentDto.getMedicineName() + " ";
                    }
                    if (Objects.nonNull(prescriptionTreatmentDto.getGenericName())) {
                        medication = medication + "(" + prescriptionTreatmentDto.getGenericName() + ") ";
                    }
                    if (Objects.nonNull(prescriptionTreatmentDto.getRouteName())) {
                        medication = medication + "[" + prescriptionTreatmentDto.getRouteName() + "] ";
                    }
                    prescriptionLabelReportDto.setLabel(medication);

                    String dose = "";
                    if (Objects.nonNull(prescriptionTreatmentDto.getDoseName())) {
                        dose = dose + prescriptionTreatmentDto.getDoseName() + " ";
                    }
                    if (Objects.nonNull(prescriptionTreatmentDto.getDuration())) {
                        dose = dose + "[" + prescriptionTreatmentDto.getDuration() + " ";
                    }
                    if (Objects.nonNull(prescriptionTreatmentDto.getDurationUnitName())) {
                        dose = dose + prescriptionTreatmentDto.getDurationUnitName() + "] ";
                    }
                    if (Objects.nonNull(prescriptionTreatmentDto.getDoseQuantity())) {
                        dose = dose + "Qty " + prescriptionTreatmentDto.getDoseQuantity();
                    }
                    if (Objects.nonNull(prescriptionTreatmentDto.getContinueIndicator()) && prescriptionTreatmentDto.getContinueIndicator()) {
                        dose = dose + " Continue";
                    }
                    if (Objects.nonNull(prescriptionTreatmentDto.getInstructionName())) {
                        dose = dose + " " + prescriptionTreatmentDto.getInstructionName();
                    }
                    prescriptionLabelReportDto.setText(dose);
                    return prescriptionLabelReportDto;
                }).collect(Collectors.toList());
    }

    private List<PrescriptionDentalTreatmentPlanReportDto> putDentalTreatmentPlanAndExecutionListValue(PrescriptionDto prescriptionDto) {
        return prescriptionDto.getPrescriptionDentalTreatmentPlanDtoList().stream().map(
                prescriptionDentalTreatmentPlanDto -> {
                    PrescriptionDentalTreatmentPlanReportDto prescriptionDentalTreatmentPlanReportDto = new PrescriptionDentalTreatmentPlanReportDto();
                    prescriptionDentalTreatmentPlanReportDto.setTeethName(prescriptionDentalTreatmentPlanDto.getTeethName());
                    prescriptionDentalTreatmentPlanReportDto.setStep(prescriptionDentalTreatmentPlanDto.getStep());
                    prescriptionDentalTreatmentPlanReportDto.setDescription(prescriptionDentalTreatmentPlanDto.getDescription());
                    prescriptionDentalTreatmentPlanReportDto.setPlannedDate(getStringFromDate(prescriptionDentalTreatmentPlanDto.getPlannedDate(), "dd/MM/yyyy"));
                    prescriptionDentalTreatmentPlanReportDto.setTreatmentDate(getStringFromDateTime(prescriptionDentalTreatmentPlanDto.getTreatmentDate(), "dd/MM/yyyy"));
                    return prescriptionDentalTreatmentPlanReportDto;
                }).collect(Collectors.toList());
    }

    private Map<String, String> getVitalFormattedText(PrescriptionVitalDto vitalOpt) {
        if (Objects.nonNull(vitalOpt)) {
            StringBuilder sb = new StringBuilder();
            if (Objects.nonNull(vitalOpt.getPulse())) {
                sb.append("Pulse: ").append(vitalOpt.getPulse());
            }
            if (Objects.nonNull(vitalOpt.getPulseType())) {
                sb.append(" bpm: ").append(vitalOpt.getPulseType().getValue());
            }
            if (Objects.nonNull(vitalOpt.getBloodPressureSys())) {
                sb.append(", BP: ").append(vitalOpt.getBloodPressureSys().intValue());
            }
            if (Objects.nonNull(vitalOpt.getBloodPressureDia())) {
                sb.append("/").append(vitalOpt.getBloodPressureDia().intValue()).append(" mm of Hg");
            }
            if (Objects.nonNull(vitalOpt.getTemperature())) {
                sb.append(", Temp: ").append(vitalOpt.getTemperature()).append("°F");
            }
            StringBuilder sb2 = new StringBuilder();
            if (Objects.nonNull(vitalOpt.getHeightCm())) {
                if (HeightType.FEET.equals(vitalOpt.getHeightType())) {
                    double dCentimeter = vitalOpt.getHeightCm();
                    int feetPart = (int) Math.floor((dCentimeter / 2.54) / 12);
                    int inchesPart = (int) Math.ceil((dCentimeter / 2.54) - (feetPart * 12));
                    sb2.append(", HT: ").append(feetPart).append(" ft ");
                    sb2.append(inchesPart).append(" inch");
                } else {
                    sb2.append(", HT: ").append(vitalOpt.getHeightCm()).append(" cm");
                }
            }
            if (Objects.nonNull(vitalOpt.getWeight())) {
                sb2.append(", WT: ").append(vitalOpt.getWeight()).append(" kg");
            }
            if (Objects.nonNull(vitalOpt.getBmi()) && !vitalOpt.getBmi().isNaN()) {
                sb2.append(", BMI: ").append(df.format(vitalOpt.getBmi())).append(" kg/m\u00B2");
            }
            return Map.of("part1", sb.toString(), "part2", sb2.toString());
        }
        return null;
    }

    private String capitalizeSentenceCase(String str) {
        if (Objects.nonNull(str)) {
            return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
        }
        return null;
    }

    private String checkValueIsNull(String label, String value) {
        return value != null ? label + ">" + value : "";
    }

    private List<PrescriptionLabelReportDto> putRightOphthalmologyExaminationValue(PrescriptionEyeDto prescriptionEyeDto) {
        List<PrescriptionLabelReportDto> rightOpDtoList = new ArrayList<>();
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalVisualAcuityName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Visual Acuity", prescriptionEyeDto.getRightOphthalVisualAcuityName())
                            + checkValueIsNull("", prescriptionEyeDto.getRightOphthalVisualAcuityValueName()))
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalLightPerceptionName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Light Perception", prescriptionEyeDto.getRightOphthalLightPerceptionName()))
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalColourPerceptionName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Colour Perception", prescriptionEyeDto.getRightOphthalColourPerceptionName()))
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalVisualFieldName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Visual Field", prescriptionEyeDto.getRightOphthalVisualFieldName()))
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalOcularMotilityName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Ocular Motility", prescriptionEyeDto.getRightOphthalOcularMotilityName()))
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalEyelidName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Eyelid", prescriptionEyeDto.getRightOphthalEyelidName())
                            + checkValueIsNull("", prescriptionEyeDto.getRightOphthalEyelidValueName()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalEyelidOther())) {
                rightDto.setText(rightDto.getText()
                        + checkValueIsNull(" Other", prescriptionEyeDto.getRightOphthalEyelidOther()));
            }
            rightOpDtoList.add(rightDto);
        }
//        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalEyelidOther())) {
//            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
//                    .text("Other>" + prescriptionEyeDto.getRightOphthalEyelidOther())
//                    .build();
//            rightOpDtoList.add(rightDto);
//        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalConjunctivaName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Conjunctiva", prescriptionEyeDto.getRightOphthalConjunctivaName()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalConjunctivaOther())) {
                rightDto.setText(rightDto.getText()
                        + checkValueIsNull(" Other", prescriptionEyeDto.getRightOphthalConjunctivaOther()));
            }
            rightOpDtoList.add(rightDto);
        }
//        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalConjunctivaOther())) {
//            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
//                    .text("Other>" + prescriptionEyeDto.getRightOphthalConjunctivaOther())
//                    .build();
//            rightOpDtoList.add(rightDto);
//        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalCornealName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Corneal", prescriptionEyeDto.getRightOphthalCornealName()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalCornealOther())) {
                rightDto.setText(rightDto.getText()
                        + checkValueIsNull(" Other", prescriptionEyeDto.getRightOphthalCornealOther()));
            }
            rightOpDtoList.add(rightDto);
        }
//        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalCornealOther())) {
//            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
//                    .text("Other>" + prescriptionEyeDto.getRightOphthalCornealOther())
//                    .build();
//            rightOpDtoList.add(rightDto);
//        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalAnteriorChamberName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Anterior Chamber", prescriptionEyeDto.getRightOphthalAnteriorChamberName()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalAnteriorChamberOther())) {
                rightDto.setText(rightDto.getText()
                        + checkValueIsNull(" Other", prescriptionEyeDto.getRightOphthalAnteriorChamberOther()));
            }
            rightOpDtoList.add(rightDto);
        }
//        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalAnteriorChamberOther())) {
//            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
//                    .text("Other>" + prescriptionEyeDto.getRightOphthalAnteriorChamberOther())
//                    .build();
//            rightOpDtoList.add(rightDto);
//        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalAngleAnteriorChamberName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Angle of Anterior Chamber", prescriptionEyeDto.getRightOphthalAngleAnteriorChamberName()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalAngleAnteriorChamberOther())) {
                rightDto.setText(rightDto.getText() + checkValueIsNull(" Other", prescriptionEyeDto.getRightOphthalAngleAnteriorChamberOther()));
            }
            rightOpDtoList.add(rightDto);
        }
//        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalAngleAnteriorChamberOther())) {
//            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
//                    .text("Other>" + prescriptionEyeDto.getRightOphthalAngleAnteriorChamberOther())
//                    .build();
//            rightOpDtoList.add(rightDto);
//        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalIrisName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Iris", prescriptionEyeDto.getRightOphthalIrisName()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalIrisOther())) {
                rightDto.setText(rightDto.getText() + checkValueIsNull(" Other", prescriptionEyeDto.getRightOphthalIrisOther()));
            }
            rightOpDtoList.add(rightDto);
        }
//        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalIrisOther())) {
//            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
//                    .text("Other>" + prescriptionEyeDto.getRightOphthalIrisOther())
//                    .build();
//            rightOpDtoList.add(rightDto);
//        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalPupilName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Pupil", prescriptionEyeDto.getRightOphthalPupilName())
                            + checkValueIsNull("", prescriptionEyeDto.getRightOphthalPupilValueName()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalPupilOther())) {
                rightDto.setText(rightDto.getText() + checkValueIsNull(" Other", prescriptionEyeDto.getRightOphthalPupilOther()));
            }
            rightOpDtoList.add(rightDto);
        }
//        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalPupilOther())) {
//            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
//                    .text("Other>" + prescriptionEyeDto.getRightOphthalPupilOther())
//                    .build();
//            rightOpDtoList.add(rightDto);
//        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalCrystallineLensName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Crystalline Lens", prescriptionEyeDto.getRightOphthalCrystallineLensName()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalCrystallineLensOther())) {
                rightDto.setText(rightDto.getText() + checkValueIsNull(" Other", prescriptionEyeDto.getRightOphthalCrystallineLensOther()));
            }
            rightOpDtoList.add(rightDto);
        }
//        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalCrystallineLensOther())) {
//            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
//                    .text("Other>" + prescriptionEyeDto.getRightOphthalCrystallineLensOther())
//                    .build();
//            rightOpDtoList.add(rightDto);
//        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalmoscopyName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Direct Ophthalmoscopy", prescriptionEyeDto.getRightOphthalmoscopyName())
                            + checkValueIsNull("", prescriptionEyeDto.getRightOphthalmoscopyValue1Name())
                            + checkValueIsNull("", prescriptionEyeDto.getRightOphthalmoscopyValue2Name()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalmoscopyValue1Other())) {
                rightDto.setText(rightDto.getText() + checkValueIsNull(" Other", prescriptionEyeDto.getRightOphthalmoscopyValue1Other()));
            }
            rightOpDtoList.add(rightDto);
        }
//        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalmoscopyValue1Other())) {
//            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
//                    .text("Other>" + prescriptionEyeDto.getRightOphthalmoscopyValue1Other())
//                    .build();
//            rightOpDtoList.add(rightDto);
//        }
        return rightOpDtoList;
    }

    private List<PrescriptionLabelReportDto> putLeftOphthalmologyExaminationValue(PrescriptionEyeDto prescriptionEyeDto) {
        List<PrescriptionLabelReportDto> leftOpDtoList = new ArrayList<>();
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalVisualAcuityName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Visual Acuity", prescriptionEyeDto.getLeftOphthalVisualAcuityName())
                            + checkValueIsNull("", prescriptionEyeDto.getLeftOphthalVisualAcuityValueName()))
                    .build();
            leftOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalLightPerceptionName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Light Perception", prescriptionEyeDto.getLeftOphthalLightPerceptionName()))
                    .build();
            leftOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalColourPerceptionName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Colour Perception", prescriptionEyeDto.getLeftOphthalColourPerceptionName()))
                    .build();
            leftOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalVisualFieldName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Visual Field", prescriptionEyeDto.getLeftOphthalVisualFieldName()))
                    .build();
            leftOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalOcularMotilityName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Ocular Motility", prescriptionEyeDto.getLeftOphthalOcularMotilityName()))
                    .build();
            leftOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalEyelidName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Eyelid", prescriptionEyeDto.getLeftOphthalEyelidName())
                            + checkValueIsNull("", prescriptionEyeDto.getLeftOphthalEyelidValueName()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalEyelidOther())) {
                rightDto.setText(rightDto.getText() + checkValueIsNull(" Other", prescriptionEyeDto.getLeftOphthalEyelidOther()));
            }
            leftOpDtoList.add(rightDto);
        }
//        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalEyelidOther())) {
//            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
//                    .text("Other>" + prescriptionEyeDto.getLeftOphthalEyelidOther())
//                    .build();
//            rightOpDtoList.add(rightDto);
//        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalConjunctivaName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Conjunctiva", prescriptionEyeDto.getLeftOphthalConjunctivaName()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalConjunctivaOther())) {
                rightDto.setText(rightDto.getText() + checkValueIsNull(" Other", prescriptionEyeDto.getLeftOphthalConjunctivaOther()));
            }
            leftOpDtoList.add(rightDto);
        }
//        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalConjunctivaOther())) {
//            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
//                    .text("Other>" + prescriptionEyeDto.getLeftOphthalConjunctivaOther())
//                    .build();
//            rightOpDtoList.add(rightDto);
//        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalCornealName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Corneal", prescriptionEyeDto.getLeftOphthalCornealName()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalCornealOther())) {
                rightDto.setText(rightDto.getText() + checkValueIsNull(" Other", prescriptionEyeDto.getLeftOphthalCornealOther()));
            }
            leftOpDtoList.add(rightDto);
        }
//        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalCornealOther())) {
//            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
//                    .text("Other>" + prescriptionEyeDto.getLeftOphthalCornealOther())
//                    .build();
//            rightOpDtoList.add(rightDto);
//        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalAnteriorChamberName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Anterior Chamber", prescriptionEyeDto.getLeftOphthalAnteriorChamberName()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalAnteriorChamberOther())) {
                rightDto.setText(rightDto.getText() + checkValueIsNull(" Other", prescriptionEyeDto.getLeftOphthalAnteriorChamberOther()));
            }
            leftOpDtoList.add(rightDto);
        }
//        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalAnteriorChamberOther())) {
//            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
//                    .text("Other>" + prescriptionEyeDto.getLeftOphthalAnteriorChamberOther())
//                    .build();
//            rightOpDtoList.add(rightDto);
//        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalAngleAnteriorChamberName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Angle of Anterior Chamber", prescriptionEyeDto.getLeftOphthalAngleAnteriorChamberName()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalAngleAnteriorChamberOther())) {
                rightDto.setText(rightDto.getText() + checkValueIsNull(" Other", prescriptionEyeDto.getLeftOphthalAngleAnteriorChamberOther()));
            }
            leftOpDtoList.add(rightDto);
        }
//        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalAngleAnteriorChamberOther())) {
//            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
//                    .text("Other>" + prescriptionEyeDto.getLeftOphthalAngleAnteriorChamberOther())
//                    .build();
//            rightOpDtoList.add(rightDto);
//        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalIrisName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Iris", prescriptionEyeDto.getLeftOphthalIrisName()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalIrisOther())) {
                rightDto.setText(rightDto.getText() + checkValueIsNull(" Other", prescriptionEyeDto.getLeftOphthalIrisOther()));
            }
            leftOpDtoList.add(rightDto);
        }
//        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalIrisOther())) {
//            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
//                    .text("Other>" + prescriptionEyeDto.getLeftOphthalIrisOther())
//                    .build();
//            rightOpDtoList.add(rightDto);
//        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalPupilName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Pupil", prescriptionEyeDto.getLeftOphthalPupilName())
                            + checkValueIsNull("", prescriptionEyeDto.getLeftOphthalPupilValueName()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalPupilOther())) {
                rightDto.setText(rightDto.getText() + checkValueIsNull(" Other", prescriptionEyeDto.getLeftOphthalPupilOther()));
            }
            leftOpDtoList.add(rightDto);
        }
//        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalPupilOther())) {
//            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
//                    .text("Other>" + prescriptionEyeDto.getLeftOphthalPupilOther())
//                    .build();
//            rightOpDtoList.add(rightDto);
//        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalCrystallineLensName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Crystalline Lens", prescriptionEyeDto.getLeftOphthalCrystallineLensName()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalCrystallineLensOther())) {
                rightDto.setText(rightDto.getText() + checkValueIsNull(" Other", prescriptionEyeDto.getLeftOphthalCrystallineLensOther()));
            }
            leftOpDtoList.add(rightDto);
        }
//        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalCrystallineLensOther())) {
//            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
//                    .text("Other>" + prescriptionEyeDto.getLeftOphthalCrystallineLensOther())
//                    .build();
//            rightOpDtoList.add(rightDto);
//        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalmoscopyName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Direct Ophthalmoscopy", prescriptionEyeDto.getLeftOphthalmoscopyName())
                            + checkValueIsNull("", prescriptionEyeDto.getLeftOphthalmoscopyValue1Name())
                            + checkValueIsNull("", prescriptionEyeDto.getLeftOphthalmoscopyValue2Name()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalmoscopyValue1Other())) {
                rightDto.setText(rightDto.getText() + checkValueIsNull(" Other", prescriptionEyeDto.getLeftOphthalmoscopyValue1Other()));
            }
            leftOpDtoList.add(rightDto);
        }
//        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalmoscopyValue1Other())) {
//            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
//                    .text("Other>" + prescriptionEyeDto.getLeftOphthalmoscopyValue1Other())
//                    .build();
//            rightOpDtoList.add(rightDto);
//        }
        return leftOpDtoList;
    }

    private List<PrescriptionLabelReportDto> putPrescriptionTherapyListValue(PrescriptionDto prescriptionDto) {

        if (CollectionUtils.isEmpty(prescriptionDto.getPrescriptionTherapyDtoList())) {
            return List.of();
        }
        ;

        return prescriptionDto.getPrescriptionTherapyDtoList().stream()
                .map(prescriptionTherapyDto -> {
                    PrescriptionLabelReportDto reportDto = new PrescriptionLabelReportDto();
                    reportDto.setText(prescriptionTherapyDto.getOpdLookupDetailName());
                    if (Objects.nonNull(prescriptionTherapyDto.getDurationForTherapy())) {
                        reportDto.setText(reportDto.getText() + prescriptionTherapyDto.getDurationForTherapy() + prescriptionTherapyDto.getDurationUnitNameForTherapy());
                    }
                    if (Objects.nonNull(prescriptionTherapyDto.getNumberOfSession())) {
                        reportDto.setText(reportDto.getText() + "(No. of Session: " + prescriptionTherapyDto.getNumberOfSession());
                    }
                    if (Objects.nonNull(prescriptionTherapyDto.getDurationForSession())) {
                        reportDto.setText(reportDto.getText() + " each session " + prescriptionTherapyDto.getDurationForSession() + prescriptionTherapyDto.getDurationUnitNameForSession() + ")");
                    } else {
                        reportDto.setText(reportDto.getText() + ")");
                    }
                    return reportDto;
                }).collect(Collectors.toList());
    }

    private List<PrescriptionLabelReportDto> putDentalFindingsListValue(PrescriptionDto prescriptionDto) {
        return prescriptionDto.getPrescriptionDentalFindingDtoList().stream()
                .map(prescriptionDentalFindingDto -> {
                    PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
                    prescriptionLabelReportDto.setText(prescriptionDentalFindingDto.getTeethName()
                            + " " + prescriptionDentalFindingDto.getOtherFinding()
                            + " " + prescriptionDentalFindingDto.getOtherFindingFlag());
                    return prescriptionLabelReportDto;
                }).collect(Collectors.toList());
    }

    private boolean isTeethTreated(PrescriptionDto prescriptionDto, String teethName) {
        return prescriptionDto.getPrescriptionDentalTreatmentPlanDtoList().stream()
                .filter(dto -> dto.getTeethName().equals(teethName)).findFirst().isPresent();
    }
}
