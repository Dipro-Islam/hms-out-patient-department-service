package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.*;
import co.egen.somch.common.dto.opd_service.request_response.PrescriptionMedicationRequestResponseDto;
import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.enums.opd_service.HeightType;
import co.egen.somch.common.enums.opd_service.PrescriptionType;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.proxy.registration_service.dto.EmployeeDepartmentProjection;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.service.common.ReportResourceService;
import co.egen.somch.opd.service.enums.ReportResourceEnum;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.io.InputStream;
import java.text.DecimalFormat;
import java.util.*;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.AgeUtil.AGE_SHORT_FORMATTER;
import static co.egen.somch.common.utill.AgeUtil.getAge;
import static co.egen.somch.common.utill.DateUtility.*;
import static org.apache.logging.log4j.util.Strings.EMPTY;

@Service
@RequiredArgsConstructor
public class PrescriptionReportService {

    private final ReportResourceService reportResourceService;
    private final PrescriptionService prescriptionService;
    private final RegistrationSupport registrationSupport;
    private static final DecimalFormat df = new DecimalFormat("0.00");

    public byte[] printPrescriptionGeneral(String id, PrescriptionType prescriptionType) throws Exception {
        InputStream reportFile = null;
        if (PrescriptionType.OPD_GENERAL.equals(prescriptionType))
            reportFile = this.getClass().getResourceAsStream("/reports/jrxml/opd_general_prescriptionV1.jrxml");
        else if (PrescriptionType.EMERGENCY_GENERAL.equals(prescriptionType))
            reportFile = this.getClass().getResourceAsStream("/reports/jrxml/emergency_general_prescriptionV1.jrxml");

        PrescriptionDto prescriptionDto = prescriptionService.getPrescriptionById(id);
        PatientRegInfoDto patientRegInfoDto = registrationSupport.getPatientRegInfo(PatientRegistrationSearch.builder()
                .patientRegId(prescriptionDto.getPatientRegId())
                .build());
        EmployeeDto employeeDto = registrationSupport.getEmployeeById(prescriptionDto.getPrescribedById());

        //todo: need to check this method by mahadi vai
        List<EmployeeDepartmentProjection> employeeDepartmentProjectionList = Collections.EMPTY_LIST ;//registrationSupport.getAllEmployeeDepartmentByEmployeeId();
        var params = new HashMap<String, Object>();

        params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
        params.put("eGenerationLogo", reportResourceService.getResource(ReportResourceEnum.E_GENERATION_LOGO));
        params.put("marsLogo", reportResourceService.getResource(ReportResourceEnum.MARS_LOGO));
        params.put("serviceId", prescriptionDto.getPatientRegId());
        params.put("patientName", prescriptionDto.getPatientName());
        params.put("coName", patientRegInfoDto.getPatientRegInfoCoDto().getCoName());
        params.put("gender", patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName());

        params.put("age", getAge(getDate(patientRegInfoDto.getPatientRegInfoBasicDto().getDob()), today(), AGE_SHORT_FORMATTER));

        params.put("doctorName", prescriptionDto.getPrescribedByName());
        params.put("doctorDegree1", employeeDto.getDegree1());
        params.put("doctorDegree2", employeeDto.getDegree2());
        params.put("doctorDegree3", employeeDto.getDegree3());

        params.put("clinicalId", prescriptionDto.getClinicalId());
        params.put("clinicalName", prescriptionDto.getClinicalName());
        params.put("medicoLegalId", prescriptionDto.getMedicoLegalId());
        params.put("medicoLegalName", prescriptionDto.getMedicoLegalName());
        params.put("deathId", prescriptionDto.getDeathId());
        params.put("deathName", prescriptionDto.getDeathName());
        params.put("isPoliceCase", prescriptionDto.getIsPoliceCase());
        params.put("policeCaseReason", prescriptionDto.getPoliceCaseReason());

        var departments = employeeDepartmentProjectionList.stream()
                .map(itm -> itm.getDepartmentName())
                .collect(Collectors.joining(", "));
        params.put("doctorDepartments", departments);

        String disposal = "";
        if (Objects.nonNull(prescriptionDto.getDisposalName())) {
            disposal = disposal + capitalizeSentenceCase(prescriptionDto.getDisposalName()) + " ";
        }
        if (Objects.nonNull(prescriptionDto.getDisposalDuration())) {
            disposal = disposal + prescriptionDto.getDisposalDuration() + " ";
        }
        if (Objects.nonNull(prescriptionDto.getDisposalDurationUnitName())) {
            disposal = disposal + capitalizeSentenceCase(prescriptionDto.getDisposalDurationUnitName());
        }
        if (disposal.equals(EMPTY)) {
            params.put("disposal", null);
        } else {
            params.put("disposal", disposal);
        }
        params.put("referredHospital", prescriptionDto.getReferredHospitalName());
        params.put("referredDepartment", StringUtils.capitalize(prescriptionDto.getReferredDepartmentName()));
        params.put("referredDoctor", StringUtils.capitalize(prescriptionDto.getReferredDoctorName()));
        params.put("noteOrExamination", capitalizeSentenceCase(prescriptionDto.getNote()));

        if (Objects.nonNull(prescriptionDto.getFollowupDate())) {
            params.put("followupDate", getStringFromDate(prescriptionDto.getFollowupDate(), "dd/MM/yyyy"));
        } else {
            String followupDate = null;
            if (Objects.nonNull(prescriptionDto.getFollowupDuration())) {
                followupDate = prescriptionDto.getFollowupDuration() + " ";
            }
            if (Objects.nonNull(prescriptionDto.getFollowupDurationUnitName())) {
                followupDate = followupDate + prescriptionDto.getFollowupDurationUnitName();
            }
            params.put("followupDate", followupDate);
        }

        params.put("doctorChamber", "SOMCH");
        params.put("departmentName", prescriptionDto.getDepartmentName());
        params.put("prescriptionId", prescriptionDto.getPrescriptionNcId());
        params.put("visitDateTime", DateUtility.getStringFromDateTime(prescriptionDto.getPrescriptionDate(), "dd/MM/yyyy hh:mm a"));

        params.put("adviceList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionAdviceDtoList().stream()
                .map(prescriptionAdviceDto -> prescriptionAdviceDto.setAdviceName(capitalizeSentenceCase(prescriptionAdviceDto.getAdviceName()))).collect(Collectors.toList())));
        List<VitalResponse> vitalResponseList = new ArrayList<>();
        Optional.ofNullable(getVitalFormattedText(prescriptionDto.getPrescriptionVitalDtoList()))
                .ifPresent(itm -> {
                    VitalResponse vitalResponse = new VitalResponse();
                    vitalResponse.setVital(itm.get("part1").concat(itm.get("part2")));
                    vitalResponseList.add(vitalResponse);
                });
        params.put("vitalList", new JRBeanCollectionDataSource(vitalResponseList));

