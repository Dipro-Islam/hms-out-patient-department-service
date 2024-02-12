package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.TeleMedicineEntrySearchDto;
import co.egen.somch.opd.entity.QTeleMedicineEntry;
import co.egen.somch.opd.entity.QTeleMedicineEntryDetail;
import com.querydsl.core.BooleanBuilder;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class TeleMedicineEntryPredicate {
  private static final QTeleMedicineEntry qTeleMedicineEntry = QTeleMedicineEntry.teleMedicineEntry;
  private static final QTeleMedicineEntryDetail qTeleMedicineEntryDetail = QTeleMedicineEntryDetail.teleMedicineEntryDetail;

  public static BooleanBuilder makePredicate (TeleMedicineEntrySearchDto searchDto) {
    BooleanBuilder booleanBuilder = new BooleanBuilder();

    if (Objects.nonNull(searchDto.getFromDate()) && Objects.nonNull(searchDto.getToDate())) {
      booleanBuilder.and(qTeleMedicineEntry.telemedicineDate.between(searchDto.getFromDate(), searchDto.getToDate()));
    }
    if (Objects.nonNull(searchDto.getDoctorId())) {
      booleanBuilder.and(qTeleMedicineEntry.doctorId.eq(searchDto.getDoctorId()));
    }
    if(StringUtils.isNotBlank(searchDto.getHealthComplexName())) {
      booleanBuilder.and(qTeleMedicineEntry.healthComplexName.equalsIgnoreCase(searchDto.getHealthComplexName()));
    }
    if(StringUtils.isNotBlank(searchDto.getMultiSearchProp())) {
      BooleanBuilder multiSearchBooleanBuilder = new BooleanBuilder();
      multiSearchBooleanBuilder.or(qTeleMedicineEntry.doctorName.containsIgnoreCase(searchDto.getMultiSearchProp()))
        .or(qTeleMedicineEntryDetail.patientName.containsIgnoreCase(searchDto.getMultiSearchProp()))
        .or(qTeleMedicineEntryDetail.mobileNo.containsIgnoreCase(searchDto.getMultiSearchProp()));
      booleanBuilder.and(multiSearchBooleanBuilder);
    }

    return booleanBuilder;
  }
}
