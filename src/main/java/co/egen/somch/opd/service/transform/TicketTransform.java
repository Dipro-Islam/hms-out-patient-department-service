package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.controller.response_dto.TicketResponse;
import co.egen.somch.opd.dto.TicketDto;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegInfoDto;

import java.time.LocalDate;
import java.time.LocalDateTime;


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
                .chiefComplain(ticket.getChiefComplain())
                .ticketDate(ticket.getTicketDate())
                .patientId(ticket.getPatientId())
                .patientRegId(ticket.getPatientRegId())
                .ticketStatus(ticket.getTicketStatus())
                .phoneNumber(ticket.getPhoneNumber())
                .invoiceNumber(ticket.getInvoiceNumber())
                .billDate(ticket.getBillDate())
                .createdDate(ticket.getCreatedDate())
                .lastModifiedDate(ticket.getLastModifiedDate())
                .patientName(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientName())
                .dob(patientRegInfoDto.getPatientRegInfoBasicDto().getDob())
                .ageInDay(patientRegInfoDto.getPatientRegInfoBasicDto().getAgeInDay())
                .ageInMonth(patientRegInfoDto.getPatientRegInfoBasicDto().getAgeInMonth())
                .ageInYear(patientRegInfoDto.getPatientRegInfoBasicDto().getAgeInYear())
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
                .presentAddressThana(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressThana())
                .presentAddress(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddress())
                .presentDivisionId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentDivisionId())
                .presentDistrictId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentDistrictId())
                .presentUpazilaId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentUpazilaId())
                .presentThanaId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentThanaId())
                .permanentDivisionId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentDivisionId())
                .permanentDistrictId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentDistrictId())
                .permanentUpazilaId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentUpazilaId())
                .permanentThanaId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentThanaId())
                .permanentAddressDivision(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressDivision())
                .permanentAddressDistrict(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressDistrict())
                .permanentAddressUpazila(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressUpazila())
                .permanentAddressThana(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressThana())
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
                .chiefComplain(ticketDto.getChiefComplain())
                .ticketDate(ticketDto.getTicketDate())
                .patientId(ticketDto.getPatientId())
                .patientRegId(ticketDto.getPatientRegId())
                .ticketStatus(ticketDto.getTicketStatus())
                .phoneNumber(ticketDto.getPhoneNumber())
                .invoiceNumber(ticketDto.getInvoiceNumber())
                .billDate(ticketDto.getBillDate())
                //.createdDate()
                .patientName(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientName())
                .dob(patientRegInfoDto.getPatientRegInfoBasicDto().getDob())
                .ageInDay(patientRegInfoDto.getPatientRegInfoBasicDto().getAgeInDay())
                .ageInMonth(patientRegInfoDto.getPatientRegInfoBasicDto().getAgeInMonth())
                .ageInYear(patientRegInfoDto.getPatientRegInfoBasicDto().getAgeInYear())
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
                .presentAddressThana(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressThana())
                .presentAddress(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddress())
                .presentDivisionId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentDivisionId())
                .presentDistrictId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentDistrictId())
                .presentUpazilaId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentUpazilaId())
                .presentThanaId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentThanaId())
                .permanentDivisionId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentDivisionId())
                .permanentDistrictId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentDistrictId())
                .permanentUpazilaId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentUpazilaId())
                .permanentThanaId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentThanaId())
                .permanentAddressDivision(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressDivision())
                .permanentAddressDistrict(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressDistrict())
                .permanentAddressUpazila(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressUpazila())
                .permanentAddressThana(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressThana())
                .permanentAddress(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddress())
                .build();
    }


  public static Ticket prepareTicket(Ticket ticket, TicketDto ticketDto) {
    return ticket.setId(ticketDto.getId())
      .setTicketNcId(ticketDto.getTicketNcId())
      .setPrice(ticketDto.getPrice())
      .setDepartmentId(ticketDto.getDepartmentId())
      .setDepartmentName(ticketDto.getDepartmentName())
      .setPreviousDepartmentId(ticketDto.getPreviousDepartmentId())
      .setPreviousDepartmentName(ticketDto.getPreviousDepartmentName())
      .setChiefComplain(ticketDto.getChiefComplain())
      .setTicketDate(ticketDto.getTicketDate() != null ? ticketDto.getTicketDate() : LocalDate.now())
      .setPatientId(ticketDto.getPatientId())
      .setPatientRegId(ticketDto.getPatientRegId())
      .setTicketStatus(ticketDto.getTicketStatus())
      .setPhoneNumber(ticketDto.getPhoneNumber())
      .setInvoiceNumber(ticketDto.getInvoiceNumber())
      .setBillDate(ticketDto.getBillDate() != null ? ticketDto.getBillDate() : LocalDateTime.now());

  }

  public static TicketDto prepareTicketDto(Ticket ticket, TicketDto ticketDto) {
    return ticketDto.setId(ticket.getId())
      .setTicketNcId(ticket.getTicketNcId())
      .setPrice(ticket.getPrice())
      .setDepartmentId(ticket.getDepartmentId())
      .setDepartmentName(ticket.getDepartmentName())
      .setPreviousDepartmentId(ticket.getPreviousDepartmentId())
      .setPreviousDepartmentName(ticket.getPreviousDepartmentName())
      .setChiefComplain(ticket.getChiefComplain())
      .setTicketDate(ticket.getTicketDate() != null ? ticket.getTicketDate() : LocalDate.now())
      .setPatientId(ticket.getPatientId())
      .setPatientRegId(ticket.getPatientRegId())
      .setTicketStatus(ticket.getTicketStatus())
      .setPhoneNumber(ticket.getPhoneNumber())
      .setInvoiceNumber(ticket.getInvoiceNumber())
      .setBillDate(ticket.getBillDate() != null ? ticket.getBillDate() : LocalDateTime.now());
  }

}
