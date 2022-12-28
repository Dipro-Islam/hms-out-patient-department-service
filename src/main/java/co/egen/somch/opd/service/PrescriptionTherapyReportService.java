package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.dto.opd_service.PrescriptionVitalDto;
import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.enums.opd_service.HeightType;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.controller.request_dto.PrescriptionSearchDto;
import co.egen.somch.opd.dto.prescription_report.PrescriptionLabelReportDto;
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
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.AgeUtil.AGE_SHORT_FORMATTER;
import static co.egen.somch.common.utill.AgeUtil.getAge;
import static co.egen.somch.common.utill.DateUtility.*;

@Service
@RequiredArgsConstructor
public class PrescriptionTherapyReportService {
    private final ReportResourceService reportResourceService;
    private final PrescriptionService prescriptionService;
    private final RegistrationSupport registrationSupport;
    private static final DecimalFormat df = new DecimalFormat("0.00");
    private Function<String, InputStream> function = this.getClass()::getResourceAsStream;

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
}
