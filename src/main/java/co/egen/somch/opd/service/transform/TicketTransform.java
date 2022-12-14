package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.opd.controller.response_dto.TicketResponse;
import co.egen.somch.common.dto.opd_service.TicketDto;
import co.egen.somch.opd.entity.Ticket;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;


public class TicketTransform {

    public static TicketResponse prepareTicketResponse(Ticket ticket, PatientRegInfoDto patientRegInfoDto) {
        return TicketResponse.builder()
                .id(ticket.getId())
                .ticketNcId(ticket.getTicketNcId())
                .price(ticket.getPrice())
                .departmentId(ticket.getDepartmentId())
                .departmentName(ticket.getDepartmentName())
                .previousDepartmentId(ticket.getPreviousDepartmentId())
                .previousDepartmentName(ticket.getPreviousDepartmentName())
                .chiefComplain(ticket.getOpdLookupDetailNameForChiefComplaint())
                .ticketDate(ticket.getTicketDate())
                .patientId(ticket.getPatientId())
                .patientRegId(ticket.getPatientRegId())
                .ticketStatus(ticket.getTicketStatus())
                .phoneNumber(ticket.getPhoneNumber())
                .invoiceId(ticket.getInvoiceId())
                .invoiceNcId(ticket.getInvoiceNcId())
                .invoiceDate(ticket.getInvoiceDate())
                .ticketType(ticket.getTicketType())
                .createdDate(ticket.getCreatedDate())
                .lastModifiedDate(ticket.getLastModifiedDate())
                .patientName(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientName())
                .dob(patientRegInfoDto.getPatientRegInfoBasicDto().getDob())
                .genderId(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderId())
                .genderName(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName())
                .bloodGroupId(patientRegInfoDto.getPatientRegInfoBasicDto().getBloodGroupId())
                .bloodGroupName(patientRegInfoDto.getPatientRegInfoBasicDto().getBloodGroupName())
                .patientTypeEnumKey(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientTypeEnumKey())
                .patientTypeEnumValue(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientTypeEnumValue())
                .registrationTypeEnumKey(patientRegInfoDto.getPatientRegInfoBasicDto().getRegistrationTypeEnumKey())
                .registrationTypeEnumValue(patientRegInfoDto.getPatientRegInfoBasicDto().getRegistrationTypeEnumValue())
                .patientRelationTypeEnumKey(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRelationTypeEnumKey())
                .patientRelationTypeEnumValue(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRelationTypeEnumValue())
                .presentAddressDivision(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressDivision())
                .presentAddressDistrict(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressDistrict())
                .presentAddressUpazila(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressUpazila())
                .presentAddress(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddress())
                .presentDivisionId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentDivisionId())
                .presentDistrictId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentDistrictId())
                .presentUpazilaId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentUpazilaId())
                .permanentDivisionId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentDivisionId())
                .permanentDistrictId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentDistrictId())
                .permanentUpazilaId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentUpazilaId())
                .permanentAddressDivision(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressDivision())
                .permanentAddressDistrict(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressDistrict())
                .permanentAddressUpazila(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressUpazila())
                .permanentAddress(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddress())
                .build();
    }


    public static TicketResponse prepareTicketResponse(TicketDto ticketDto, PatientRegInfoDto patientRegInfoDto) {
        return TicketResponse.builder()
                .id(ticketDto.getId())
                .ticketNcId(ticketDto.getTicketNcId())
                .price(ticketDto.getPrice())
                .departmentId(ticketDto.getDepartmentId())
                .departmentName(ticketDto.getDepartmentName())
                .previousDepartmentId(ticketDto.getPreviousDepartmentId())
                .previousDepartmentName(ticketDto.getPreviousDepartmentName())
                .chiefComplain(ticketDto.getOpdLookupDetailNameForChiefComplaint())
                .ticketDate(ticketDto.getTicketDate())
                .patientId(ticketDto.getPatientId())
                .patientRegId(ticketDto.getPatientRegId())
                .ticketStatus(ticketDto.getTicketStatus())
                .phoneNumber(ticketDto.getPhoneNumber())
                .invoiceId(ticketDto.getInvoiceId())
                .invoiceNcId(ticketDto.getInvoiceNcId())
                .invoiceDate(ticketDto.getInvoiceDate())
                .ticketType(ticketDto.getTicketType())
                .patientName(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientName())
                .dob(patientRegInfoDto.getPatientRegInfoBasicDto().getDob())
                .genderId(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderId())
                .genderName(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName())
                .bloodGroupId(patientRegInfoDto.getPatientRegInfoBasicDto().getBloodGroupId())
                .bloodGroupName(patientRegInfoDto.getPatientRegInfoBasicDto().getBloodGroupName())
                .patientTypeEnumKey(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientTypeEnumKey())
                .patientTypeEnumValue(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientTypeEnumValue())
                .registrationTypeEnumKey(patientRegInfoDto.getPatientRegInfoBasicDto().getRegistrationTypeEnumKey())
                .registrationTypeEnumValue(patientRegInfoDto.getPatientRegInfoBasicDto().getRegistrationTypeEnumValue())
                .patientRelationTypeEnumKey(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRelationTypeEnumKey())
                .patientRelationTypeEnumValue(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRelationTypeEnumValue())
                .presentAddressDivision(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressDivision())
                .presentAddressDistrict(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressDistrict())
                .presentAddressUpazila(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressUpazila())
                .presentAddress(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddress())
                .presentDivisionId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentDivisionId())
                .presentDistrictId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentDistrictId())
                .presentUpazilaId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentUpazilaId())
                .permanentDivisionId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentDivisionId())
                .permanentDistrictId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentDistrictId())
                .permanentUpazilaId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentUpazilaId())
                .permanentAddressDivision(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressDivision())
                .permanentAddressDistrict(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressDistrict())
                .permanentAddressUpazila(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressUpazila())
                .permanentAddress(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddress())
                .build();
    }


  public static Ticket toTicket(TicketDto ticketDto) {
    return new Ticket()
      .setId(ticketDto.getId())
      .setTicketNcId(ticketDto.getTicketNcId())
      .setPrice(ticketDto.getPrice())
      .setDepartmentId(ticketDto.getDepartmentId())
      .setDepartmentName(ticketDto.getDepartmentName())
      .setPreviousDepartmentId(ticketDto.getPreviousDepartmentId())
      .setPreviousDepartmentName(ticketDto.getPreviousDepartmentName())
      .setUserInputForChiefComplaint(ticketDto.getUserInputForChiefComplaint())
      .setOpdLookupDetailIdForChiefComplaint(ticketDto.getOpdLookupDetailIdForChiefComplaint())
      .setOpdLookupDetailNameForChiefComplaint(ticketDto.getOpdLookupDetailNameForChiefComplaint())
      .setOpdLookupDetailNcIdForChiefComplaint(ticketDto.getOpdLookupDetailNcIdForChiefComplaint())
      .setTicketDate(ticketDto.getTicketDate() != null ? ticketDto.getTicketDate() : LocalDate.now())
      .setPatientId(ticketDto.getPatientId())
      .setPatientRegId(ticketDto.getPatientRegId())
      .setPhoneNumber(ticketDto.getPhoneNumber())
      .setInvoiceId(ticketDto.getInvoiceId())
      .setInvoiceNcId(ticketDto.getInvoiceNcId())
      .setInvoiceDate(ticketDto.getInvoiceDate())
      .setTicketStatus(ticketDto.getTicketStatus())
      .setTicketType(ticketDto.getTicketType());

  }

  public static TicketDto prepareTicketDto(Ticket ticket, TicketDto ticketDto) {
    return ticketDto
      .setId(ticket.getId())
      .setTicketNcId(ticket.getTicketNcId())
      .setPrice(ticket.getPrice())
      .setDepartmentId(ticket.getDepartmentId())
      .setDepartmentName(ticket.getDepartmentName())
      .setPreviousDepartmentId(ticket.getPreviousDepartmentId())
      .setPreviousDepartmentName(ticket.getPreviousDepartmentName())

      .setUserInputForChiefComplaint(ticket.getUserInputForChiefComplaint())
      .setOpdLookupDetailIdForChiefComplaint(ticket.getOpdLookupDetailIdForChiefComplaint())
      .setOpdLookupDetailNameForChiefComplaint(ticket.getOpdLookupDetailNameForChiefComplaint())
      .setOpdLookupDetailNcIdForChiefComplaint(ticket.getOpdLookupDetailNcIdForChiefComplaint())

      .setTicketDate(ticket.getTicketDate() != null ? ticket.getTicketDate() : LocalDate.now())
      .setPatientId(ticket.getPatientId())
      .setPatientRegId(ticket.getPatientRegId())
      .setPhoneNumber(ticket.getPhoneNumber())
      .setInvoiceId(ticket.getInvoiceId())
      .setInvoiceNcId(ticket.getInvoiceNcId())
      .setInvoiceDate(ticket.getInvoiceDate())
      .setTicketStatus(ticket.getTicketStatus())
      .setTicketType(ticket.getTicketType());

  }


  public static List<String> getEmployeeIdList(List<Ticket> ticketList) {
      return ticketList.stream().map(itm-> itm.getCreatedBy())
          .distinct()
          .collect(Collectors.toList());
  }

  public static Map<String, List<Ticket>> groupByCreatedBy(List<Ticket> ticketList) {
    return ticketList.stream()
        .filter(itm -> Objects.nonNull(itm.getCreatedBy()))
        .collect(Collectors.groupingBy(Ticket::getCreatedBy));
  }

  public static List<String> getPatientRegIdList(List<Ticket> ticketList) {
    return ticketList.stream().map(itm-> itm.getPatientRegId())
        .distinct()
        .collect(Collectors.toList());
  }

  public static Map<LocalDate, List<Ticket>> groupByTicketDate(List<Ticket> ticketList) {
    return ticketList.stream()
        .collect(Collectors.groupingBy(Ticket::getTicketDate));
  }

  public static Ticket getTicket(List<Ticket> ticketList) {
      return ticketList.stream()
        .findFirst()
        .orElseThrow();
  }

  public static Long getTotalTicketCount(List<Ticket> ticketList) {
    return ticketList.stream()
        .count();
  }

  public static Double getTotalTicketCollection(List<Ticket> ticketList) {
    return ticketList.stream()
        .mapToDouble(ticket -> ticket.getPrice()).sum();
  }

  public static List<String> getDistinctCreatedById(List<Ticket> ticketList) {
    return ticketList.stream().map(itm-> itm.getCreatedBy())
        .collect(Collectors.toList());
  }

}
