package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.*;
import co.egen.somch.common.enums.opd_service.HeightType;
import co.egen.somch.common.enums.opd_service.InvestigationStatusEnum;
import co.egen.somch.common.enums.opd_service.InvestigationTypeEnum;
import co.egen.somch.common.enums.opd_service.MedicationType;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.dto.prescription_report.PrescriptionDentalTreatmentPlanReportDto;
import co.egen.somch.opd.dto.prescription_report.PrescriptionLabelReportDto;
import co.egen.somch.opd.dto.report.PrescriptionReportDto;
import co.egen.somch.opd.entity.Prescription;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.AgeUtil.AGE_SHORT_FORMATTER;
import static co.egen.somch.common.utill.AgeUtil.getAge;
import static co.egen.somch.common.utill.DateUtility.*;
import static co.egen.somch.common.utill.DateUtility.today;

public class PrescriptionReportUtil {

    private static final DecimalFormat df = new DecimalFormat("0.00");

    public static List<PrescriptionLabelReportDto> putChiefComplaintListValue(PrescriptionDto prescriptionDto) {
        return prescriptionDto.getPrescriptionChiefComplaintDtoList().stream()
                .map(prescriptionChiefComplaintDto -> {
                    PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
                    if (Objects.nonNull(prescriptionChiefComplaintDto.getUserInput())) {
                        prescriptionLabelReportDto.setText(capitalizeSentenceCase(prescriptionChiefComplaintDto.getUserInput()));
                    } else {
                        prescriptionLabelReportDto.setText(capitalizeSentenceCase(prescriptionChiefComplaintDto.getOpdLookupDetailName()));
                    }

                    if (Objects.nonNull(prescriptionChiefComplaintDto.getDuration())) {
                        prescriptionLabelReportDto.setText(prescriptionLabelReportDto.getText()
                                + " " + prescriptionChiefComplaintDto.getDuration().intValue()
                                + " " + capitalizeSentenceCase(prescriptionChiefComplaintDto.getDurationUnitName()));
                    }
                    return prescriptionLabelReportDto;
                }).collect(Collectors.toList());
    }

    public static List<PrescriptionLabelReportDto> putPastHistoryListValue(PrescriptionDto prescriptionDto) {
        return prescriptionDto.getPrescriptionPastHistoryDtoList().stream()
                .map(prescriptionPastHistoryDto -> {
                    PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
                    if (Objects.nonNull(prescriptionPastHistoryDto.getUserInput())) {
                        prescriptionLabelReportDto.setText(capitalizeSentenceCase(prescriptionPastHistoryDto.getUserInput()));
                    } else {
                        prescriptionLabelReportDto.setText(capitalizeSentenceCase(prescriptionPastHistoryDto.getOpdLookupDetailName()));
                    }
                    if (Objects.nonNull(prescriptionPastHistoryDto.getDuration())) {
                        prescriptionLabelReportDto.setText(prescriptionLabelReportDto.getText()
                                + " " + prescriptionPastHistoryDto.getDuration().intValue()
                                + " " + capitalizeSentenceCase(prescriptionPastHistoryDto.getDurationUnitName()));
                    }
                    return prescriptionLabelReportDto;
                }).collect(Collectors.toList());
    }

    public static List<PrescriptionLabelReportDto> putChronicDiseaseListValue(PrescriptionDto prescriptionDto) {
        return prescriptionDto.getPrescriptionChronicDiseaseDtoList().stream()
                .map(prescriptionChronicDiseaseDto -> {
                            PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
                            if (Objects.nonNull(prescriptionChronicDiseaseDto.getUserInput())) {
                                prescriptionLabelReportDto.setText(capitalizeSentenceCase(prescriptionChronicDiseaseDto.getUserInput()));
                            } else {
                                prescriptionLabelReportDto.setText(capitalizeSentenceCase(prescriptionChronicDiseaseDto.getOpdLookupDetailName()));
                            }
                            if (Objects.nonNull(prescriptionChronicDiseaseDto.getDuration())) {
                                prescriptionLabelReportDto.setText(prescriptionLabelReportDto.getText()
                                        + " " + prescriptionChronicDiseaseDto.getDuration().intValue()
                                        + " " + capitalizeSentenceCase(prescriptionChronicDiseaseDto.getDurationUnitName()));
                            }
                            return prescriptionLabelReportDto;
                        }
                ).collect(Collectors.toList());
    }

