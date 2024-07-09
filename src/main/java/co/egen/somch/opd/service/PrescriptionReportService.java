package co.egen.somch.opd.service;


import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.controller.request_dto.PrescriptionChronicDiseaseSearchDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionDiagnosisSearchDto;
import co.egen.somch.opd.dto.AgeWiseChronicDiseaseDto;
import co.egen.somch.opd.service.builder.PrescriptionReportBuilder;
import co.egen.somch.opd.service.common.ReportResourceService;
import co.egen.somch.opd.service.enums.ReportResourceEnum;
import co.egen.somch.opd.service.query.PrescriptionChronicDiseaseQueryService;
import co.egen.somch.opd.service.query.PrescriptionDiagnosisQueryService;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.io.InputStream;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;

@Service
@RequiredArgsConstructor
public class PrescriptionReportService {

  private final ReportResourceService reportResourceService;
  private final PrescriptionDiagnosisQueryService prescriptionDiagnosisQueryService;
  private final Function<String, InputStream> function = this.getClass()::getResourceAsStream;

  public byte[] printDiseaseProfileReport(PrescriptionDiagnosisSearchDto searchDto) throws JRException {
    var reportDtoList = PrescriptionReportBuilder
      .buildPrescriptionDiseaseProfileReportDto(prescriptionDiagnosisQueryService
        .getAgeWiseChronicDiseaseDtoList(searchDto));

    InputStream reportFile = function.apply("/reports/jrxml/prescriptionDiseaseReportV1.jrxml");

    Map<String, Object> params = new HashMap<>();
    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("headerAddress", reportResourceService.getReportAddress());
    params.put("headerContact", reportResourceService.getReportContact());
    params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());
    params.put("fromDate", DateUtility.formatDate(searchDto.getFromDate()));
    params.put("toDate", DateUtility.formatDate(searchDto.getToDate()));
    params.put("departmentName", StringUtils.isNotEmpty(searchDto.getDepartmentId()) ? Objects.requireNonNullElse(searchDto.getDepartmentName(),""): "All");
    params.put("isRecordFound", CollectionUtils.isNotEmpty(reportDtoList));

    JasperPrint jasperPrint = JasperFillManager
      .fillReport(JasperCompileManager.compileReport(reportFile), params,
        CollectionUtils.isNotEmpty(reportDtoList) ?
          new JRBeanCollectionDataSource(reportDtoList) : new JREmptyDataSource());
    return JasperExportManager.exportReportToPdf(jasperPrint);
  }



}
