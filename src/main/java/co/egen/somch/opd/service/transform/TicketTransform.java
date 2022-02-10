package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.constant.TicketType;
import co.egen.somch.opd.controller.request_dto.TicketRequest;
import co.egen.somch.opd.controller.response_dto.TicketResponse;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.proxy.registration_service.dto.PatientInfo;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import org.springframework.stereotype.Component;

@Component
public class TicketTransform {
    private final RegistrationSupport registrationSupport;

    public TicketTransform(RegistrationSupport registrationSupport) {
        this.registrationSupport = registrationSupport;
    }

    public TicketResponse prepareTicketResponse(TicketRequest ticketRequest) {
        PatientInfo patientInfo = registrationSupport.getPatientRegInfo(PatientRegistrationSearch.builder()
                .registrationNo(ticketRequest.getPatientRegId())
                .build());
        return TicketResponse.builder()
                .departmentId(ticketRequest.getDepartmentId())
                .patientRegId(ticketRequest.getPatientRegId())
                .price(ticketRequest.getPrice())
                .departmentName(registrationSupport.getDepartmentName(ticketRequest.getDepartmentId()))
                .patientName(patientInfo.getPatientName())
                .age(patientInfo.getAge())
                .type(TicketType.VALID.getValue())
                .gender(patientInfo.getGenderName())
                .phone(patientInfo.getPhoneNumber())
                .district(patientInfo.getPermanentAddressDistrict())
                .upozila(patientInfo.getPresentAddressUpazila())
                .thana(patientInfo.getPresentAddressThana())
                .address(patientInfo.getPresentAddress())
                .patientType(patientInfo.getPatientType()) // todo need to check
                .build();
    }

    public TicketResponse prepareTicketResponse(Ticket ticket, Integer ticketType) {
        PatientInfo patientInfo = registrationSupport.getPatientRegInfo(PatientRegistrationSearch.builder()
                .registrationNo(ticket.getPatientRegId())
                .build());
        return TicketResponse.builder()
                .id(ticket.getId())
                .departmentId(ticket.getDepartmentId())
                .patientRegId(ticket.getPatientRegId())
                .price(ticket.getPrice())
                .type(ticketType)
                .departmentName(ticket.getDepartmentName())
                .patientName(patientInfo.getPatientName())
                .age(patientInfo.getAge())
                .gender(patientInfo.getGenderName())
                .phone(patientInfo.getPhoneNumber())
                .district(patientInfo.getPermanentAddressDistrict())
                .upozila(patientInfo.getPresentAddressUpazila())
                .thana(patientInfo.getPresentAddressThana())
                .address(patientInfo.getPresentAddress())
                .patientType(patientInfo.getPatientType()) // todo need to check
                .build();
    }
}
