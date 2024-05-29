package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.TicketSearchDto;
import co.egen.somch.opd.dto.enums.BillTypeEnum;
import co.egen.somch.opd.entity.QTicket;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

public class TicketPredicateService {
  private static final QTicket ticket = QTicket.ticket;

  public static Predicate getTicketPredicate(TicketSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (Objects.nonNull(searchDto.getFromDate()) && Objects.nonNull(searchDto.getToDate())) {
      builder.and(ticket.ticketDate.between(searchDto.getFromDate(), searchDto.getToDate()));
    }

    if (Objects.nonNull(searchDto.getTicketStatus())) {
      builder.and(ticket.ticketStatus.eq(searchDto.getTicketStatus()));
    }
    if (Objects.nonNull(searchDto.getInvoiceNcId())) {
      builder.and(ticket.invoiceNcId.eq(searchDto.getInvoiceNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPatientId())) {
      builder.and(ticket.patientId.containsIgnoreCase(searchDto.getPatientId()));
    }
    if (null != searchDto.getPatientIdList() && !searchDto.getPatientIdList().isEmpty()) {
      builder.and(ticket.patientId.in(searchDto.getPatientIdList()));
    }
    if (!StringUtils.isEmpty(searchDto.getPatientRegId())) {
      builder.and(ticket.patientRegId.containsIgnoreCase(searchDto.getPatientRegId()));
    }
    if (null != searchDto.getPatientRegIdList() && !searchDto.getPatientRegIdList().isEmpty()) {
      builder.and(ticket.patientRegId.in(searchDto.getPatientRegIdList()));
    }
    if (!StringUtils.isEmpty(searchDto.getPhoneNumber())) {
      builder.and(ticket.phoneNumber.containsIgnoreCase(searchDto.getPhoneNumber()));
    }
    if (StringUtils.isNotEmpty(searchDto.getGenderId())) {
      builder.and(ticket.genderId.eq(searchDto.getGenderId()));
    }
    if (StringUtils.isNotEmpty(searchDto.getGenderName())) {
      builder.and(ticket.genderName.eq(searchDto.getGenderName()));
    }
    if (Objects.nonNull(searchDto.getDob())) {
      builder.and(ticket.dob.eq(searchDto.getDob()));
    }
    if (!StringUtils.isEmpty(searchDto.getDepartmentId())) {
      builder.and(ticket.departmentId.eq(searchDto.getDepartmentId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDepartmentName())) {
      builder.and(ticket.departmentName.containsIgnoreCase(searchDto.getDepartmentName()));
    }
    if (!StringUtils.isEmpty(searchDto.getTicketId())) {
      builder.and(ticket.id.eq(searchDto.getTicketId()));
    }
    if (null != searchDto.getTicketIdList() && !searchDto.getTicketIdList().isEmpty()) {
      builder.and(ticket.id.in(searchDto.getTicketIdList()));
    }
    if (!StringUtils.isEmpty(searchDto.getTicketNcIdSearchTerm())) {
      builder.and(ticket.ticketNcId.containsIgnoreCase(searchDto.getTicketNcIdSearchTerm()));
    }
    if (!StringUtils.isEmpty(searchDto.getTicketNcId())) {
      builder.and(ticket.ticketNcId.eq(searchDto.getTicketNcId()));
    }
    if (null != searchDto.getTicketNcIdList() && !searchDto.getTicketNcIdList().isEmpty()) {
      builder.and(ticket.ticketNcId.in(searchDto.getTicketNcIdList()));
    }
    if (Objects.nonNull(searchDto.getFromDate()) && Objects.nonNull(searchDto.getToDate())) {
      builder.and(ticket.ticketDate.between(searchDto.getFromDate(), searchDto.getToDate()));
    }
    if (Objects.nonNull(searchDto.getPaidFlag())) {
      builder.and(ticket.paidFlag.eq(searchDto.getPaidFlag()));
    }
    if (Objects.nonNull(searchDto.getNumberOfDayBeforeTicketBought())) {
      var t = LocalDate.now().plusDays(-searchDto.getNumberOfDayBeforeTicketBought());
      builder.and(ticket.ticketDate.between(t, LocalDate.now()));
    }

    builder.and(ticket.enabled.eq(true));

    BooleanBuilder orBuilder = new BooleanBuilder();
    if (!StringUtils.isEmpty(searchDto.getSearchTerm())) {
      String searchTerm = searchDto.getSearchTerm();
      orBuilder.or(ticket.patientRegId.containsIgnoreCase(searchTerm));
      orBuilder.or(ticket.patientName.containsIgnoreCase(searchTerm));
      orBuilder.or(ticket.phoneNumber.containsIgnoreCase(searchTerm));
      orBuilder.or(ticket.departmentName.containsIgnoreCase(searchTerm));
      orBuilder.or(ticket.ticketNcId.containsIgnoreCase(searchTerm));
      orBuilder.or(ticket.invoiceNcId.containsIgnoreCase(searchTerm));
    }
    return builder.and(orBuilder);
  }


  public static Predicate printEmergencyTicketCollectionDetailReport(TicketSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (Objects.nonNull(searchDto.getFromDate()) && Objects.nonNull(searchDto.getFromTime())
      && Objects.nonNull(searchDto.getToDate()) && Objects.nonNull(searchDto.getToTime())) {
      var fromDateTime = LocalDateTime.of(searchDto.getFromDate(), searchDto.getFromTime());
      var toDateTime = LocalDateTime.of(searchDto.getToDate(), searchDto.getToTime());
      builder.and(ticket.createdDate.between(fromDateTime, toDateTime));
    }
    if (Objects.nonNull(searchDto.getFromDate()) && Objects.nonNull(searchDto.getToDate())) {
      builder.and(ticket.ticketDate.between(searchDto.getFromDate(), searchDto.getToDate()));
    }
    if (Objects.nonNull(searchDto.getBillType()) && searchDto.getBillType().equals(BillTypeEnum.FREE)) {
      builder.and(ticket.price.eq(0.0D));
    }
    if (Objects.nonNull(searchDto.getBillType()) && searchDto.getBillType().equals(BillTypeEnum.PAID)) {
      builder.and(ticket.price.notIn(0.0D));
    }
    if (StringUtils.isNotEmpty(searchDto.getCreatedBy())) {
      builder.and(ticket.createdBy.eq(searchDto.getCreatedBy()));
    }
    if(ObjectUtils.isNotEmpty(searchDto.getPaidFlag())) {
      builder.and(ticket.paidFlag.eq(searchDto.getPaidFlag()));
    }
    if(CollectionUtils.isNotEmpty(searchDto.getDepartmentIdList())) {
      builder.and(ticket.departmentId.in(searchDto.getDepartmentIdList()));
    }
    if (CollectionUtils.isNotEmpty(searchDto.getTicketTypeList())) {
      builder.and(ticket.ticketType.in(searchDto.getTicketTypeList()));
    }
    builder.and(ticket.enabled.eq(Boolean.TRUE));
    return builder;
  }


}
