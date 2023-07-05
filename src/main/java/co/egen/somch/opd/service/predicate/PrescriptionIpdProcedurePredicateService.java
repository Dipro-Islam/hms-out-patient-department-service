package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PrescriptionIpdProcedureSearchDto;
import co.egen.somch.opd.entity.QPrescriptionIpdProcedure;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Objects;

public class PrescriptionIpdProcedurePredicateService {
  private static final QPrescriptionIpdProcedure procedure = QPrescriptionIpdProcedure.prescriptionIpdProcedure;

  public static boolean isValidFormat(String value) {
    Date date = null;
    try {
      SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
      date = sdf.parse(value);
      if (!value.equals(sdf.format(date))) {
        date = null;
      }
    } catch (ParseException ex) {
      ex.printStackTrace();
    }
    return date != null;
  }

  public static Predicate getPrescriptionIpdProcedurePredicate(PrescriptionIpdProcedureSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (StringUtils.isNotBlank(searchDto.getMultiSearchProp())) {
      BooleanBuilder booleanBuilder = new BooleanBuilder();
      if (isValidFormat(searchDto.getMultiSearchProp())) {
        var t1 = searchDto.getMultiSearchProp() + " 00:00:00";
        var t2 = searchDto.getMultiSearchProp() + " 23:59:59";
        LocalDateTime localDateTimeMinOfMultiSearch = LocalDateTime.parse(t1, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        LocalDateTime localDateTimeMaxOfMultiSearch = LocalDateTime.parse(t2, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        booleanBuilder.or(procedure.createdDate.between( localDateTimeMinOfMultiSearch, localDateTimeMaxOfMultiSearch));
      }
      booleanBuilder.or(procedure.patientRegId.containsIgnoreCase(searchDto.getMultiSearchProp()))
        .or(procedure.onBehalfOfDoctorName.containsIgnoreCase(searchDto.getMultiSearchProp()))
        .or(procedure.entryByName.containsIgnoreCase(searchDto.getMultiSearchProp()))
        .or(procedure.serviceItemName.containsIgnoreCase(searchDto.getMultiSearchProp()))
        .or(procedure.clinicalLookupDetailNameForQuantityUnit.containsIgnoreCase(searchDto.getMultiSearchProp()))
        .or(procedure.remark.containsIgnoreCase(searchDto.getMultiSearchProp()))
        .or(procedure.quantity.like(searchDto.getMultiSearchProp()));
      builder.and(booleanBuilder);
    }

    if (!StringUtils.isEmpty(searchDto.getPrescriptionId())) {
      builder.and(procedure.prescriptionId.eq(searchDto.getPrescriptionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionNcId())) {
      builder.and(procedure.prescriptionNcId.eq(searchDto.getPrescriptionNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAdmissionId())) {
      builder.and(procedure.admissionId.eq(searchDto.getAdmissionId()));
    }

    if (Objects.nonNull(searchDto.getCreatedDateFrom()) && Objects.nonNull(searchDto.getCreatedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getCreatedDateTo(), LocalTime.MAX);
      builder.and(procedure.createdDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getCreatedDateFrom()) && Objects.isNull(searchDto.getCreatedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MAX);
      builder.and(procedure.createdDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.nonNull(searchDto.getLastModifiedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getLastModifiedDateTo(), LocalTime.MAX);
      builder.and(procedure.lastModifiedDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.isNull(searchDto.getLastModifiedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MAX);
      builder.and(procedure.lastModifiedDate.between(startOfDay, endOfDay));
    }
    builder.and(procedure.enabled.eq(true));
    return builder;
  }
}
