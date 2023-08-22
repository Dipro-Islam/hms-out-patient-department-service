package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.dto.opd_service.request_dto.PrescriptionSearchDto;
import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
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
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.function.Function;

import static co.egen.somch.common.utill.AgeUtil.AGE_SHORT_FORMATTER;
import static co.egen.somch.common.utill.AgeUtil.getAge;
import static co.egen.somch.common.utill.DateUtility.getDate;
import static co.egen.somch.common.utill.DateUtility.today;
import static co.egen.somch.opd.service.PrescriptionReportUtil.*;

@Service
@RequiredArgsConstructor
public class PrescriptionDentalReportService {

    private final ReportResourceService reportResourceService;
    private final PrescriptionService prescriptionService;
    private final RegistrationSupport registrationSupport;
    private Function<String, InputStream> function = this.getClass()::getResourceAsStream;

    public byte[] printDentalPrescription(String id) throws Exception {

        InputStream reportFile = this.getClass().getResourceAsStream("/reports/jrxml/dental_prescriptionV1.jrxml");

        PrescriptionDto prescriptionDto = prescriptionService.getOnePrescription(new PrescriptionSearchDto().setId(id).setEnabled(true));
        PatientRegInfoDto patientRegInfoDto = registrationSupport.getPatientRegInfo(PatientRegistrationSearch.builder()
                .patientRegId(prescriptionDto.getPatientRegId())
                .build());

        EmployeeDto employeeDto = registrationSupport.getEmployeeById(prescriptionDto.getPrescribedById());

        var params = new HashMap<String, Object>();

        params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
        params.put("rxLogo", reportResourceService.getResource(ReportResourceEnum.RX_LOGO));
        params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());
        params.put("patientRegId", prescriptionDto.getPatientRegId());
        params.put("patientName", prescriptionDto.getPatientName());
        params.put("coName", patientRegInfoDto.getPatientRegInfoCoDto().getCoName());
        params.put("gender", patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName());
        params.put("signatory", employeeDto.getSignatory());

        params.put("age", getAge(getDate(patientRegInfoDto.getPatientRegInfoBasicDto().getDob()), today(), AGE_SHORT_FORMATTER));

        params.put("clinicalId", prescriptionDto.getClinicalId());
        params.put("clinicalName", prescriptionDto.getClinicalName());
        params.put("medicoLegalId", prescriptionDto.getMedicoLegalId());
        params.put("medicoLegalName", prescriptionDto.getMedicoLegalName());
        params.put("deathId", prescriptionDto.getDeathTypeEnumKey());
        params.put("deathName", prescriptionDto.getDeathTypeEnumValue());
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

        params.put("teeth18", isTeethTreated(prescriptionDto, "18"));
        params.put("teeth17", isTeethTreated(prescriptionDto, "17"));
        params.put("teeth16", isTeethTreated(prescriptionDto, "16"));
        params.put("teeth15", isTeethTreated(prescriptionDto, "15"));
        params.put("teeth14", isTeethTreated(prescriptionDto, "14"));
        params.put("teeth13", isTeethTreated(prescriptionDto, "13"));
        params.put("teeth12", isTeethTreated(prescriptionDto, "12"));
        params.put("teeth11", isTeethTreated(prescriptionDto, "11"));

        params.put("teeth21", isTeethTreated(prescriptionDto, "21"));
        params.put("teeth22", isTeethTreated(prescriptionDto, "22"));
        params.put("teeth23", isTeethTreated(prescriptionDto, "23"));
        params.put("teeth24", isTeethTreated(prescriptionDto, "24"));
        params.put("teeth25", isTeethTreated(prescriptionDto, "25"));
        params.put("teeth26", isTeethTreated(prescriptionDto, "26"));
        params.put("teeth27", isTeethTreated(prescriptionDto, "27"));
        params.put("teeth28", isTeethTreated(prescriptionDto, "28"));

        params.put("teeth51", isTeethTreated(prescriptionDto, "51"));
        params.put("teeth52", isTeethTreated(prescriptionDto, "52"));
        params.put("teeth53", isTeethTreated(prescriptionDto, "53"));
        params.put("teeth54", isTeethTreated(prescriptionDto, "54"));
        params.put("teeth55", isTeethTreated(prescriptionDto, "55"));

        params.put("teeth61", isTeethTreated(prescriptionDto, "61"));
        params.put("teeth62", isTeethTreated(prescriptionDto, "62"));
        params.put("teeth63", isTeethTreated(prescriptionDto, "63"));
        params.put("teeth64", isTeethTreated(prescriptionDto, "64"));
        params.put("teeth65", isTeethTreated(prescriptionDto, "65"));

        params.put("teeth81", isTeethTreated(prescriptionDto, "81"));
        params.put("teeth82", isTeethTreated(prescriptionDto, "82"));
        params.put("teeth83", isTeethTreated(prescriptionDto, "83"));
        params.put("teeth84", isTeethTreated(prescriptionDto, "84"));
        params.put("teeth85", isTeethTreated(prescriptionDto, "85"));

        params.put("teeth71", isTeethTreated(prescriptionDto, "71"));
        params.put("teeth72", isTeethTreated(prescriptionDto, "72"));
        params.put("teeth73", isTeethTreated(prescriptionDto, "73"));
        params.put("teeth74", isTeethTreated(prescriptionDto, "74"));
        params.put("teeth75", isTeethTreated(prescriptionDto, "75"));

        params.put("teeth41", isTeethTreated(prescriptionDto, "41"));
        params.put("teeth42", isTeethTreated(prescriptionDto, "42"));
        params.put("teeth43", isTeethTreated(prescriptionDto, "43"));
        params.put("teeth44", isTeethTreated(prescriptionDto, "44"));
        params.put("teeth45", isTeethTreated(prescriptionDto, "45"));
        params.put("teeth46", isTeethTreated(prescriptionDto, "46"));
        params.put("teeth47", isTeethTreated(prescriptionDto, "47"));
        params.put("teeth48", isTeethTreated(prescriptionDto, "48"));

        params.put("teeth31", isTeethTreated(prescriptionDto, "31"));
        params.put("teeth32", isTeethTreated(prescriptionDto, "32"));
        params.put("teeth33", isTeethTreated(prescriptionDto, "33"));
        params.put("teeth34", isTeethTreated(prescriptionDto, "34"));
        params.put("teeth35", isTeethTreated(prescriptionDto, "35"));
        params.put("teeth36", isTeethTreated(prescriptionDto, "36"));
        params.put("teeth37", isTeethTreated(prescriptionDto, "37"));
        params.put("teeth38", isTeethTreated(prescriptionDto, "38"));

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
        params.put("medicalHistoryList", new JRBeanCollectionDataSource(getPrescriptionMedicalHistoryList(prescriptionDto)));
        params.put("physicalExaminationList", new JRBeanCollectionDataSource(getPrescriptionPhysicalExaminationList(prescriptionDto)));
        params.put("historyList", new JRBeanCollectionDataSource(putHistoryListValue(prescriptionDto)));
        params.put("medicinesList", new JRBeanCollectionDataSource(putMedicineListValue(prescriptionDto)));
        params.put("dentalFindingsList", new JRBeanCollectionDataSource(putDentalFindingsListValue(prescriptionDto)));
        params.put("otherDentalFindingsList", new JRBeanCollectionDataSource(putOtherDentalFindingsListValue(prescriptionDto)));

        params.put("dentalTreatmentPlanAndExecutionList", new JRBeanCollectionDataSource(putDentalTreatmentPlanAndExecutionListValue(prescriptionDto)));

        JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }
}
