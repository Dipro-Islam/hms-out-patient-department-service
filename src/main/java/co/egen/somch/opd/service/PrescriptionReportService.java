package co.egen.somch.opd.service;


import co.egen.somch.common.dto.opd_service.request_dto.PrescriptionSearchDto;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.dto.report.PrescriptionDiseaseReportDto;
import co.egen.somch.opd.service.common.ReportResourceService;
import co.egen.somch.opd.service.enums.ReportResourceEnum;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.stereotype.Service;

import java.io.InputStream;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

@Service
@RequiredArgsConstructor
public class PrescriptionReportService {

  private final ReportResourceService reportResourceService;
  private final Function<String, InputStream> function = this.getClass()::getResourceAsStream;


  public byte[] printDiseaseProfile(PrescriptionSearchDto searchDto) throws JRException {

    var diseaseDtoList = List.of(
      PrescriptionDiseaseReportDto.builder().name("Disease 1").ageFrom0To9(1).ageFrom10To24(2).ageFrom25To49(3).ageFrom50To80(4).ageFrom80Plus(5).build(),
      PrescriptionDiseaseReportDto.builder().name("Disease 2").ageFrom0To9(3).ageFrom10To24(2).ageFrom25To49(1).ageFrom50To80(3).ageFrom80Plus(3).build(),
      PrescriptionDiseaseReportDto.builder().name("Disease 3").ageFrom0To9(5).ageFrom10To24(1).ageFrom25To49(3).ageFrom50To80(2).ageFrom80Plus(1).build()
    );

    InputStream reportFile = function.apply("/reports/jrxml/prescriptionDiseaseReportV1.jrxml");
    Map<String, Object> params = new HashMap<>();
    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("headerAddress", reportResourceService.getReportAddress());
    params.put("headerContact", reportResourceService.getReportContact());
    params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());
    params.put("fromDate", DateUtility.formatDate(searchDto.getFromDate()));
    params.put("toDate", DateUtility.formatDate(searchDto.getToDate()));
    params.put("isRecordFound", CollectionUtils.isNotEmpty(diseaseDtoList));
    JasperPrint jasperPrint = JasperFillManager
      .fillReport(JasperCompileManager.compileReport(reportFile), params,
        CollectionUtils.isNotEmpty(diseaseDtoList) ?
          new JRBeanCollectionDataSource(diseaseDtoList) : new JREmptyDataSource());
    return JasperExportManager.exportReportToPdf(jasperPrint);
  }



}
