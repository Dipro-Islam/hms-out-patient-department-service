package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PrescriptionSearchDto;
import co.egen.somch.opd.entity.QAppointment;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QTicket;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;

public class RetrieveOnePrescriptionPredicateService {
  private static final QPrescription prescription = QPrescription.prescription;
  private static final QAppointment appointment = QAppointment.appointment;
  private static final QTicket ticket = QTicket.ticket;

  public static Predicate getOnePrescriptionPredicate(PrescriptionSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getPrescriptionId())) {
      builder.and(prescription.id.eq(searchDto.getPrescriptionId()));
    }

    if (!StringUtils.isEmpty(searchDto.getPrescriptionNcId())) {
      builder.and(prescription.prescriptionNcId.containsIgnoreCase(searchDto.getPrescriptionNcId()));
    }

    if (!StringUtils.isEmpty(searchDto.getAppointmentId())) {
      builder.and(prescription.appointmentId.eq(searchDto.getAppointmentId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAppointmentNcId())) {
      builder.and(prescription.appointmentNcId.containsIgnoreCase(searchDto.getAppointmentNcId()));
    }

    builder.and(prescription.enabled.eq(true));
    return builder;
  }
}