    public static List<PrescriptionLabelReportDto> putAllergyListValue(PrescriptionDto prescriptionDto) {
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

    public static List<PrescriptionLabelReportDto> putVitalListValue(PrescriptionDto prescriptionDto) {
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

  public static List<PrescriptionLabelReportDto> putInvestigationPathologyListValue(PrescriptionDto prescriptionDto) {
    List<PrescriptionLabelReportDto> resultList = new ArrayList<>();
    for (PrescriptionInvestigationDto dto : prescriptionDto.getPrescriptionInvestigationDtoList()) {
      if ((StringUtils.isNotEmpty(dto.getInvestigationName())) &&
          (Objects.nonNull(dto.getInvestigationTypeEnumKey()) &&
              dto.getInvestigationStatusEnumKey().equals(InvestigationStatusEnum.CURRENT_INVESTIGATION) &&
              !dto.getInvestigationTypeEnumKey().equals(InvestigationTypeEnum.RADIOLOGY))) {
        PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
        prescriptionLabelReportDto.setText(dto.getInvestigationName() + "(" + dto.getDepartmentName() + ")");
        resultList.add(prescriptionLabelReportDto);
      }
    }
    return resultList;
  }

  public static List<PrescriptionLabelReportDto> putInvestigationRadiologyListValue(PrescriptionDto prescriptionDto) {
    List<PrescriptionLabelReportDto> resultList = new ArrayList<>();
    for (PrescriptionInvestigationDto dto : prescriptionDto.getPrescriptionInvestigationDtoList()) {
      if ((StringUtils.isNotEmpty(dto.getInvestigationName())) &&
          (Objects.nonNull(dto.getInvestigationTypeEnumKey()) &&
              dto.getInvestigationStatusEnumKey().equals(InvestigationStatusEnum.CURRENT_INVESTIGATION) &&
              dto.getInvestigationTypeEnumKey().equals(InvestigationTypeEnum.RADIOLOGY))) {
        PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
        prescriptionLabelReportDto.setText(dto.getInvestigationName() + "(" + dto.getDepartmentName() + ")");
        resultList.add(prescriptionLabelReportDto);
      }
    }
    return resultList;
  }

    public static List<PrescriptionLabelReportDto> putInvestigationListValue(PrescriptionDto prescriptionDto) {
        List<PrescriptionLabelReportDto> resultList = new ArrayList<>();
        List<PrescriptionInvestigationDto> list = prescriptionDto.getPrescriptionInvestigationDtoList();
        boolean pathologyFlag = true;
        boolean radiologyFlag = true;
        for (PrescriptionInvestigationDto dto : list) {
            if ((StringUtils.isNotEmpty(dto.getInvestigationName())) &&
                    (Objects.nonNull(dto.getInvestigationTypeEnumKey()) &&
                            dto.getInvestigationStatusEnumKey().equals(InvestigationStatusEnum.CURRENT_INVESTIGATION) &&
                            !dto.getInvestigationTypeEnumKey().equals(InvestigationTypeEnum.RADIOLOGY))) {
                if (pathologyFlag) {
                    PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
                    prescriptionLabelReportDto.setText("&nbsp;&nbsp;&nbsp;<b>Pathology</b>");
                    resultList.add(prescriptionLabelReportDto);
                    pathologyFlag = false;
                }
                PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
                prescriptionLabelReportDto.setText("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;• " + dto.getInvestigationName() + "(" + dto.getDepartmentName() + ")");
                resultList.add(prescriptionLabelReportDto);
            }
        }
        for (PrescriptionInvestigationDto dto : list) {
            if ((StringUtils.isNotEmpty(dto.getInvestigationName())) &&
                    (Objects.nonNull(dto.getInvestigationTypeEnumKey()) &&
                            dto.getInvestigationStatusEnumKey().equals(InvestigationStatusEnum.CURRENT_INVESTIGATION) &&
                            dto.getInvestigationTypeEnumKey().equals(InvestigationTypeEnum.RADIOLOGY))) {
                if (radiologyFlag) {
                    PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
                    prescriptionLabelReportDto.setText("&nbsp;&nbsp;&nbsp;<b>Radiology & Imaging</b>");
                    resultList.add(prescriptionLabelReportDto);
                    radiologyFlag = false;
                }
                PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
                prescriptionLabelReportDto.setText("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;• " + dto.getInvestigationName() + "(" + dto.getDepartmentName() + ")");
                resultList.add(prescriptionLabelReportDto);
            }
        }
        return resultList;
    }

    public static List<PrescriptionLabelReportDto> putInvestigationFindingsListValue(PrescriptionDto prescriptionDto) {
        return prescriptionDto.getPrescriptionInvestigationDtoList().stream()
                .filter(prescriptionInvestigationDto -> StringUtils.isNotEmpty(prescriptionInvestigationDto.getInvestigationFindingNote()) &&
                        StringUtils.isNotEmpty(prescriptionInvestigationDto.getInvestigationName()) &&
                        prescriptionInvestigationDto.getInvestigationStatusEnumKey().equals(InvestigationStatusEnum.PREVIOUS_INVESTIGATION))
                .map(prescriptionInvestigationDto -> {
                    PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
                    prescriptionLabelReportDto.setText(prescriptionInvestigationDto.getInvestigationName()
                            + " -> " + prescriptionInvestigationDto.getInvestigationFindingNote());
                    return prescriptionLabelReportDto;
                }).collect(Collectors.toList());
    }

    public static List<PrescriptionLabelReportDto> putDiagnosisListValue(PrescriptionDto prescriptionDto) {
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

    public static List<PrescriptionLabelReportDto> putProcedureListValue(PrescriptionDto prescriptionDto) {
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

    public static List<PrescriptionLabelReportDto> putAdviceListValue(PrescriptionDto prescriptionDto) {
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

    public static List<PrescriptionLabelReportDto> putHistoryListValue(PrescriptionDto prescriptionDto) {

        List<PrescriptionLabelReportDto> historyList = new ArrayList<>();

        if (StringUtils.isNotEmpty(prescriptionDto.getFamilyHistory())) {
            PrescriptionLabelReportDto familyHistoryDto = new PrescriptionLabelReportDto();
            familyHistoryDto.setText("Family History - " + prescriptionDto.getFamilyHistory());
            historyList.add(familyHistoryDto);
        }
        if (StringUtils.isNotEmpty(prescriptionDto.getDrugHistory())) {
            PrescriptionLabelReportDto drugHistoryDto = new PrescriptionLabelReportDto();
            drugHistoryDto.setText("Drug History - " + prescriptionDto.getDrugHistory());
            historyList.add(drugHistoryDto);
        }
        if (StringUtils.isNotEmpty(prescriptionDto.getPersonalHistory())) {
            PrescriptionLabelReportDto personalHistoryDto = new PrescriptionLabelReportDto();
            personalHistoryDto.setText("Personal History - " + prescriptionDto.getPersonalHistory());
            historyList.add(personalHistoryDto);
        }
        if (StringUtils.isNotEmpty(prescriptionDto.getTravelHistory())) {
            PrescriptionLabelReportDto travelHistoryDto = new PrescriptionLabelReportDto();
            travelHistoryDto.setText("Travel History - " + prescriptionDto.getTravelHistory());
            historyList.add(travelHistoryDto);
        }

        return historyList;
    }

    public static String putFollowupValue(PrescriptionDto prescriptionDto) {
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

    public static String putDisposalValue(PrescriptionDto prescriptionDto) {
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

    public static List<PrescriptionLabelReportDto> putMedicineListValue(PrescriptionDto prescriptionDto) {

      List<PrescriptionLabelReportDto> reportDtoList = new ArrayList<>();

      List<PrescriptionTreatmentDto> treatmentDtoList = prescriptionDto.getPrescriptionTreatmentDtoList();

      List<PrescriptionTreatmentDto> singleMedicineSingleDozeList = treatmentDtoList.stream()
          .filter(itm-> itm.getMedicationTypeKey().equals(MedicationType.SINGLE_MEDICATION_SINGLE_DOSE))
          .collect(Collectors.toList());

      List<PrescriptionLabelReportDto> singleMedicineSingleDozeReportDtoList = singleMedicineSingleDozeList.stream()
          .map(itm-> PrescriptionLabelReportDto.builder()
              .label(getMedicationText(itm))
              .text(getDozeText(itm))
              .build()).collect(Collectors.toList());

      reportDtoList.addAll(singleMedicineSingleDozeReportDtoList);

      List<PrescriptionTreatmentDto> singleMedicineMultiDozeList = treatmentDtoList.stream()
          .filter(itm-> itm.getMedicationTypeKey().equals(MedicationType.SINGLE_MEDICATION_MULTI_DOSE))
          .collect(Collectors.toList());

      Map<String, List<PrescriptionTreatmentDto>> singleMedicineMultiDozeListMap = singleMedicineMultiDozeList.stream()
          .collect(Collectors.groupingBy(PrescriptionTreatmentDto::getMedicineId));

      List<PrescriptionLabelReportDto> singleMedicineMultiDozeReportDtoList = singleMedicineMultiDozeListMap.entrySet().stream()
          .map(itm-> {
            var firstDto = itm.getValue().stream().findFirst().orElseThrow();
            return PrescriptionLabelReportDto.builder()
                .label(getMedicationText(firstDto))
                .text(itm.getValue().stream().map(doze-> getDozeText(doze)).collect(Collectors.joining("<br>")))
                .build();
          }).collect(Collectors.toList());

      reportDtoList.addAll(singleMedicineMultiDozeReportDtoList);

      List<PrescriptionTreatmentDto> multiMedicineSingleDozeList = treatmentDtoList.stream()
          .filter(itm-> itm.getMedicationTypeKey().equals(MedicationType.MULTI_MEDICATION_SINGLE_DOSE))
          .collect(Collectors.toList());

      Map<String, List<PrescriptionTreatmentDto>> multiMedicineSingleDozeListMap = multiMedicineSingleDozeList.stream()
          .collect(Collectors.groupingBy(PrescriptionTreatmentDto::getMultiMedicationRefId));

      List<PrescriptionLabelReportDto> multiMedicineSingleDozeReportDtoList = multiMedicineSingleDozeListMap.entrySet().stream()
          .map(itm-> PrescriptionLabelReportDto.builder()
              .label(itm.getValue().stream().map(doze-> getMedicationText(doze)).collect(Collectors.joining("+")))
              .text(itm.getValue().stream().map(doze-> getDozeText(doze)).collect(Collectors.joining("<br>")))
              .build()).collect(Collectors.toList());

      reportDtoList.addAll(multiMedicineSingleDozeReportDtoList);


      return reportDtoList;


//        return prescriptionDto.getPrescriptionTreatmentDtoList().stream().map(
//                prescriptionTreatmentDto -> {
//                    PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
//                    String medication = "";
//                    if (Objects.nonNull(prescriptionTreatmentDto.getPackTypeEnumValue())) {
//                        medication = medication + prescriptionTreatmentDto.getPackTypeEnumValue() + " ";
//                    }
//                    if (Objects.nonNull(prescriptionTreatmentDto.getMedicineName())) {
//                        medication = medication + prescriptionTreatmentDto.getMedicineName() + " ";
//                    }
//                    if (Objects.nonNull(prescriptionTreatmentDto.getGenericName())) {
//                        medication = medication + "(" + prescriptionTreatmentDto.getGenericName() + ") ";
//                    }
//                    if (Objects.nonNull(prescriptionTreatmentDto.getRouteName())) {
//                        medication = medication + "[" + prescriptionTreatmentDto.getRouteName() + "] ";
//                    }
//                    prescriptionLabelReportDto.setLabel(medication);
//
//                    String dose = "";
//                    if (Objects.nonNull(prescriptionTreatmentDto.getDoseName())) {
//                        dose = dose + prescriptionTreatmentDto.getDoseName() + " ";
//                    }
//                    if (Objects.nonNull(prescriptionTreatmentDto.getDuration())) {
//                        dose = dose + "[" + prescriptionTreatmentDto.getDuration() + " ";
//                    }
//                    if (Objects.nonNull(prescriptionTreatmentDto.getDurationUnitName())) {
//                        dose = dose + prescriptionTreatmentDto.getDurationUnitName() + "] ";
//                    }
//                    if (Objects.nonNull(prescriptionTreatmentDto.getTotalMedicine())) {
//                        dose = dose + "Qty " + prescriptionTreatmentDto.getTotalMedicine().intValue();
//                    }
//                    if (Objects.nonNull(prescriptionTreatmentDto.getContinueIndicator()) && prescriptionTreatmentDto.getContinueIndicator()) {
//                        dose = dose + " Continue";
//                    }
//                    if (Objects.nonNull(prescriptionTreatmentDto.getInstructionName())) {
//                        dose = dose + " " + prescriptionTreatmentDto.getInstructionName();
//                    }
//                    prescriptionLabelReportDto.setText(dose);
//                    return prescriptionLabelReportDto;
//                }).collect(Collectors.toList());
    }

    public static String getMedicationText(PrescriptionTreatmentDto prescriptionTreatmentDto) {
      String medication = "";
      if (Objects.nonNull(prescriptionTreatmentDto.getPackTypeEnumValue())) {
        medication = medication + prescriptionTreatmentDto.getPackTypeEnumValue() + " ";
      }
      if (Objects.nonNull(prescriptionTreatmentDto.getMedicineName())) {
        medication = medication +"<b>"+ prescriptionTreatmentDto.getMedicineName() + "</b>";
      }
      if (Objects.nonNull(prescriptionTreatmentDto.getGenericName())) {
        medication = medication + " (" + prescriptionTreatmentDto.getGenericName() + ")";
      }
      if (Objects.nonNull(prescriptionTreatmentDto.getRouteName())) {
        medication = medication + " [" + prescriptionTreatmentDto.getRouteName() + "]";
      }
      return medication.trim();
    }

    public static String getDozeText(PrescriptionTreatmentDto prescriptionTreatmentDto) {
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
      if (Objects.nonNull(prescriptionTreatmentDto.getTotalMedicine())) {
        dose = dose + "Qty " + prescriptionTreatmentDto.getTotalMedicine().intValue();
      }
      if (Objects.nonNull(prescriptionTreatmentDto.getContinueIndicator()) && prescriptionTreatmentDto.getContinueIndicator()) {
        dose = dose + " Continue";
      }
      if (Objects.nonNull(prescriptionTreatmentDto.getInstructionName())) {
        dose = dose + " " + prescriptionTreatmentDto.getInstructionName();
      }
      if (StringUtils.isNotEmpty(prescriptionTreatmentDto.getMedicineNote())) {
        dose = dose + " " + prescriptionTreatmentDto.getMedicineNote();
      }
      return dose;
    }

    public static Map<String, String> getVitalFormattedText(PrescriptionVitalDto vitalOpt) {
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

    public static String capitalizeSentenceCase(String str) {
        if (Objects.nonNull(str)) {
            return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
        }
        return null;
    }

    public static String checkValueIsNull(String label, String value) {
        return value != null ? label + ">" + value : "";
    }

    public static List<PrescriptionLabelReportDto> putRightOphthalmologyExaminationValue(PrescriptionEyeDto prescriptionEyeDto) {

        if (Objects.isNull(prescriptionEyeDto)) {
            return new ArrayList<>();
        }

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
                    .text(checkValueIsNull("Visual Field", prescriptionEyeDto.getRightOphthalVisualFieldName())
                            + checkValueIsNull("", prescriptionEyeDto.getRightOphthalVisualFieldValueName()))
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
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalAngleAnteriorChamberName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Angle of Anterior Chamber", prescriptionEyeDto.getRightOphthalAngleAnteriorChamberName()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalAngleAnteriorChamberOther())) {
                rightDto.setText(rightDto.getText() + checkValueIsNull(" Other", prescriptionEyeDto.getRightOphthalAngleAnteriorChamberOther()));
            }
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalIrisName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Iris", prescriptionEyeDto.getRightOphthalIrisName()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalIrisOther())) {
                rightDto.setText(rightDto.getText() + checkValueIsNull(" Other", prescriptionEyeDto.getRightOphthalIrisOther()));
            }
            rightOpDtoList.add(rightDto);
        }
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
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalCrystallineLensName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Crystalline Lens", prescriptionEyeDto.getRightOphthalCrystallineLensName()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalCrystallineLensOther())) {
                rightDto.setText(rightDto.getText() + checkValueIsNull(" Other", prescriptionEyeDto.getRightOphthalCrystallineLensOther()));
            }
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalmoscopyName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Direct Ophthalmoscopy", prescriptionEyeDto.getRightOphthalmoscopyName())
                            + checkValueIsNull("", prescriptionEyeDto.getRightOphthalmoscopyValue1Name())
                            + checkValueIsNull("", prescriptionEyeDto.getRightOphthalmoscopyValue2Name())
                            + checkValueIsNull("", prescriptionEyeDto.getRightOphthalmoscopyValue3Name()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOphthalmoscopyValue1Other())) {
                rightDto.setText(rightDto.getText() + checkValueIsNull(" Other", prescriptionEyeDto.getRightOphthalmoscopyValue1Other()));
            }
            rightOpDtoList.add(rightDto);
        }
        return rightOpDtoList;
    }

    public static List<PrescriptionLabelReportDto> putLeftOphthalmologyExaminationValue(PrescriptionEyeDto prescriptionEyeDto) {
        if (Objects.isNull(prescriptionEyeDto)) {
            return new ArrayList<>();
        }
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
                    .text(checkValueIsNull("Visual Field", prescriptionEyeDto.getLeftOphthalVisualFieldName())
                            + checkValueIsNull("", prescriptionEyeDto.getLeftOphthalVisualFieldValueName()))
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
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalConjunctivaName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Conjunctiva", prescriptionEyeDto.getLeftOphthalConjunctivaName()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalConjunctivaOther())) {
                rightDto.setText(rightDto.getText() + checkValueIsNull(" Other", prescriptionEyeDto.getLeftOphthalConjunctivaOther()));
            }
            leftOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalCornealName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Corneal", prescriptionEyeDto.getLeftOphthalCornealName()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalCornealOther())) {
                rightDto.setText(rightDto.getText() + checkValueIsNull(" Other", prescriptionEyeDto.getLeftOphthalCornealOther()));
            }
            leftOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalAnteriorChamberName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Anterior Chamber", prescriptionEyeDto.getLeftOphthalAnteriorChamberName()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalAnteriorChamberOther())) {
                rightDto.setText(rightDto.getText() + checkValueIsNull(" Other", prescriptionEyeDto.getLeftOphthalAnteriorChamberOther()));
            }
            leftOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalAngleAnteriorChamberName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Angle of Anterior Chamber", prescriptionEyeDto.getLeftOphthalAngleAnteriorChamberName()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalAngleAnteriorChamberOther())) {
                rightDto.setText(rightDto.getText() + checkValueIsNull(" Other", prescriptionEyeDto.getLeftOphthalAngleAnteriorChamberOther()));
            }
            leftOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalIrisName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Iris", prescriptionEyeDto.getLeftOphthalIrisName()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalIrisOther())) {
                rightDto.setText(rightDto.getText() + checkValueIsNull(" Other", prescriptionEyeDto.getLeftOphthalIrisOther()));
            }
            leftOpDtoList.add(rightDto);
        }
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
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalCrystallineLensName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Crystalline Lens", prescriptionEyeDto.getLeftOphthalCrystallineLensName()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalCrystallineLensOther())) {
                rightDto.setText(rightDto.getText() + checkValueIsNull(" Other", prescriptionEyeDto.getLeftOphthalCrystallineLensOther()));
            }
            leftOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalmoscopyName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Direct Ophthalmoscopy", prescriptionEyeDto.getLeftOphthalmoscopyName())
                            + checkValueIsNull("", prescriptionEyeDto.getLeftOphthalmoscopyValue1Name())
                            + checkValueIsNull("", prescriptionEyeDto.getLeftOphthalmoscopyValue2Name())
                            + checkValueIsNull("", prescriptionEyeDto.getLeftOphthalmoscopyValue3Name()))
                    .build();
            if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOphthalmoscopyValue1Other())) {
                rightDto.setText(rightDto.getText() + checkValueIsNull(" Other", prescriptionEyeDto.getLeftOphthalmoscopyValue1Other()));
            }
            leftOpDtoList.add(rightDto);
        }
        return leftOpDtoList;
    }

    public static boolean isTeethTreated(PrescriptionDto prescriptionDto, String teethNcId) {
        Objects.requireNonNull(teethNcId);
        if (Objects.isNull(prescriptionDto.getPrescriptionDentalFindingDtoList()))
            return false;
        return prescriptionDto.getPrescriptionDentalFindingDtoList().stream()
                .filter(dto -> StringUtils.isNotEmpty(dto.getTeethNcId()))
                .filter(dto -> dto.getTeethNcId().trim().equals(teethNcId.trim())).findFirst().isPresent();
    }

    public static List<PrescriptionLabelReportDto> putDentalFindingsListValue(PrescriptionDto prescriptionDto) {
        return prescriptionDto.getPrescriptionDentalFindingDtoList().stream()
                .filter(itm -> StringUtils.isNotEmpty(itm.getTeethNcId()))
                .map(prescriptionDentalFindingDto -> {
                    PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
                    prescriptionLabelReportDto.setText(prescriptionDentalFindingDto.getTeethName() + ": ");
                    for (PrescriptionDentalFindingDetailDto prescriptionDentalFindingDetailDto : prescriptionDentalFindingDto.getPrescriptionDentalFindingDetailDtoList()) {
                        if(Objects.nonNull(prescriptionDentalFindingDetailDto.getUserInput())){
                            prescriptionLabelReportDto.setText(prescriptionLabelReportDto.getText() + prescriptionDentalFindingDetailDto.getUserInput() + ", ");
                        } else {
                            prescriptionLabelReportDto.setText(prescriptionLabelReportDto.getText() + prescriptionDentalFindingDetailDto.getOpdLookupDetailName() + ", ");
                        }
                    }
                    prescriptionLabelReportDto.setText(prescriptionLabelReportDto.getText().substring(0, prescriptionLabelReportDto.getText().length() - 2));
                    return prescriptionLabelReportDto;
                }).collect(Collectors.toList());
    }

    public static List<PrescriptionLabelReportDto> putOtherDentalFindingsListValue(PrescriptionDto prescriptionDto) {
        return prescriptionDto.getPrescriptionDentalFindingDtoList().stream()
                .filter(itm -> Objects.nonNull(itm.getOtherFindingFlag()) && itm.getOtherFindingFlag())
                .map(prescriptionDentalFindingDto -> {
                    PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
                    prescriptionLabelReportDto.setText(prescriptionDentalFindingDto.getOtherFinding());
                    return prescriptionLabelReportDto;
                }).collect(Collectors.toList());
    }

    public static List<PrescriptionDentalTreatmentPlanReportDto> putDentalTreatmentPlanAndExecutionListValue(PrescriptionDto prescriptionDto) {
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

    public static List<PrescriptionLabelReportDto> putPrescriptionTherapyListValue(PrescriptionDto prescriptionDto) {
        if (CollectionUtils.isEmpty(prescriptionDto.getPrescriptionTherapyDtoList())) {
            return List.of();
        }
        return prescriptionDto.getPrescriptionTherapyDtoList().stream()
                .map(prescriptionTherapyDto -> {
                    PrescriptionLabelReportDto reportDto = new PrescriptionLabelReportDto();
                    if(Objects.nonNull(prescriptionTherapyDto.getUserInput())){
                        reportDto.setText(prescriptionTherapyDto.getUserInput());
                    } else {
                        reportDto.setText(prescriptionTherapyDto.getOpdLookupDetailName());
                    }

                    if (Objects.nonNull(prescriptionTherapyDto.getDurationForTherapy())) {
                        reportDto.setText(reportDto.getText() + prescriptionTherapyDto.getDurationForTherapy()
                                + prescriptionTherapyDto.getDurationUnitNameForTherapy());
                    }
                    if (Objects.nonNull(prescriptionTherapyDto.getNumberOfSession())) {
                        reportDto.setText(reportDto.getText() + "(No. of Session: " + prescriptionTherapyDto.getNumberOfSession());
                    }
                    if (Objects.nonNull(prescriptionTherapyDto.getDurationForSession())) {
                        reportDto.setText(reportDto.getText() + " each session " + prescriptionTherapyDto.getDurationForSession()
                                + prescriptionTherapyDto.getDurationUnitNameForSession() + ")");
                    } else {
                        reportDto.setText(reportDto.getText() + ")");
                    }
                    return reportDto;
                }).collect(Collectors.toList());
    }

    public static PrescriptionReportDto toPrescriptionReportDto(Prescription prescription) {
        var reportDto = new PrescriptionReportDto();
        BeanUtils.copyProperties(prescription, reportDto);
        reportDto.setEmergencyPatientType(StringUtils
                .isNotEmpty(prescription.getMedicoLegalId()) ? "Medico Legal" : StringUtils
                .isNotEmpty(prescription.getClinicalId()) ? "Clinical" : "");
        reportDto.setMedicoLegalOrClinicalName(StringUtils
                .isNotEmpty(prescription.getMedicoLegalId()) ? prescription.getMedicoLegalName() : StringUtils
                .isNotEmpty(prescription.getClinicalId()) ? prescription.getClinicalName() : "");
        reportDto.setPrescriptionDate(prescription.getPrescriptionDate().toLocalDate());
        reportDto.setPrescriptionFormattedDate(DateUtility
                .getStringFromDateTime(prescription.getPrescriptionDate(), "dd/MM/yyyy"));
        reportDto.setAge(getAge(getDate(prescription.getDob().toString()), today(), AGE_SHORT_FORMATTER));
        reportDto.setDeathName(!StringUtils.isEmpty(prescription.getDeathName()) ? "Death" : "");
        return reportDto;
    }

    public static List<PrescriptionReportDto> toPrescriptionReportDtoList(List<Prescription> prescriptionList) {
        return prescriptionList.stream()
                .map(itm -> toPrescriptionReportDto(itm))
                .collect(Collectors.toList());
    }

    public static List<PrescriptionLabelReportDto> putRightOcularExaminationList(PrescriptionEyeDto prescriptionEyeDto) {

        if (Objects.isNull(prescriptionEyeDto)) {
            return new ArrayList<>();
        }

        List<PrescriptionLabelReportDto> rightOpDtoList = new ArrayList<>();
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOcularVaUaName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("VA (UA)", prescriptionEyeDto.getRightOcularVaUaName()))
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOcularRetinaName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Retina", prescriptionEyeDto.getRightOcularRetinaName()))
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOcularVaPhName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("VA (PH)", prescriptionEyeDto.getRightOcularVaPhName()))
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOcularVitreousName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Vitreous", prescriptionEyeDto.getRightOcularVitreousName()))
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOcularVaGlassName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("VA (Glass)", prescriptionEyeDto.getRightOcularVaGlassName()))
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOcularMotilityName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Ocular Motility", prescriptionEyeDto.getRightOcularMotilityName()))
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOcularEyelidName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Eye Lid", prescriptionEyeDto.getRightOcularEyelidName()))
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOcularIopName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("IOP", prescriptionEyeDto.getRightOcularIopName()))
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOcularEyelashName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("EyeLash", prescriptionEyeDto.getRightOcularEyelashName()))
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOcularScleraName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Sclera", prescriptionEyeDto.getRightOcularScleraName()))
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOcularCorneaName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Cornea", prescriptionEyeDto.getRightOcularCorneaName()))
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOcularChoroidName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Choroid", prescriptionEyeDto.getRightOcularChoroidName()))
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOcularConjuctivaFornicesName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Conjuctiva Fornices", prescriptionEyeDto.getRightOcularConjuctivaFornicesName()))
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOcularOpticNerveName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Optic Nerve", prescriptionEyeDto.getRightOcularOpticNerveName()))
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOcularAcName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("A/C", prescriptionEyeDto.getRightOcularAcName()))
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOcularCdName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("C:D", prescriptionEyeDto.getRightOcularCdName()))
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOcularPupilName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Pupil", prescriptionEyeDto.getRightOcularPupilName()))
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOcularAnteriorSegmentName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Anterior Segment", prescriptionEyeDto.getRightOcularAnteriorSegmentName()))
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOcularIrisName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Iris", prescriptionEyeDto.getRightOcularIrisName()))
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOcularPosteriorSegmentName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Posterior Segment", prescriptionEyeDto.getRightOcularPosteriorSegmentName()))
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOcularLensName())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Lens", prescriptionEyeDto.getRightOcularLensName()))
                    .build();
            rightOpDtoList.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getRightOcularN5Name())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("N5", prescriptionEyeDto.getRightOcularN5Name()))
                    .build();
            rightOpDtoList.add(rightDto);
        }
        return rightOpDtoList;
    }

    public static List<PrescriptionLabelReportDto> putLeftOcularExaminationList(PrescriptionEyeDto prescriptionEyeDto) {
        if (Objects.isNull(prescriptionEyeDto)) {
            return new ArrayList<>();
        }
        List<PrescriptionLabelReportDto> leftOpDtoList = new ArrayList<>();
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOcularVaUaName())) {
            PrescriptionLabelReportDto leftDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("VA (UA)", prescriptionEyeDto.getLeftOcularVaUaName()))
                    .build();
            leftOpDtoList.add(leftDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOcularRetinaName())) {
            PrescriptionLabelReportDto leftDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Retina", prescriptionEyeDto.getLeftOcularRetinaName()))
                    .build();
            leftOpDtoList.add(leftDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOcularVaPhName())) {
            PrescriptionLabelReportDto leftDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("VA (PH)", prescriptionEyeDto.getLeftOcularVaPhName()))
                    .build();
            leftOpDtoList.add(leftDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOcularVitreousName())) {
            PrescriptionLabelReportDto leftDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Vitreous", prescriptionEyeDto.getLeftOcularVitreousName()))
                    .build();
            leftOpDtoList.add(leftDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOcularVaGlassName())) {
            PrescriptionLabelReportDto leftDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("VA (Glass)", prescriptionEyeDto.getLeftOcularVaGlassName()))
                    .build();
            leftOpDtoList.add(leftDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOcularMotilityName())) {
            PrescriptionLabelReportDto leftDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Ocular Motility", prescriptionEyeDto.getLeftOcularMotilityName()))
                    .build();
            leftOpDtoList.add(leftDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOcularEyelidName())) {
            PrescriptionLabelReportDto leftDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Eye Lid", prescriptionEyeDto.getLeftOcularEyelidName()))
                    .build();
            leftOpDtoList.add(leftDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOcularIopName())) {
            PrescriptionLabelReportDto leftDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("IOP", prescriptionEyeDto.getLeftOcularIopName()))
                    .build();
            leftOpDtoList.add(leftDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOcularEyelashName())) {
            PrescriptionLabelReportDto leftDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("EyeLash", prescriptionEyeDto.getLeftOcularEyelashName()))
                    .build();
            leftOpDtoList.add(leftDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOcularScleraName())) {
            PrescriptionLabelReportDto leftDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Sclera", prescriptionEyeDto.getLeftOcularScleraName()))
                    .build();
            leftOpDtoList.add(leftDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOcularCorneaName())) {
            PrescriptionLabelReportDto leftDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Cornea", prescriptionEyeDto.getLeftOcularCorneaName()))
                    .build();
            leftOpDtoList.add(leftDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOcularChoroidName())) {
            PrescriptionLabelReportDto leftDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Choroid", prescriptionEyeDto.getLeftOcularChoroidName()))
                    .build();
            leftOpDtoList.add(leftDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOcularConjuctivaFornicesName())) {
            PrescriptionLabelReportDto leftDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Conjuctiva Fornices", prescriptionEyeDto.getLeftOcularConjuctivaFornicesName()))
                    .build();
            leftOpDtoList.add(leftDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOcularOpticNerveName())) {
            PrescriptionLabelReportDto leftDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Optic Nerve", prescriptionEyeDto.getLeftOcularOpticNerveName()))
                    .build();
            leftOpDtoList.add(leftDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOcularAcName())) {
            PrescriptionLabelReportDto leftDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("A/C", prescriptionEyeDto.getLeftOcularAcName()))
                    .build();
            leftOpDtoList.add(leftDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOcularCdName())) {
            PrescriptionLabelReportDto leftDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("C:D", prescriptionEyeDto.getLeftOcularCdName()))
                    .build();
            leftOpDtoList.add(leftDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOcularPupilName())) {
            PrescriptionLabelReportDto leftDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Pupil", prescriptionEyeDto.getLeftOcularPupilName()))
                    .build();
            leftOpDtoList.add(leftDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOcularAnteriorSegmentName())) {
            PrescriptionLabelReportDto leftDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Anterior Segment", prescriptionEyeDto.getLeftOcularAnteriorSegmentName()))
                    .build();
            leftOpDtoList.add(leftDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOcularIrisName())) {
            PrescriptionLabelReportDto leftDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Iris", prescriptionEyeDto.getLeftOcularIrisName()))
                    .build();
            leftOpDtoList.add(leftDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOcularPosteriorSegmentName())) {
            PrescriptionLabelReportDto leftDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Posterior Segment", prescriptionEyeDto.getLeftOcularPosteriorSegmentName()))
                    .build();
            leftOpDtoList.add(leftDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getLeftOcularN5Name())) {
            PrescriptionLabelReportDto leftDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("N5", prescriptionEyeDto.getLeftOcularN5Name()))
                    .build();
            leftOpDtoList.add(leftDto);
        }
        return leftOpDtoList;
    }

    public static List<PrescriptionLabelReportDto> getOcularExaminationRemarksList(PrescriptionEyeDto prescriptionEyeDto) {
        if (Objects.isNull(prescriptionEyeDto)) {
            return new ArrayList<>();
        }
        List<PrescriptionLabelReportDto> remarks = new ArrayList<>();

        if (StringUtils.isNotEmpty(prescriptionEyeDto.getOcularSpectacleUseHistory())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("History Of Spectacle Use", prescriptionEyeDto.getOcularSpectacleUseHistory()))
                    .build();
            remarks.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getOcularEyeExam())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Eye Examination", prescriptionEyeDto.getOcularEyeExam()))
                    .build();
            remarks.add(rightDto);
        }
        if (StringUtils.isNotEmpty(prescriptionEyeDto.getOcularRemarks())) {
            PrescriptionLabelReportDto rightDto = PrescriptionLabelReportDto.builder()
                    .text(checkValueIsNull("Remarks", prescriptionEyeDto.getOcularRemarks()))
                    .build();
            remarks.add(rightDto);
        }

        return remarks;
    }
}
