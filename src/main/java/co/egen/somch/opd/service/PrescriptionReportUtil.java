package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.*;
import co.egen.somch.common.enums.opd_service.*;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.common.utill.NumberConversionUtil;
import co.egen.somch.opd.dto.prescription_report.PrescriptionDentalTreatmentPlanReportDto;
import co.egen.somch.opd.dto.prescription_report.PrescriptionLabelReportDto;
import co.egen.somch.opd.dto.report.PrescriptionReportDto;
import co.egen.somch.opd.entity.Prescription;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;

import java.text.DecimalFormat;
import java.util.*;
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

  public static List<PrescriptionLabelReportDto> putDiagnosisListValue(PrescriptionDto prescriptionDto, DiagnosisType diagnosisType) {
    return prescriptionDto.getPrescriptionDiagnosisDtoList().stream()
        .filter(itm-> itm.getDiagnosisType().equals(diagnosisType))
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

      List<PrescriptionTreatmentDto> treatmentDtoList = prescriptionDto.getPrescriptionTreatmentDtoList().stream()
          .sorted(Comparator.comparing(PrescriptionTreatmentDto::getTreatmentSerial, Comparator.nullsFirst(Comparator.naturalOrder())))
          .collect(Collectors.toList());

      List<MedicationType> medicationTypeList = treatmentDtoList.stream()
          .map(itm-> itm.getMedicationTypeKey())
          .distinct()
          .collect(Collectors.toList());

      return medicationTypeList.stream()
          .map(itm-> getMedicationTypeWisePrescriptionLabelReportDto(treatmentDtoList, itm))
          .flatMap(x-> x.stream())
          .sorted(Comparator.comparing(PrescriptionLabelReportDto::getTreatmentSerial, Comparator.nullsFirst(Comparator.naturalOrder())))
          .collect(Collectors.toList());
    }

    public static List<PrescriptionLabelReportDto> getMedicationTypeWisePrescriptionLabelReportDto
        (List<PrescriptionTreatmentDto> treatmentDtoList, MedicationType medicationType) {

      List<PrescriptionLabelReportDto> prescriptionLabelReportDtoList;

      switch (medicationType) {

        case SINGLE_MEDICATION_SINGLE_DOSE: {

          List<PrescriptionTreatmentDto> singleMedicineSingleDozeList = treatmentDtoList.stream()
              .filter(itm-> itm.getMedicationTypeKey().equals(MedicationType.SINGLE_MEDICATION_SINGLE_DOSE))
              .collect(Collectors.toList());

          prescriptionLabelReportDtoList = singleMedicineSingleDozeList.stream()
              .map(itm-> PrescriptionLabelReportDto.builder()
                  .label(getMedicationText(itm))
                  .text(getDozeText(itm) + (Objects.nonNull(itm.getTotalMedicine()) ? " Qty: "+ itm.getTotalMedicine().intValue(): ""))
                  .treatmentSerial(itm.getTreatmentSerial())
                  .build()
              ).collect(Collectors.toList());
          break;
        }

        case SINGLE_MEDICATION_MULTI_DOSE: {

          List<PrescriptionTreatmentDto> singleMedicineMultiDozeList = treatmentDtoList.stream()
              .filter(itm-> itm.getMedicationTypeKey().equals(MedicationType.SINGLE_MEDICATION_MULTI_DOSE))
              .collect(Collectors.toList());

          Map<String, List<PrescriptionTreatmentDto>> singleMedicineMultiDozeListMap = singleMedicineMultiDozeList.stream()
              .collect(Collectors.groupingBy(PrescriptionTreatmentDto::getMedicineId));

          prescriptionLabelReportDtoList = singleMedicineMultiDozeListMap.entrySet().stream()
              .map(itm-> {
                var firstDto = itm.getValue().stream().findFirst().orElseThrow();
                var totalQty = itm.getValue().stream()
                    .filter(doz-> Objects.nonNull(doz.getTotalMedicine())).mapToInt(doz-> doz.getTotalMedicine().intValue()).sum();
                return PrescriptionLabelReportDto.builder()
                    .label(getMedicationText(firstDto))
                    .text(itm.getValue().stream().map(PrescriptionReportUtil::getDozeText).distinct().collect(Collectors.joining("<br>")) + " Qty: "+ totalQty)
                    .treatmentSerial(firstDto.getTreatmentSerial())
                    .build();
              }).collect(Collectors.toList());
          break;
        }

        case MULTI_MEDICATION_SINGLE_DOSE: {

          List<PrescriptionTreatmentDto> multiMedicineSingleDozeList = treatmentDtoList.stream()
              .filter(itm-> itm.getMedicationTypeKey().equals(MedicationType.MULTI_MEDICATION_SINGLE_DOSE))
              .collect(Collectors.toList());

          Map<String, List<PrescriptionTreatmentDto>> multiMedicineSingleDozeListMap = multiMedicineSingleDozeList.stream()
              .collect(Collectors.groupingBy(PrescriptionTreatmentDto::getMultiMedicationRefId));

          prescriptionLabelReportDtoList = multiMedicineSingleDozeListMap.entrySet().stream()
              .map(itm-> PrescriptionLabelReportDto.builder()
                  .label(itm.getValue().stream().map(PrescriptionReportUtil::getMedicationText).collect(Collectors.joining("+")))
                  .text(itm.getValue().stream()
                      .map(PrescriptionReportUtil::getDozeText)
                      .distinct()
                      .collect(Collectors.joining("<br>")) + " Qty: "+ itm.getValue().stream()
                      .filter(doz-> Objects.nonNull(doz.getTotalMedicine())).mapToInt(doz-> doz.getTotalMedicine().intValue()).sum())
                  .treatmentSerial(itm.getValue().stream().findFirst().get().getTreatmentSerial())
                  .build()
              ).collect(Collectors.toList());
          break;
        }
        default:
          prescriptionLabelReportDtoList = new ArrayList<>();
          break;
      }
      return prescriptionLabelReportDtoList;
    }

    public static String getMedicationText(PrescriptionTreatmentDto prescriptionTreatmentDto) {
      String medication = "";
      if (Objects.nonNull(prescriptionTreatmentDto.getPackTypeEnumValue())) {
        medication = medication + prescriptionTreatmentDto.getPackTypeEnumValue() + " ";
      }
      if (Objects.nonNull(prescriptionTreatmentDto.getMedicineName())) {
        medication = medication +"<b>"+ prescriptionTreatmentDto.getMedicineName() + "</b>";
      }
//      if (Objects.nonNull(prescriptionTreatmentDto.getGenericName())) {
//        medication = medication + " (" + prescriptionTreatmentDto.getGenericName() + ")";
//      }
      if (Objects.nonNull(prescriptionTreatmentDto.getRouteName())) {
        medication = medication + " [" + prescriptionTreatmentDto.getRouteName() + "]";
      }
      return medication.trim();
    }

    public static String getDozeText(PrescriptionTreatmentDto dto) {
      StringBuilder doseBuilder = new StringBuilder();
      if (Objects.nonNull(dto.getDoseName())) {
        doseBuilder.append(dto.getDoseName()).append(" ");
      }
      if (Objects.nonNull(dto.getDuration())) {
        doseBuilder.append("[");
        doseBuilder.append(NumberConversionUtil.englishToBengaliNumber(dto.getDuration()));
        doseBuilder.append(" ");
      }
      if (Objects.nonNull(dto.getDurationUnitName())) {
        doseBuilder.append(dto.getDurationUnitName());
        doseBuilder.append("] ");
      }
//      if (Objects.nonNull(dto.getTotalMedicine())) {
//        doseBuilder.append("Qty ");
//        doseBuilder.append(dto.getTotalMedicine().intValue());
//      }
      if (Objects.nonNull(dto.getContinueIndicator()) && dto.getContinueIndicator()) {
        doseBuilder.append(" চলবে");
      }
      if (StringUtils.isNotEmpty(dto.getInstructionName())) {
        if(Objects.nonNull(dto.getContinueIndicator()) && dto.getContinueIndicator()) {
          doseBuilder.append(", ");
        }
        doseBuilder.append(dto.getInstructionName());
      }
      if (StringUtils.isNotEmpty(dto.getMedicineNote())) {
        if((Objects.nonNull(dto.getContinueIndicator()) && dto.getContinueIndicator())
            || StringUtils.isNotEmpty(dto.getInstructionName())) {
          doseBuilder.append(", ");
        } else {
          doseBuilder.append(" ");
        }
        doseBuilder.append(dto.getMedicineNote());
      }
      return doseBuilder.toString().trim();
    }

    public static Map<String, String> getVitalFormattedText(PrescriptionVitalDto vitalOpt) {
        if (Objects.nonNull(vitalOpt)) {
            StringBuilder sb = new StringBuilder();
            if (Objects.nonNull(vitalOpt.getPulseType()) && Objects.nonNull(vitalOpt.getPulse())) {
                sb.append("Pulse: ").append(vitalOpt.getPulse());
            }
            if (Objects.nonNull(vitalOpt.getPulseType()) && Objects.nonNull(vitalOpt.getPulse())) {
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
        if (StringUtils.isNotEmpty(str)) {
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
                .filter(itm -> Objects.nonNull(itm.getOtherFindingFlag())
                    && itm.getOtherFindingFlag()
                    && StringUtils.isNotEmpty(itm.getOtherFinding()))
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
        if(Objects.nonNull(prescription.getDob())) {
          reportDto.setAge(getAge(getDate(prescription.getDob().toString()), today(), AGE_SHORT_FORMATTER));
        }
        reportDto.setDeathName(!StringUtils.isEmpty(prescription.getDeathTypeEnumValue()) ? "Death" : "");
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


  public static List<PrescriptionLabelReportDto> getPrescriptionMedicalHistoryList(PrescriptionDto prescriptionDto) {

      if(CollectionUtils.isEmpty(prescriptionDto.getPrescriptionMedicalHistoryDtoList())) {
        return new ArrayList<>();
      }

      return prescriptionDto.getPrescriptionMedicalHistoryDtoList().stream()
          .filter(itm-> StringUtils.isNotEmpty(itm.getOpdLookupDetailName()))
          .map(itm-> PrescriptionLabelReportDto.builder()
              .text(itm.getOpdLookupDetailName()
                  .concat(StringUtils.isNotEmpty(itm.getNote()) ? " > ": "")
                  .concat(Objects.requireNonNullElse(itm.getNote(), "")))
              .build())
          .collect(Collectors.toList());
  }

  public static List<PrescriptionLabelReportDto> getPrescriptionPhysicalExaminationList(PrescriptionDto prescriptionDto) {

      var list = new ArrayList<PrescriptionLabelReportDto>();

      if(StringUtils.isNotEmpty(prescriptionDto.getGeneralExamination())) {
        list.add(PrescriptionLabelReportDto.builder()
                .text("General Examination > ".concat(prescriptionDto.getGeneralExamination()))
            .build());
      }
      if(StringUtils.isNotEmpty(prescriptionDto.getLocalExamination())) {
        list.add(PrescriptionLabelReportDto.builder()
                .text("Local Examination > ".concat(prescriptionDto.getLocalExamination()))
            .build());
      }
      if(StringUtils.isNotEmpty(prescriptionDto.getSystemicExamination())) {
        list.add(PrescriptionLabelReportDto.builder()
                .text("Systemic Examination > ".concat(prescriptionDto.getSystemicExamination()))
            .build());
      }

      return list;
  }


  public static String getDietText(PrescriptionDto prescriptionDto) {
      var builder = new StringBuilder();
//      if(StringUtils.isNotEmpty(prescriptionDto.getMealPlanName())) {
//        builder.append(prescriptionDto.getMealPlanName());
//      }
      if(StringUtils.isNotEmpty(prescriptionDto.getCateringDietName())) {
//        builder.append("(");
        builder.append(prescriptionDto.getCateringDietName());
//        builder.append(")");
      }
      return builder.toString();
  }

  public static String getOtSetupName(PrescriptionDto prescriptionDto) {
      if(StringUtils.isEmpty(prescriptionDto.getOtSetupName())) {
        return "";
      }
      return prescriptionDto.getOtSetupName();
  }

  public static String getProposedOtDate(PrescriptionDto prescriptionDto) {
    if(ObjectUtils.isEmpty(prescriptionDto.getOtProposeDate())) {
      return "";
    }
    return DateUtility.formatDate(prescriptionDto.getOtProposeDate().toLocalDate());
  }

  public static String getIpdTransferRequestDepartmentNameTo(PrescriptionDto prescriptionDto) {
    if(StringUtils.isEmpty(prescriptionDto.getIpdTransferRequestDepartmentNameTo())) {
      return "";
    }
    var builder = new StringBuilder();
    builder.append(prescriptionDto.getIpdTransferRequestDepartmentNameTo());
    if(StringUtils.isNotEmpty(getIpdTransferRequestWardNameTo(prescriptionDto))) {
      builder.append(" (");
      builder.append(getIpdTransferRequestWardNameTo(prescriptionDto));
      builder.append(")");
    }
    return builder.toString();
  }

  public static String getIpdTransferRequestWardNameTo(PrescriptionDto prescriptionDto) {
    if(StringUtils.isEmpty(prescriptionDto.getIpdTransferRequestWardNameTo())) {
      return "";
    }
    return prescriptionDto.getIpdTransferRequestWardNameTo();
  }

  public static List<PrescriptionLabelReportDto> getInvestigationPathologyList(PrescriptionDto prescriptionDto) {

    if(CollectionUtils.isEmpty(prescriptionDto.getPrescriptionInvestigationDtoList())) {
      return List.of();
    }
    return prescriptionDto.getPrescriptionInvestigationDtoList().stream()
        .filter(dto-> StringUtils.isNotEmpty(dto.getInvestigationName())
            && (Objects.nonNull(dto.getInvestigationTypeEnumKey())
            && dto.getInvestigationStatusEnumKey().equals(InvestigationStatusEnum.CURRENT_INVESTIGATION)
            && !dto.getInvestigationTypeEnumKey().equals(InvestigationTypeEnum.RADIOLOGY)))
        .map(dto-> {
          PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
          prescriptionLabelReportDto.setLabel(dto.getInvestigationName());
          prescriptionLabelReportDto.setText(Objects.requireNonNullElse(dto.getInvestigationFindingNote(),""));
          return prescriptionLabelReportDto;
        }).collect(Collectors.toList());
  }

  public static List<PrescriptionLabelReportDto> getInvestigationRadiologyList(PrescriptionDto prescriptionDto) {
      if(CollectionUtils.isEmpty(prescriptionDto.getPrescriptionInvestigationDtoList())) {
        return List.of();
      }

    return prescriptionDto.getPrescriptionInvestigationDtoList().stream()
        .filter(dto-> StringUtils.isNotEmpty(dto.getInvestigationName())
            && (Objects.nonNull(dto.getInvestigationTypeEnumKey())
            && dto.getInvestigationStatusEnumKey().equals(InvestigationStatusEnum.CURRENT_INVESTIGATION)
            && dto.getInvestigationTypeEnumKey().equals(InvestigationTypeEnum.RADIOLOGY)))
        .map(dto-> {
          PrescriptionLabelReportDto prescriptionLabelReportDto = new PrescriptionLabelReportDto();
          prescriptionLabelReportDto.setLabel(dto.getInvestigationName());
          prescriptionLabelReportDto.setText(Objects.requireNonNullElse(dto.getInvestigationFindingNote(),""));
          return prescriptionLabelReportDto;
        }).collect(Collectors.toList());
  }

  public static String getAdmissionRequestDepartmentName(PrescriptionDto prescriptionDto) {
    if(StringUtils.isEmpty(prescriptionDto.getAdmissionRequestDepartmentName())) {
      return "";
    }
    var builder = new StringBuilder();
    builder.append(prescriptionDto.getAdmissionRequestDepartmentName());
    if(StringUtils.isNotEmpty(getAdmissionRequestWardName(prescriptionDto))) {
      builder.append(" (");
      builder.append(getAdmissionRequestWardName(prescriptionDto));
      builder.append(")");
    }
    return builder.toString();
  }

  public static String getAdmissionRequestWardName(PrescriptionDto prescriptionDto) {
    if(StringUtils.isEmpty(prescriptionDto.getAdmissionRequestWardName())) {
      return "";
    }
    return prescriptionDto.getAdmissionRequestWardName();
  }
}