        params.put("allergyList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionAllergyDtoList()));

        params.put("chiefComplaintList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionChiefComplaintDtoList().stream()
                .map(prescriptionChiefComplaintDto -> {
                    prescriptionChiefComplaintDto.setChiefComplaint(capitalizeSentenceCase(prescriptionChiefComplaintDto.getChiefComplaint()));
                    if (Objects.nonNull(prescriptionChiefComplaintDto.getDuration())) {
                        prescriptionChiefComplaintDto.setDurationUnitName(prescriptionChiefComplaintDto.getDuration().intValue() + " " + capitalizeSentenceCase(prescriptionChiefComplaintDto.getDurationUnitName()));
                    } else {
                        prescriptionChiefComplaintDto.setDurationUnitName("");
                    }
                    return prescriptionChiefComplaintDto;
                }).collect(Collectors.toList())));

        params.put("chronicDiseaseList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionChronicDiseaseDtoList().stream()
                .map(prescriptionChronicDiseaseDto -> {
                            prescriptionChronicDiseaseDto.setChronicDiseaseName(capitalizeSentenceCase(prescriptionChronicDiseaseDto.getChronicDiseaseName()));
                            if (Objects.nonNull(prescriptionChronicDiseaseDto.getDuration())) {
                                prescriptionChronicDiseaseDto.setDurationUnitName(prescriptionChronicDiseaseDto.getDuration().intValue() + " " + capitalizeSentenceCase(prescriptionChronicDiseaseDto.getDurationUnitName()));
                            } else {
                                prescriptionChronicDiseaseDto.setDurationUnitName("");
                            }
                            return prescriptionChronicDiseaseDto;
                        }
                ).collect(Collectors.toList())));

        params.put("diagnosisList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionDiagnosisDtoList()));

        params.put("investigationPathologyList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionInvestigationDtoList().stream()
                .filter(prescriptionInvestigationDto -> (prescriptionInvestigationDto.getInvestigationFindingNote() == null) &&
                        (prescriptionInvestigationDto.getDepartmentType().equals("Pathology")))
                .collect(Collectors.toList())));

        params.put("investigationRadiologyList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionInvestigationDtoList().stream()
                .filter(prescriptionInvestigationDto -> (prescriptionInvestigationDto.getInvestigationFindingNote() == null) &&
                        (prescriptionInvestigationDto.getDepartmentType().equals("Radiology")))
                .collect(Collectors.toList())));

        params.put("investigationFindingsList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionInvestigationDtoList().stream()
                .filter(prescriptionInvestigationDto -> prescriptionInvestigationDto.getInvestigationFindingNote() != null)
                .map(prescriptionInvestigationDto -> {
                    prescriptionInvestigationDto.setInvestigationFindingNote(prescriptionInvestigationDto.getInvestigationName() + " " + prescriptionInvestigationDto.getInvestigationFindingNote());
                    return prescriptionInvestigationDto;
                }).collect(Collectors.toList())));

        params.put("pastHistoryList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionPastHistoryDtoList().stream()
                .map(prescriptionPastHistoryDto -> {
                    prescriptionPastHistoryDto.setPastHistory(capitalizeSentenceCase(prescriptionPastHistoryDto.getPastHistory()));
                    if (Objects.nonNull(prescriptionPastHistoryDto.getDuration())) {
                        prescriptionPastHistoryDto.setDurationUnitName(prescriptionPastHistoryDto.getDuration().intValue() + " " + capitalizeSentenceCase(prescriptionPastHistoryDto.getDurationUnitName()));
                    } else {
                        prescriptionPastHistoryDto.setDurationUnitName("");
                    }
                    return prescriptionPastHistoryDto;
                }).collect(Collectors.toList())));

        params.put("procedureList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionProcedureDtoList()));

        List<String> historyList = new ArrayList<>();
        historyList.add("Family History - " + prescriptionDto.getFamilyHistory());
        historyList.add("Drug History - " + prescriptionDto.getDrugHistory());
        historyList.add("Personal History - " + prescriptionDto.getPersonalHistory());
        historyList.add("Travel History - " + prescriptionDto.getTravelHistory());
        params.put("historyList", new JRBeanCollectionDataSource(historyList));

        List<ResponseMedicationDose> medicationDoseList = new ArrayList<>();

        if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionMedicationRequestResponseDtoList())) {
            for (PrescriptionMedicationRequestResponseDto obj : prescriptionDto.getPrescriptionMedicationRequestResponseDtoList()) {
                if (obj.getPrescriptionMedicationDtoList().size() == 1 && obj.getPrescriptionDoseDtoList().size() == 1) {
                    String medication = "";
                    if (Objects.nonNull(obj.getPrescriptionMedicationDtoList().get(0).getMedicinePackTypeName())) {
                        medication = medication + obj.getPrescriptionMedicationDtoList().get(0).getMedicinePackTypeName() + " ";
                    }
                    if (Objects.nonNull(obj.getPrescriptionMedicationDtoList().get(0).getMedicineName())) {
                        medication = medication + obj.getPrescriptionMedicationDtoList().get(0).getMedicineName() + " ";
                    }
                    if (Objects.nonNull(obj.getPrescriptionMedicationDtoList().get(0).getGenericName())) {
                        medication = medication + "(" + obj.getPrescriptionMedicationDtoList().get(0).getGenericName() + ") ";
                    }
                    if (Objects.nonNull(obj.getPrescriptionMedicationDtoList().get(0).getRouteName())) {
                        medication = medication + "[" + obj.getPrescriptionMedicationDtoList().get(0).getRouteName() + "] ";
                    }

                    String dose = "";
                    if (Objects.nonNull(obj.getPrescriptionDoseDtoList().get(0).getDosageName())) {
                        dose = dose + obj.getPrescriptionDoseDtoList().get(0).getDosageName() + " ";
                    }
                    if (Objects.nonNull(obj.getPrescriptionDoseDtoList().get(0).getDuration())) {
                        dose = dose + "[" + obj.getPrescriptionDoseDtoList().get(0).getDuration() + " ";
                    }
                    if (Objects.nonNull(obj.getPrescriptionDoseDtoList().get(0).getDurationUnitName())) {
                        dose = dose + obj.getPrescriptionDoseDtoList().get(0).getDurationUnitName() + "] ";
                    }
                    if (Objects.nonNull(obj.getPrescriptionDoseDtoList().get(0).getDosageQuantity())) {
                        dose = dose + "Qty " + obj.getPrescriptionDoseDtoList().get(0).getDosageQuantity();
                    }
                    if (Objects.nonNull(obj.getPrescriptionDoseDtoList().get(0).getContinueIndicator()) && obj.getPrescriptionDoseDtoList().get(0).getContinueIndicator()) {
                        dose = dose + " Continue";
                    }
                    if (Objects.nonNull(obj.getPrescriptionDoseDtoList().get(0).getInstructionName())) {
                        dose = dose + " " + obj.getPrescriptionDoseDtoList().get(0).getInstructionName();
                    }
                    ResponseMedicationDose responseMedicationDose = new ResponseMedicationDose();
                    responseMedicationDose.setMedication(medication);
                    responseMedicationDose.setDose(dose);
                    medicationDoseList.add(responseMedicationDose);
                } else if (obj.getPrescriptionMedicationDtoList().size() > 1 && obj.getPrescriptionDoseDtoList().size() == 1) {
                    String medication = "";
                    for (PrescriptionMedicationDto prescriptionMedicationDto : obj.getPrescriptionMedicationDtoList()) {
                        if (Objects.nonNull(prescriptionMedicationDto.getMedicinePackTypeName())) {
                            medication = medication + prescriptionMedicationDto.getMedicinePackTypeName() + " ";
                        }
                        if (Objects.nonNull(prescriptionMedicationDto.getMedicineName())) {
                            medication = medication + prescriptionMedicationDto.getMedicineName() + " ";
                        }
                        if (Objects.nonNull(prescriptionMedicationDto.getGenericName())) {
                            medication = medication + "(" + prescriptionMedicationDto.getGenericName() + ") ";
                        }
                        if (Objects.nonNull(prescriptionMedicationDto.getRouteName())) {
                            medication = medication + "[" + prescriptionMedicationDto.getRouteName() + "] ";
                        }
                        medication = medication + "<br/>";
                    }
                    String dose = "";
                    if (Objects.nonNull(obj.getPrescriptionDoseDtoList().get(0).getDosageName())) {
                        dose = dose + obj.getPrescriptionDoseDtoList().get(0).getDosageName() + " ";
                    }
                    if (Objects.nonNull(obj.getPrescriptionDoseDtoList().get(0).getDuration())) {
                        dose = dose + "[" + obj.getPrescriptionDoseDtoList().get(0).getDuration() + " ";
                    }
                    if (Objects.nonNull(obj.getPrescriptionDoseDtoList().get(0).getDurationUnitName())) {
                        dose = dose + obj.getPrescriptionDoseDtoList().get(0).getDurationUnitName() + "] ";
                    }
                    if (Objects.nonNull(obj.getPrescriptionDoseDtoList().get(0).getDosageQuantity())) {
                        dose = dose + "Qty " + obj.getPrescriptionDoseDtoList().get(0).getDosageQuantity();
                    }
                    if (Objects.nonNull(obj.getPrescriptionDoseDtoList().get(0).getContinueIndicator()) && obj.getPrescriptionDoseDtoList().get(0).getContinueIndicator()) {
                        dose = dose + " Continue";
                    }
                    if (Objects.nonNull(obj.getPrescriptionDoseDtoList().get(0).getInstructionName())) {
                        dose = dose + " " + obj.getPrescriptionDoseDtoList().get(0).getInstructionName();
                    }
                    ResponseMedicationDose responseMedicationDose = new ResponseMedicationDose();
                    responseMedicationDose.setMedication(medication);
                    responseMedicationDose.setDose(dose);
                    medicationDoseList.add(responseMedicationDose);
                } else if (obj.getPrescriptionMedicationDtoList().size() == 1 && obj.getPrescriptionDoseDtoList().size() > 1) {
                    String medication = "";
                    if (Objects.nonNull(obj.getPrescriptionMedicationDtoList().get(0).getMedicinePackTypeName())) {
                        medication = medication + obj.getPrescriptionMedicationDtoList().get(0).getMedicinePackTypeName() + " ";
                    }
                    if (Objects.nonNull(obj.getPrescriptionMedicationDtoList().get(0).getMedicineName())) {
                        medication = medication + obj.getPrescriptionMedicationDtoList().get(0).getMedicineName() + " ";
                    }
                    if (Objects.nonNull(obj.getPrescriptionMedicationDtoList().get(0).getGenericName())) {
                        medication = medication + "(" + obj.getPrescriptionMedicationDtoList().get(0).getGenericName() + ") ";
                    }
                    if (Objects.nonNull(obj.getPrescriptionMedicationDtoList().get(0).getRouteName())) {
                        medication = medication + "[" + obj.getPrescriptionMedicationDtoList().get(0).getRouteName() + "] ";
                    }

                    String dose = "";
                    for (PrescriptionDoseDto prescriptionDoseDto : obj.getPrescriptionDoseDtoList()) {
                        if (Objects.nonNull(prescriptionDoseDto.getDosageName())) {
                            dose = dose + prescriptionDoseDto.getDosageName() + " ";
                        }
                        if (Objects.nonNull(prescriptionDoseDto.getDuration())) {
                            dose = dose + "[" + prescriptionDoseDto.getDuration() + " ";
                        }
                        if (Objects.nonNull(prescriptionDoseDto.getDurationUnitName())) {
                            dose = dose + prescriptionDoseDto.getDurationUnitName() + "] ";
                        }
                        if (Objects.nonNull(prescriptionDoseDto.getDosageQuantity())) {
                            dose = dose + "Qty " + prescriptionDoseDto.getDosageQuantity();
                        }
                        if (Objects.nonNull(prescriptionDoseDto.getContinueIndicator()) && prescriptionDoseDto.getContinueIndicator()) {
                            dose = dose + " Continue";
                        }
                        if (Objects.nonNull(prescriptionDoseDto.getInstructionName())) {
                            dose = dose + " " + prescriptionDoseDto.getInstructionName();
                        }
                        dose = dose + "<br/>";
                    }
                    ResponseMedicationDose responseMedicationDose = new ResponseMedicationDose();
                    responseMedicationDose.setMedication(medication);
                    responseMedicationDose.setDose(dose);
                    medicationDoseList.add(responseMedicationDose);
                }
            }
        }


        params.put("medicinesList", new JRBeanCollectionDataSource(medicationDoseList));


        JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }

    public static class VitalResponse {
        String vital;

        public String getVital() {
            return vital;
        }

        public void setVital(String vital) {
            this.vital = vital;
        }
    }

    public static class ResponseMedicationDose {
        String medication;
        String dose;

        public String getMedication() {
            return medication;
        }

        public void setMedication(String medication) {
            this.medication = medication;
        }

        public String getDose() {
            return dose;
        }

        public void setDose(String dose) {
            this.dose = dose;
        }
    }


    private Map<String, String> getVitalFormattedText(List<PrescriptionVitalDto> vitalList) {

        var vitalOpt = vitalList.stream().findFirst();
        if (vitalOpt.isPresent()) {
            StringBuilder sb = new StringBuilder();
            if (Objects.nonNull(vitalOpt.get().getPulse())) {
                sb.append("Pulse: ").append(vitalOpt.get().getPulse());
            }
            if (Objects.nonNull(vitalOpt.get().getPulseType().getValue())) {
                sb.append(" bpm: ").append(vitalOpt.get().getPulseType().getValue());
            }
            if (Objects.nonNull(vitalOpt.get().getBloodPressureSys())) {
                sb.append(", BP: ").append(vitalOpt.get().getBloodPressureSys().intValue());
            }
            if (Objects.nonNull(vitalOpt.get().getBloodPressureDia())) {
                sb.append("/").append(vitalOpt.get().getBloodPressureDia().intValue()).append(" mm of Hg");
            }
            if (Objects.nonNull(vitalOpt.get().getTemperature())) {
                sb.append(", Temp: ").append(vitalOpt.get().getTemperature()).append("°F");
            }
            StringBuilder sb2 = new StringBuilder();
            if (Objects.nonNull(vitalOpt.get().getHeightCm())) {
                if (HeightType.FEET.equals(vitalOpt.get().getHeightType())) {
                    double dCentimeter = vitalOpt.get().getHeightCm();
                    int feetPart = (int) Math.floor((dCentimeter / 2.54) / 12);
                    int inchesPart = (int) Math.ceil((dCentimeter / 2.54) - (feetPart * 12));
                    sb2.append(", HT: ").append(feetPart).append(" ft ");
                    sb2.append(inchesPart).append(" inch");
                } else {
                    sb2.append(", HT: ").append(vitalOpt.get().getHeightCm()).append(" cm");
                }
            }
            if (Objects.nonNull(vitalOpt.get().getWeight())) {
                sb2.append(", WT: ").append(vitalOpt.get().getWeight()).append(" kg");
            }
            if (Objects.nonNull(vitalOpt.get().getBmi()) && !vitalOpt.get().getBmi().isNaN()) {
                sb2.append(", BMI: ").append(df.format(vitalOpt.get().getBmi())).append(" kg/m\u00B2");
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

}
