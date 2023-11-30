package co.egen.somch.opd.service.validator;

import co.egen.somch.common.dto.clinical_service.OtMedicationDto;
import co.egen.somch.common.dto.clinical_service.OtRequisitionDto;
import co.egen.somch.common.enums.clinical_service.OtMedicationTypeEnum;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.dto.report.OtMedicationReportDto;
import lombok.RequiredArgsConstructor;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PrescriptionIpdReportValidatorService {


  public String validateAndReturnPreOtBn(OtRequisitionDto otRequisitionDto) {
    if (StringUtils.isEmpty(otRequisitionDto.getBn())) {
      return "";
    }
    return otRequisitionDto.getBn();
  }

  public String validateAndReturnPreOtWn(OtRequisitionDto otRequisitionDto) {
    if (StringUtils.isEmpty(otRequisitionDto.getWn())) {
      return "";
    }
    return otRequisitionDto.getWn();
  }

  public String validateAndReturnPreOtRn(OtRequisitionDto otRequisitionDto) {
    if (StringUtils.isEmpty(otRequisitionDto.getRn())) {
      return "";
    }
    return otRequisitionDto.getRn();
  }

  public String validateAndReturnPreOtDx(OtRequisitionDto otRequisitionDto) {
    if (StringUtils.isEmpty(otRequisitionDto.getDx())) {
      return "";
    }
    return otRequisitionDto.getDx();
  }

  public String validateAndReturnPreOtNpo(OtRequisitionDto otRequisitionDto) {
    if (ObjectUtils.isEmpty(otRequisitionDto.getNpoDate())) {
      return "";
    }
    return String.format("NPO: From 12.00 midnight on %s", DateUtility.formatDate(otRequisitionDto.getNpoDate()));
  }

  public String validateAndReturnPreOtCleanAndShave(OtRequisitionDto otRequisitionDto) {
    if (StringUtils.isEmpty(otRequisitionDto.getCleanAndShaveNote())) {
      return "";
    }
    return String.format("Clean and shave the patients body from %s", otRequisitionDto.getCleanAndShaveNote());
  }

  public String validateAndReturnPreOtBath(OtRequisitionDto otRequisitionDto) {
    if (ObjectUtils.isEmpty(otRequisitionDto.getTakenAtDate()) || ObjectUtils.isEmpty(otRequisitionDto.getTakenAtTime())) {
      return "";
    }
    return String.format("Take bath with soap/betadine scrab at the morning before going operation." +
        "\nPlease send the patient at %s on %s", DateUtility.formatTime(otRequisitionDto.getTakenAtTime()),
        DateUtility.formatDate(otRequisitionDto.getTakenAtDate()));
  }

  public String validateAndReturnNmbPostOperativeOrder(OtRequisitionDto otRequisitionDto) {
    if (StringUtils.isEmpty(otRequisitionDto.getNmbPostOperativeOrder())) {
      return "";
    }
    return otRequisitionDto.getNmbPostOperativeOrder();
  }

  public String validateAndReturnInhalationPostOperativeOrder(OtRequisitionDto otRequisitionDto) {
    if (StringUtils.isEmpty(otRequisitionDto.getInhalationPostOperativeOrder())) {
      return "";
    }
    return otRequisitionDto.getInhalationPostOperativeOrder();
  }

  public String validateAndReturnOpSuctionPostOperativeOrder(OtRequisitionDto otRequisitionDto) {
    if (StringUtils.isEmpty(otRequisitionDto.getOpSuctionPostOperativeOrder())) {
      return "";
    }
    return otRequisitionDto.getOpSuctionPostOperativeOrder();
  }

  public String validateAndReturnNgSuctionPostOperativeOrder(OtRequisitionDto otRequisitionDto) {
    if (StringUtils.isEmpty(otRequisitionDto.getNgSuctionPostOperativeOrder())) {
      return "";
    }
    return otRequisitionDto.getNgSuctionPostOperativeOrder();
  }

  public List<OtMedicationReportDto> validateAndReturnPreOtMedicationList(OtRequisitionDto otRequisitionDto) {
    if (CollectionUtils.isEmpty(otRequisitionDto.getOtMedicationDtoList())) {
      return List.of();
    }
    return otRequisitionDto.getOtMedicationDtoList().stream()
        .filter(itm -> itm.getOtMedicationTypeEnumKey().equals(OtMedicationTypeEnum.PRE_OT))
        .map(this::toOtMedicationReportDto)
        .collect(Collectors.toList());
  }

  public List<OtMedicationReportDto> validateAndReturnPostOtMedicationList(OtRequisitionDto otRequisitionDto) {
    if (CollectionUtils.isEmpty(otRequisitionDto.getOtMedicationDtoList())) {
      return List.of();
    }
    return otRequisitionDto.getOtMedicationDtoList().stream()
        .filter(itm -> itm.getOtMedicationTypeEnumKey().equals(OtMedicationTypeEnum.POST_OT))
        .map(this::toOtMedicationReportDto)
        .collect(Collectors.toList());
  }

  public OtMedicationReportDto toOtMedicationReportDto(OtMedicationDto itm) {
    var reportDto = new OtMedicationReportDto();
    reportDto.setMedicineName(itm.getMedicineName());
    reportDto.setRouteName(itm.getRouteName());
    reportDto.setFrequency(Objects.requireNonNullElse(itm.getDoseName(), "")+" "+Objects.requireNonNullElse(itm.getInstructionName(), ""));
    if(ObjectUtils.isNotEmpty(itm.getDuration())) {
      reportDto.setDuration(itm.getDuration() +" "+itm.getDurationUnitName());
    }
    if(ObjectUtils.isNotEmpty(itm.getDoseQuantity())) {
      reportDto.setQuantity(String.valueOf(itm.getDoseQuantity()));
    }
    return reportDto;
  }

}
