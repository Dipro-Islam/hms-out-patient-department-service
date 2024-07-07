package co.egen.somch.opd.service.builder;

import co.egen.somch.opd.dto.AgeWiseChronicDiseaseDto;
import co.egen.somch.opd.dto.report.PrescriptionDiseaseProfileReportDto;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PrescriptionReportBuilder {

  public static List<PrescriptionDiseaseProfileReportDto> buildPrescriptionDiseaseProfileReportDto(List<AgeWiseChronicDiseaseDto> reportDtoList) {
    Map<String, List<AgeWiseChronicDiseaseDto>> diseaseMap = reportDtoList.stream()
      .collect(Collectors.groupingBy(AgeWiseChronicDiseaseDto::getOpdLookupDetailName));
    return diseaseMap.entrySet().stream()
      .map(itm -> {
        var reportDto = new PrescriptionDiseaseProfileReportDto();
        AgeWiseChronicDiseaseDto dto = itm.getValue().stream().findFirst().orElseThrow();
        reportDto.setDiseaseName(dto.getOpdLookupDetailName());
        long age0To9 = itm.getValue().stream().filter(itm2 -> itm2.getAge() >= 0 && itm2.getAge() <= 9)
          .mapToLong(AgeWiseChronicDiseaseDto::getTotalCount)
          .sum();
        long age10To24 = itm.getValue().stream().filter(itm2 -> itm2.getAge() >= 10 && itm2.getAge() <= 24)
          .mapToLong(AgeWiseChronicDiseaseDto::getTotalCount)
          .sum();
        long age25To49 = itm.getValue().stream().filter(itm2 -> itm2.getAge() >= 25 && itm2.getAge() <= 49)
          .mapToLong(AgeWiseChronicDiseaseDto::getTotalCount)
          .sum();
        long age50To80 = itm.getValue().stream().filter(itm2 -> itm2.getAge() >= 50 && itm2.getAge() <= 80)
          .mapToLong(AgeWiseChronicDiseaseDto::getTotalCount)
          .sum();
        long age80Plus = itm.getValue().stream().filter(itm2 -> itm2.getAge() > 80)
          .mapToLong(AgeWiseChronicDiseaseDto::getTotalCount)
          .sum();
        reportDto.setAge0To9(age0To9 == 0 ? null : age0To9);
        reportDto.setAge10To24(age10To24 == 0 ? null : age10To24);
        reportDto.setAge25To49(age25To49 == 0 ? null : age25To49);
        reportDto.setAge50To80(age50To80 == 0 ? null : age50To80);
        reportDto.setAge80Plus(age80Plus == 0 ? null : age80Plus);
        reportDto.setTotalCount();
        return reportDto;
      }).sorted(Comparator.comparing(PrescriptionDiseaseProfileReportDto::getDiseaseName)).collect(Collectors.toList());
  }
}
