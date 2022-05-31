package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.controller.response_dto.TicketResponse;
import co.egen.somch.opd.dto.TicketDto;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegInfoDto;

import java.time.LocalDate;


public class TicketTransform {

    public static TicketResponse prepareTicketResponse(Ticket ticket, PatientRegInfoDto patientRegInfoDto) {
        return TicketResponse.builder()
                .id(ticket.getId())
                .ticketNcId(ticket.getTicketNcId())
                .price(ticket.getPrice())
                .departmentId(ticket.getDepartmentId())
                .departmentName(ticket.getDepartmentName())
                .chiefComplain(ticket.getChiefComplain())
                .ticketDate(ticket.getTicketDate())
                .patientRegId(ticket.getPatientRegId())
                .ticketStatus(ticket.getTicketStatus())
                .createdDate(ticket.getCreatedDate())
                .lastModifiedDate(ticket.getLastModifiedDate())
                .patientName(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientName())
                .phoneNumber(patientRegInfoDto.getPatientRegInfoContactDto().getPhoneNumber())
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
                .chiefComplain(ticketDto.getChiefComplain())
                .ticketDate(ticketDto.getTicketDate())
                .patientRegId(ticketDto.getPatientRegId())
                .ticketStatus(ticketDto.getTicketStatus())
                //.createdDate()
                .patientName(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientName())
                .phoneNumber(patientRegInfoDto.getPatientRegInfoContactDto().getPhoneNumber())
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

    public static Ticket prepareTicket(Ticket.TicketBuilder builder, TicketDto ticketDto) {
        return builder
            .id(ticketDto.getId())
            .ticketNcId(ticketDto.getTicketNcId())
            .price(ticketDto.getPrice())
            .departmentId(ticketDto.getDepartmentId())
            .departmentName(ticketDto.getDepartmentName())
            .chiefComplain(ticketDto.getChiefComplain())
            .ticketDate(ticketDto.getTicketDate() != null ? ticketDto.getTicketDate() : LocalDate.now())
            .patientRegId(ticketDto.getPatientRegId())
            .ticketStatus(ticketDto.getTicketStatus())
            .build();

    }

    public static TicketDto prepareTicketDto(Ticket ticket, TicketDto.TicketDtoBuilder builderDto) {
        return builderDto
            .id(ticket.getId())
            .ticketNcId(ticket.getTicketNcId())
            .price(ticket.getPrice())
            .departmentId(ticket.getDepartmentId())
            .departmentName(ticket.getDepartmentName())
            .chiefComplain(ticket.getChiefComplain())
            .ticketDate(ticket.getTicketDate() != null ? ticket.getTicketDate() : LocalDate.now())
            .patientRegId(ticket.getPatientRegId())
            .ticketStatus(ticket.getTicketStatus())
            .build();
    }
}
