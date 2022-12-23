package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.*;
import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.enums.opd_service.HeightType;
import co.egen.somch.common.enums.opd_service.OpdLookupEnum;
import co.egen.somch.common.enums.opd_service.PrescriptionType;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.controller.request_dto.OpdLookupDetailSearchDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionSearchDto;
import co.egen.somch.opd.dto.report.OphthalmologyExaminationReportDto;
import co.egen.somch.opd.proxy.registration_service.dto.EmployeeDepartmentProjection;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.service.common.ReportResourceService;
import co.egen.somch.opd.service.enums.ReportResourceEnum;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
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
    private final OpdLookupDetailService opdLookupDetailService;
    private static final DecimalFormat df = new DecimalFormat("0.00");

    public byte[] printGeneralPrescription(String id) throws Exception {

        InputStream reportFile = this.getClass().getResourceAsStream("/reports/jrxml/opd_general_prescriptionV1.jrxml");

        PrescriptionDto prescriptionDto = prescriptionService.getOnePrescription(new PrescriptionSearchDto().setId(id).setEnabled(true));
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
        params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());

        params.put("serviceId", prescriptionDto.getPatientRegId());
        params.put("patientName", prescriptionDto.getPatientName());
        params.put("coName", patientRegInfoDto.getPatientRegInfoCoDto().getCoName());
        params.put("gender", patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName());
        params.put("age", getAge(getDate(patientRegInfoDto.getPatientRegInfoBasicDto().getDob()), today(), AGE_SHORT_FORMATTER));
        params.put("doctorName", prescriptionDto.getPrescribedByName());
        params.put("doctorDegree1", null);
        params.put("doctorDegree2", null);
        params.put("doctorDegree3", null);

        params.put("clinicalId", prescriptionDto.getClinicalId());
        params.put("clinicalName", prescriptionDto.getClinicalName());
        params.put("medicoLegalId", prescriptionDto.getMedicoLegalId());
        params.put("medicoLegalName", prescriptionDto.getMedicoLegalName());
        params.put("deathId", prescriptionDto.getDeathId());
        params.put("deathName", prescriptionDto.getDeathName());
        params.put("isPoliceCase", prescriptionDto.getPoliceCaseFlag());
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

        /*params.put("adviceList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionAdviceDtoList().stream()
                .map(prescriptionAdviceDto -> prescriptionAdviceDto.setAdviceName(capitalizeSentenceCase(prescriptionAdviceDto.getAdviceName())))
          .collect(Collectors.toList())));*/

        List<VitalResponse> vitalResponseList = new ArrayList<>();
        Optional.ofNullable(getVitalFormattedText(prescriptionDto.getPrescriptionVitalDtoList()))
          .ifPresent(itm -> {
              VitalResponse vitalResponse = new VitalResponse();
              vitalResponse.setVital(itm.get("part1").concat(itm.get("part2")));
              vitalResponseList.add(vitalResponse);
          });
        params.put("vitalList", new JRBeanCollectionDataSource(vitalResponseList));

        params.put("allergyList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionAllergyDtoList()));

        /*params.put("chiefComplaintList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionChiefComplaintDtoList().stream()
                .map(prescriptionChiefComplaintDto -> {
                    prescriptionChiefComplaintDto.setChiefComplaint(capitalizeSentenceCase(prescriptionChiefComplaintDto.getChiefComplaint()));
                    if (Objects.nonNull(prescriptionChiefComplaintDto.getDuration())) {
                        prescriptionChiefComplaintDto.setDurationUnitName(prescriptionChiefComplaintDto.getDuration().intValue() + " " + capitalizeSentenceCase(prescriptionChiefComplaintDto.getDurationUnitName()));
                    } else {
                        prescriptionChiefComplaintDto.setDurationUnitName("");
                    }
                    return prescriptionChiefComplaintDto;
                }).collect(Collectors.toList())));*/

        params.put("chronicDiseaseList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionChronicDiseaseDtoList().stream()
          .map(prescriptionChronicDiseaseDto -> {
                //prescriptionChronicDiseaseDto.setChronicDiseaseName(capitalizeSentenceCase(prescriptionChronicDiseaseDto.getChronicDiseaseName()));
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
              //prescriptionPastHistoryDto.setPastHistory(capitalizeSentenceCase(prescriptionPastHistoryDto.getPastHistory()));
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

        List<PrescriptionTreatmentDto> prescriptionTreatmentDtoList = new ArrayList<>();

        if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionTreatmentDtoList())) {
            for (PrescriptionTreatmentDto prescriptionTreatmentDto : prescriptionDto.getPrescriptionTreatmentDtoList()) {
                String medication = "";
                /*if (Objects.nonNull(obj.getPrescriptionTreatmentDtoList().get(0).getPackTypeEnumValue())) {
                    medication = medication + obj.getPrescriptionMedicationDtoList().get(0).getPackTypeEnumValue() + " ";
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
                }*/

                prescriptionTreatmentDtoList.add(prescriptionTreatmentDto);

            }
        }


        params.put("medicinesList", new JRBeanCollectionDataSource(prescriptionTreatmentDtoList));


        JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }

    public byte[] printEmergencyPrescription(String id) throws Exception {

        InputStream reportFile = this.getClass().getResourceAsStream("/reports/jrxml/emergency_general_prescriptionV1.jrxml");

        PrescriptionDto prescriptionDto = prescriptionService.getOnePrescription(new PrescriptionSearchDto().setId(id).setEnabled(true));
        PatientRegInfoDto patientRegInfoDto = registrationSupport.getPatientRegInfo(PatientRegistrationSearch.builder()
                .patientRegId(prescriptionDto.getPatientRegId())
                .build());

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
        params.put("doctorDegree1", null);
        params.put("doctorDegree2", null);
        params.put("doctorDegree3", null);

        params.put("clinicalId", prescriptionDto.getClinicalId());
        params.put("clinicalName", prescriptionDto.getClinicalName());
        params.put("medicoLegalId", prescriptionDto.getMedicoLegalId());
        params.put("medicoLegalName", prescriptionDto.getMedicoLegalName());
        params.put("deathId", prescriptionDto.getDeathId());
        params.put("deathName", prescriptionDto.getDeathName());
        params.put("isPoliceCase", prescriptionDto.getPoliceCaseFlag());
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

        /*params.put("adviceList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionAdviceDtoList().stream()
                .map(prescriptionAdviceDto -> prescriptionAdviceDto.setAdviceName(capitalizeSentenceCase(prescriptionAdviceDto.getAdviceName())))
          .collect(Collectors.toList())));*/

        List<VitalResponse> vitalResponseList = new ArrayList<>();
        Optional.ofNullable(getVitalFormattedText(prescriptionDto.getPrescriptionVitalDtoList()))
                .ifPresent(itm -> {
                    VitalResponse vitalResponse = new VitalResponse();
                    vitalResponse.setVital(itm.get("part1").concat(itm.get("part2")));
                    vitalResponseList.add(vitalResponse);
                });
        params.put("vitalList", new JRBeanCollectionDataSource(vitalResponseList));

        params.put("allergyList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionAllergyDtoList()));

        /*params.put("chiefComplaintList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionChiefComplaintDtoList().stream()
                .map(prescriptionChiefComplaintDto -> {
                    prescriptionChiefComplaintDto.setChiefComplaint(capitalizeSentenceCase(prescriptionChiefComplaintDto.getChiefComplaint()));
                    if (Objects.nonNull(prescriptionChiefComplaintDto.getDuration())) {
                        prescriptionChiefComplaintDto.setDurationUnitName(prescriptionChiefComplaintDto.getDuration().intValue() + " " + capitalizeSentenceCase(prescriptionChiefComplaintDto.getDurationUnitName()));
                    } else {
                        prescriptionChiefComplaintDto.setDurationUnitName("");
                    }
                    return prescriptionChiefComplaintDto;
                }).collect(Collectors.toList())));*/

        params.put("chronicDiseaseList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionChronicDiseaseDtoList().stream()
                .map(prescriptionChronicDiseaseDto -> {
                            //prescriptionChronicDiseaseDto.setChronicDiseaseName(capitalizeSentenceCase(prescriptionChronicDiseaseDto.getChronicDiseaseName()));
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
                    //prescriptionPastHistoryDto.setPastHistory(capitalizeSentenceCase(prescriptionPastHistoryDto.getPastHistory()));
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

        List<PrescriptionTreatmentDto> prescriptionTreatmentDtoList = new ArrayList<>();

        if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionTreatmentDtoList())) {
            for (PrescriptionTreatmentDto prescriptionTreatmentDto : prescriptionDto.getPrescriptionTreatmentDtoList()) {
                String medication = "";
                /*if (Objects.nonNull(obj.getPrescriptionTreatmentDtoList().get(0).getPackTypeEnumValue())) {
                    medication = medication + obj.getPrescriptionMedicationDtoList().get(0).getPackTypeEnumValue() + " ";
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
                }*/

                prescriptionTreatmentDtoList.add(prescriptionTreatmentDto);

            }
        }


        params.put("medicinesList", new JRBeanCollectionDataSource(prescriptionTreatmentDtoList));


        JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }

    public byte[] printEyePrescription(String id) throws Exception {

        InputStream reportFile = this.getClass().getResourceAsStream("/reports/jrxml/eye_prescriptionPart1V1.jrxml");

        PrescriptionDto prescriptionDto = prescriptionService.getOnePrescription(new PrescriptionSearchDto().setId(id).setEnabled(true));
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
        params.put("doctorDegree1", null);
        params.put("doctorDegree2", null);
        params.put("doctorDegree3", null);

        params.put("clinicalId", prescriptionDto.getClinicalId());
        params.put("clinicalName", prescriptionDto.getClinicalName());
        params.put("medicoLegalId", prescriptionDto.getMedicoLegalId());
        params.put("medicoLegalName", prescriptionDto.getMedicoLegalName());
        params.put("deathId", prescriptionDto.getDeathId());
        params.put("deathName", prescriptionDto.getDeathName());
        params.put("isPoliceCase", prescriptionDto.getPoliceCaseFlag());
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

        /*params.put("adviceList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionAdviceDtoList().stream()
                .map(prescriptionAdviceDto -> prescriptionAdviceDto.setAdviceName(capitalizeSentenceCase(prescriptionAdviceDto.getAdviceName())))
          .collect(Collectors.toList())));*/

        List<VitalResponse> vitalResponseList = new ArrayList<>();
        Optional.ofNullable(getVitalFormattedText(prescriptionDto.getPrescriptionVitalDtoList()))
                .ifPresent(itm -> {
                    VitalResponse vitalResponse = new VitalResponse();
                    vitalResponse.setVital(itm.get("part1").concat(itm.get("part2")));
                    vitalResponseList.add(vitalResponse);
                });
        params.put("vitalList", new JRBeanCollectionDataSource(vitalResponseList));

        params.put("allergyList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionAllergyDtoList()));

        /*params.put("chiefComplaintList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionChiefComplaintDtoList().stream()
                .map(prescriptionChiefComplaintDto -> {
                    prescriptionChiefComplaintDto.setChiefComplaint(capitalizeSentenceCase(prescriptionChiefComplaintDto.getChiefComplaint()));
                    if (Objects.nonNull(prescriptionChiefComplaintDto.getDuration())) {
                        prescriptionChiefComplaintDto.setDurationUnitName(prescriptionChiefComplaintDto.getDuration().intValue() + " " + capitalizeSentenceCase(prescriptionChiefComplaintDto.getDurationUnitName()));
                    } else {
                        prescriptionChiefComplaintDto.setDurationUnitName("");
                    }
                    return prescriptionChiefComplaintDto;
                }).collect(Collectors.toList())));*/

        params.put("chronicDiseaseList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionChronicDiseaseDtoList().stream()
                .map(prescriptionChronicDiseaseDto -> {
                            //prescriptionChronicDiseaseDto.setChronicDiseaseName(capitalizeSentenceCase(prescriptionChronicDiseaseDto.getChronicDiseaseName()));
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
                    //prescriptionPastHistoryDto.setPastHistory(capitalizeSentenceCase(prescriptionPastHistoryDto.getPastHistory()));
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

        List<PrescriptionTreatmentDto> prescriptionTreatmentDtoList = new ArrayList<>();

        if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionTreatmentDtoList())) {
            for (PrescriptionTreatmentDto prescriptionTreatmentDto : prescriptionDto.getPrescriptionTreatmentDtoList()) {
                String medication = "";
                /*if (Objects.nonNull(obj.getPrescriptionTreatmentDtoList().get(0).getPackTypeEnumValue())) {
                    medication = medication + obj.getPrescriptionMedicationDtoList().get(0).getPackTypeEnumValue() + " ";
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
                }*/

                prescriptionTreatmentDtoList.add(prescriptionTreatmentDto);

            }
        }


        params.put("medicinesList", new JRBeanCollectionDataSource(prescriptionTreatmentDtoList));

        params.put("rightOphthalmologyDtoList", new JRBeanCollectionDataSource(getRightOphthalmologyExamination(
                prescriptionDto.getPrescriptionEyeDto())));
        params.put("leftOphthalmologyDtoList", new JRBeanCollectionDataSource(getLeftOphthalmologyExamination(
                prescriptionDto.getPrescriptionEyeDto())));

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
        params.put("doctorDegree1", null);
        params.put("doctorDegree2", null);
        params.put("doctorDegree3", null);

        params.put("clinicalId", prescriptionDto.getClinicalId());
        params.put("clinicalName", prescriptionDto.getClinicalName());
        params.put("medicoLegalId", prescriptionDto.getMedicoLegalId());
        params.put("medicoLegalName", prescriptionDto.getMedicoLegalName());
        params.put("deathId", prescriptionDto.getDeathId());
        params.put("deathName", prescriptionDto.getDeathName());
        params.put("isPoliceCase", prescriptionDto.getPoliceCaseFlag());
        params.put("policeCaseReason", prescriptionDto.getPoliceCaseReason());

        var departments = employeeDepartmentProjectionList.stream()
                .map(itm -> itm.getDepartmentName())
                .collect(Collectors.joining(", "));
        params.put("doctorDepartments", departments);

        params.put("doctorChamber", "SOMCH");
        params.put("departmentName", prescriptionDto.getDepartmentName());
        params.put("prescriptionId", prescriptionDto.getPrescriptionNcId());
        params.put("visitDateTime", DateUtility.getStringFromDateTime(prescriptionDto.getPrescriptionDate(), "dd/MM/yyyy hh:mm a"));

        params.put("prescriptionEyeDto", prescriptionDto.getPrescriptionEyeDto());

        params.put("rightSphDv",prescriptionDto.getPrescriptionEyeDto().getRightSphDv());
        params.put("rightSphNv",prescriptionDto.getPrescriptionEyeDto().getRightSphNv());
        params.put("rightCylDv",prescriptionDto.getPrescriptionEyeDto().getRightCylDv());
        params.put("rightCylNv",prescriptionDto.getPrescriptionEyeDto().getRightCylNv());
        params.put("rightAxisDv",prescriptionDto.getPrescriptionEyeDto().getRightAxisDv());
        params.put("rightAxisNv",prescriptionDto.getPrescriptionEyeDto().getRightAxisNv());
        params.put("rightVaDv",prescriptionDto.getPrescriptionEyeDto().getRightVaDv());
        params.put("rightVaNv",prescriptionDto.getPrescriptionEyeDto().getRightVaNv());

        params.put("leftSphDv",prescriptionDto.getPrescriptionEyeDto().getLeftSphDv());
        params.put("leftSphNv",prescriptionDto.getPrescriptionEyeDto().getLeftSphNv());
        params.put("leftCylDv",prescriptionDto.getPrescriptionEyeDto().getLeftCylDv());
        params.put("leftCylNv",prescriptionDto.getPrescriptionEyeDto().getLeftCylNv());
        params.put("leftAxisDv",prescriptionDto.getPrescriptionEyeDto().getLeftAxisDv());
        params.put("leftAxisNv",prescriptionDto.getPrescriptionEyeDto().getLeftAxisNv());
        params.put("leftVaDv",prescriptionDto.getPrescriptionEyeDto().getLeftVaDv());
        params.put("leftVaNv",prescriptionDto.getPrescriptionEyeDto().getLeftVaNv());

        params.put("additionalRight", prescriptionDto.getPrescriptionEyeDto().getRightAdd());
        params.put("additionalLeft", prescriptionDto.getPrescriptionEyeDto().getLeftAdd());

        params.put("ipd",prescriptionDto.getPrescriptionEyeDto().getIPd());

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
        params.put("doctorDegree1", null);
        params.put("doctorDegree2", null);
        params.put("doctorDegree3", null);

        params.put("clinicalId", prescriptionDto.getClinicalId());
        params.put("clinicalName", prescriptionDto.getClinicalName());
        params.put("medicoLegalId", prescriptionDto.getMedicoLegalId());
        params.put("medicoLegalName", prescriptionDto.getMedicoLegalName());
        params.put("deathId", prescriptionDto.getDeathId());
        params.put("deathName", prescriptionDto.getDeathName());
        params.put("isPoliceCase", prescriptionDto.getPoliceCaseFlag());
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

        params.put("dentalFindingsList", prescriptionDto.getPrescriptionDentalFindingDtoList());
        params.put("dentalTreatmentList", prescriptionDto.getPrescriptionDentalTreatmentPlanDtoList());

        // teeth 52
        List<OpdLookupEnum> lookupEnumKeyList = new ArrayList<>();
        lookupEnumKeyList.add(OpdLookupEnum.TOOTH);
        Page<OpdLookupDetailDto> opdLookupDetailDtoPage = opdLookupDetailService.getAllLookupDetail(OpdLookupDetailSearchDto.builder()
                .lookupEnumKeyList(lookupEnumKeyList)
                .build());
        List<String> teethNameList = opdLookupDetailDtoPage.stream().map(opdLookupDetailDto -> opdLookupDetailDto.getName()).collect(Collectors.toList());
        for(String teethName: teethNameList){
            params.put(teethName, false);
        }
        for(PrescriptionDentalTreatmentPlanDto dto: prescriptionDto.getPrescriptionDentalTreatmentPlanDtoList()) {
            params.put(dto.getTeethName(), dto.getTreat().booleanValue());
        }

        /*params.put("adviceList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionAdviceDtoList().stream()
                .map(prescriptionAdviceDto -> prescriptionAdviceDto.setAdviceName(capitalizeSentenceCase(prescriptionAdviceDto.getAdviceName())))
          .collect(Collectors.toList())));*/

        List<VitalResponse> vitalResponseList = new ArrayList<>();
        Optional.ofNullable(getVitalFormattedText(prescriptionDto.getPrescriptionVitalDtoList()))
                .ifPresent(itm -> {
                    VitalResponse vitalResponse = new VitalResponse();
                    vitalResponse.setVital(itm.get("part1").concat(itm.get("part2")));
                    vitalResponseList.add(vitalResponse);
                });
        params.put("vitalList", new JRBeanCollectionDataSource(vitalResponseList));

        params.put("allergyList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionAllergyDtoList()));

        /*params.put("chiefComplaintList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionChiefComplaintDtoList().stream()
                .map(prescriptionChiefComplaintDto -> {
                    prescriptionChiefComplaintDto.setChiefComplaint(capitalizeSentenceCase(prescriptionChiefComplaintDto.getChiefComplaint()));
                    if (Objects.nonNull(prescriptionChiefComplaintDto.getDuration())) {
                        prescriptionChiefComplaintDto.setDurationUnitName(prescriptionChiefComplaintDto.getDuration().intValue() + " " + capitalizeSentenceCase(prescriptionChiefComplaintDto.getDurationUnitName()));
                    } else {
                        prescriptionChiefComplaintDto.setDurationUnitName("");
                    }
                    return prescriptionChiefComplaintDto;
                }).collect(Collectors.toList())));*/

        params.put("chronicDiseaseList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionChronicDiseaseDtoList().stream()
                .map(prescriptionChronicDiseaseDto -> {
                            //prescriptionChronicDiseaseDto.setChronicDiseaseName(capitalizeSentenceCase(prescriptionChronicDiseaseDto.getChronicDiseaseName()));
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
                    //prescriptionPastHistoryDto.setPastHistory(capitalizeSentenceCase(prescriptionPastHistoryDto.getPastHistory()));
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

        List<PrescriptionTreatmentDto> prescriptionTreatmentDtoList = new ArrayList<>();

        if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionTreatmentDtoList())) {
            for (PrescriptionTreatmentDto prescriptionTreatmentDto : prescriptionDto.getPrescriptionTreatmentDtoList()) {
                String medication = "";
                /*if (Objects.nonNull(obj.getPrescriptionTreatmentDtoList().get(0).getPackTypeEnumValue())) {
                    medication = medication + obj.getPrescriptionMedicationDtoList().get(0).getPackTypeEnumValue() + " ";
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
                }*/

                prescriptionTreatmentDtoList.add(prescriptionTreatmentDto);

            }
        }


        params.put("medicinesList", new JRBeanCollectionDataSource(prescriptionTreatmentDtoList));


        JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }

    public byte[] printTherapyPrescription(String id) throws Exception {

        InputStream reportFile = this.getClass().getResourceAsStream("/reports/jrxml/therapy_prescriptionV1.jrxml");

        PrescriptionDto prescriptionDto = prescriptionService.getOnePrescription(new PrescriptionSearchDto().setId(id).setEnabled(true));
        PatientRegInfoDto patientRegInfoDto = registrationSupport.getPatientRegInfo(PatientRegistrationSearch.builder()
                .patientRegId(prescriptionDto.getPatientRegId())
                .build());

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
        params.put("doctorDegree1", null);
        params.put("doctorDegree2", null);
        params.put("doctorDegree3", null);

        params.put("clinicalId", prescriptionDto.getClinicalId());
        params.put("clinicalName", prescriptionDto.getClinicalName());
        params.put("medicoLegalId", prescriptionDto.getMedicoLegalId());
        params.put("medicoLegalName", prescriptionDto.getMedicoLegalName());
        params.put("deathId", prescriptionDto.getDeathId());
        params.put("deathName", prescriptionDto.getDeathName());
        params.put("isPoliceCase", prescriptionDto.getPoliceCaseFlag());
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

        params.put("therapyDtoList", prescriptionDto.getPrescriptionTherapyDtoList() );

        /*params.put("adviceList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionAdviceDtoList().stream()
                .map(prescriptionAdviceDto -> prescriptionAdviceDto.setAdviceName(capitalizeSentenceCase(prescriptionAdviceDto.getAdviceName())))
          .collect(Collectors.toList())));*/

        List<VitalResponse> vitalResponseList = new ArrayList<>();
        Optional.ofNullable(getVitalFormattedText(prescriptionDto.getPrescriptionVitalDtoList()))
                .ifPresent(itm -> {
                    VitalResponse vitalResponse = new VitalResponse();
                    vitalResponse.setVital(itm.get("part1").concat(itm.get("part2")));
                    vitalResponseList.add(vitalResponse);
                });
        params.put("vitalList", new JRBeanCollectionDataSource(vitalResponseList));

        params.put("allergyList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionAllergyDtoList()));

        /*params.put("chiefComplaintList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionChiefComplaintDtoList().stream()
                .map(prescriptionChiefComplaintDto -> {
                    prescriptionChiefComplaintDto.setChiefComplaint(capitalizeSentenceCase(prescriptionChiefComplaintDto.getChiefComplaint()));
                    if (Objects.nonNull(prescriptionChiefComplaintDto.getDuration())) {
                        prescriptionChiefComplaintDto.setDurationUnitName(prescriptionChiefComplaintDto.getDuration().intValue() + " " + capitalizeSentenceCase(prescriptionChiefComplaintDto.getDurationUnitName()));
                    } else {
                        prescriptionChiefComplaintDto.setDurationUnitName("");
                    }
                    return prescriptionChiefComplaintDto;
                }).collect(Collectors.toList())));*/

        params.put("chronicDiseaseList", new JRBeanCollectionDataSource(prescriptionDto.getPrescriptionChronicDiseaseDtoList().stream()
                .map(prescriptionChronicDiseaseDto -> {
                            //prescriptionChronicDiseaseDto.setChronicDiseaseName(capitalizeSentenceCase(prescriptionChronicDiseaseDto.getChronicDiseaseName()));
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
                    //prescriptionPastHistoryDto.setPastHistory(capitalizeSentenceCase(prescriptionPastHistoryDto.getPastHistory()));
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

        List<PrescriptionTreatmentDto> prescriptionTreatmentDtoList = new ArrayList<>();

        if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionTreatmentDtoList())) {
            for (PrescriptionTreatmentDto prescriptionTreatmentDto : prescriptionDto.getPrescriptionTreatmentDtoList()) {
                String medication = "";
                /*if (Objects.nonNull(obj.getPrescriptionTreatmentDtoList().get(0).getPackTypeEnumValue())) {
                    medication = medication + obj.getPrescriptionMedicationDtoList().get(0).getPackTypeEnumValue() + " ";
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
                }*/

                prescriptionTreatmentDtoList.add(prescriptionTreatmentDto);

            }
        }


        params.put("medicinesList", new JRBeanCollectionDataSource(prescriptionTreatmentDtoList));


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


    private Map<String, String> getVitalFormattedText(List<PrescriptionVitalDto> vitalList) {

        var vitalOpt = vitalList.stream().findFirst();
        if (vitalOpt.isPresent()) {
            StringBuilder sb = new StringBuilder();
            if (Objects.nonNull(vitalOpt.get().getPulse())) {
                sb.append("Pulse: ").append(vitalOpt.get().getPulse());
            }
            if (Objects.nonNull(vitalOpt.get().getPulseType())) {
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

    private List getRightOphthalmologyExamination(PrescriptionEyeDto prescriptionEyeDto) {
        List<OphthalmologyExaminationReportDto> rightOpDtoList = new ArrayList<>();
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalVisualAcuityName())) {
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Visual Acuity>" + prescriptionEyeDto.getRightOphthalVisualAcuityName()
                            + ">" + prescriptionEyeDto.getRightOphthalVisualAcuityValueName())
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalLightPerceptionName())) {
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Light Perception>" + prescriptionEyeDto.getRightOphthalLightPerceptionName())
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalColourPerceptionName())) {
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Colour Perception>" + prescriptionEyeDto.getRightOphthalColourPerceptionName())
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalVisualFieldName())) {
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Visual Field>" + prescriptionEyeDto.getRightOphthalVisualFieldName())
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalOcularMotilityName())) {
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Ocular Motility>" + prescriptionEyeDto.getRightOphthalOcularMotilityName())
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalEyelidName())) {
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Eyelid>" + prescriptionEyeDto.getRightOphthalEyelidName()
                            + ">" + prescriptionEyeDto.getRightOphthalEyelidValueName())
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalEyelidOther())) {
                rightDto.setText(rightDto.getText() + " Other>" + prescriptionEyeDto.getRightOphthalEyelidOther());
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
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Conjunctiva>" + prescriptionEyeDto.getRightOphthalConjunctivaName())
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalConjunctivaOther())) {
                rightDto.setText(rightDto.getText() + " Other>" + prescriptionEyeDto.getRightOphthalConjunctivaOther());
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
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Corneal>" + prescriptionEyeDto.getRightOphthalCornealName())
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalCornealOther())) {
                rightDto.setText(rightDto.getText() + " Other>" + prescriptionEyeDto.getRightOphthalCornealOther());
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
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Anterior Chamber>" + prescriptionEyeDto.getRightOphthalAnteriorChamberName())
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalAnteriorChamberOther())) {
                rightDto.setText(rightDto.getText() + " Other>" + prescriptionEyeDto.getRightOphthalAnteriorChamberOther());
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
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Angle of Anterior Chamber>" + prescriptionEyeDto.getRightOphthalAngleAnteriorChamberName())
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalAngleAnteriorChamberOther())) {
                rightDto.setText(rightDto.getText() + " Other>" + prescriptionEyeDto.getRightOphthalAngleAnteriorChamberOther());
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
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Iris>" + prescriptionEyeDto.getRightOphthalIrisName())
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalIrisOther())) {
                rightDto.setText(rightDto.getText() + " Other>" + prescriptionEyeDto.getRightOphthalIrisOther());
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
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Pupil>" + prescriptionEyeDto.getRightOphthalPupilName()
                            + ">" + prescriptionEyeDto.getRightOphthalPupilValueName())
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalPupilOther())) {
                rightDto.setText(rightDto.getText() + " Other>" + prescriptionEyeDto.getRightOphthalPupilOther());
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
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Crystalline Lens>" + prescriptionEyeDto.getRightOphthalCrystallineLensName())
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalCrystallineLensOther())) {
                rightDto.setText(rightDto.getText() + " Other>" + prescriptionEyeDto.getRightOphthalCrystallineLensOther());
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
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Direct Ophthalmoscopy>" + prescriptionEyeDto.getRightOphthalmoscopyName()
                            + ">" + prescriptionEyeDto.getRightOphthalmoscopyValue1Name()
                            + ">" + prescriptionEyeDto.getRightOphthalmoscopyValue2Name())
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalmoscopyValue1Other())) {
                rightDto.setText(rightDto.getText() + " Other>" + prescriptionEyeDto.getRightOphthalmoscopyValue1Other());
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

    private List getLeftOphthalmologyExamination(PrescriptionEyeDto prescriptionEyeDto){
        List<OphthalmologyExaminationReportDto> leftOpDtoList = new ArrayList<>();
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalVisualAcuityName())) {
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Visual Acuity>" + prescriptionEyeDto.getLeftOphthalVisualAcuityName()
                            + ">" + prescriptionEyeDto.getLeftOphthalVisualAcuityValueName())
                    .build();
            leftOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalLightPerceptionName())) {
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Light Perception>" + prescriptionEyeDto.getLeftOphthalLightPerceptionName())
                    .build();
            leftOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalColourPerceptionName())) {
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Colour Perception>" + prescriptionEyeDto.getLeftOphthalColourPerceptionName())
                    .build();
            leftOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalVisualFieldName())) {
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Visual Field>" + prescriptionEyeDto.getLeftOphthalVisualFieldName())
                    .build();
            leftOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalOcularMotilityName())) {
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Ocular Motility>" + prescriptionEyeDto.getLeftOphthalOcularMotilityName())
                    .build();
            leftOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalEyelidName())) {
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Eyelid>" + prescriptionEyeDto.getLeftOphthalEyelidName()
                            + ">" + prescriptionEyeDto.getLeftOphthalEyelidValueName())
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalEyelidOther())) {
                rightDto.setText(rightDto.getText() + " Other>" + prescriptionEyeDto.getLeftOphthalEyelidOther());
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
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Conjunctiva>" + prescriptionEyeDto.getLeftOphthalConjunctivaName())
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalConjunctivaOther())) {
                rightDto.setText(rightDto.getText() + " Other>" + prescriptionEyeDto.getLeftOphthalConjunctivaOther());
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
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Corneal>" + prescriptionEyeDto.getLeftOphthalCornealName())
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalCornealOther())) {
                rightDto.setText(rightDto.getText() + " Other>" + prescriptionEyeDto.getLeftOphthalCornealOther());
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
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Anterior Chamber>" + prescriptionEyeDto.getLeftOphthalAnteriorChamberName())
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalAnteriorChamberOther())) {
                rightDto.setText(rightDto.getText() + " Other>" + prescriptionEyeDto.getLeftOphthalAnteriorChamberOther());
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
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Angle of Anterior Chamber>" + prescriptionEyeDto.getLeftOphthalAngleAnteriorChamberName())
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalAngleAnteriorChamberOther())) {
                rightDto.setText(rightDto.getText() + " Other>" + prescriptionEyeDto.getLeftOphthalAngleAnteriorChamberOther());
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
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Iris>" + prescriptionEyeDto.getLeftOphthalIrisName())
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalIrisOther())) {
                rightDto.setText(rightDto.getText() + " Other>" + prescriptionEyeDto.getLeftOphthalIrisOther());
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
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Pupil>" + prescriptionEyeDto.getLeftOphthalPupilName()
                            + ">" + prescriptionEyeDto.getLeftOphthalPupilValueName())
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalPupilOther())) {
                rightDto.setText(rightDto.getText() + " Other>" + prescriptionEyeDto.getLeftOphthalPupilOther());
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
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Crystalline Lens>" + prescriptionEyeDto.getLeftOphthalCrystallineLensName())
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalCrystallineLensOther())) {
                rightDto.setText(rightDto.getText() + " Other>" + prescriptionEyeDto.getLeftOphthalCrystallineLensOther());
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
            OphthalmologyExaminationReportDto rightDto = OphthalmologyExaminationReportDto.builder()
                    .text("Direct Ophthalmoscopy>" + prescriptionEyeDto.getLeftOphthalmoscopyName()
                            + ">" + prescriptionEyeDto.getLeftOphthalmoscopyValue1Name()
                            + ">" + prescriptionEyeDto.getLeftOphthalmoscopyValue2Name())
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalmoscopyValue1Other())) {
                rightDto.setText(rightDto.getText() + " Other>" + prescriptionEyeDto.getLeftOphthalmoscopyValue1Other());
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
}
