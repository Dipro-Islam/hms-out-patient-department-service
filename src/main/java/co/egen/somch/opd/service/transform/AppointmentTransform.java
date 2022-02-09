package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.AppointmentRequest;
import co.egen.somch.opd.dto.AppointmentResponse;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.proxy.registration_service.dto.PatientInfo;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.service.common.EntityValidationService;
import org.springframework.stereotype.Component;

import static co.egen.somch.common.utill.DateUtility.getStringFromDateTime;

@Component
public class AppointmentTransform {
    public static final String YYYY_MM_DD = "yyyy-MM-dd HH:mm:ss";

    private final RegistrationSupport registrationSupport;
    private final EntityValidationService entityValidationService;

    public AppointmentTransform(RegistrationSupport registrationSupport, EntityValidationService entityValidationService) {
        this.registrationSupport = registrationSupport;
        this.entityValidationService = entityValidationService;
    }

    public AppointmentResponse prepareAppointmentResponse(AppointmentRequest appointmentRequest, Ticket ticket, String serialNo, Integer appointmentStatus) {
        PatientInfo patientInfo = registrationSupport.getPatientRegInfo(PatientRegistrationSearch.builder()
                .registrationNo(ticket.getPatientRegId())
                .build());
        return AppointmentResponse.builder()
                .serialNo(serialNo)
                .ticketId(appointmentRequest.getTicketId())
                .roomId(appointmentRequest.getRoomId())
                .roomName(registrationSupport.getRoomName(appointmentRequest.getRoomId()))
                .majorComplaint(appointmentRequest.getMajorComplaint())
                .appointmentDate(appointmentRequest.getAppointmentDate())
                .appointmentStatus(appointmentStatus)
                .patientRegId(ticket.getPatientRegId())
                .patientName(patientInfo.getPatientName())
                .age(patientInfo.getAge())
                .gender(patientInfo.getGenderName())
                .departmentId(ticket.getDepartmentId())
                .departmentName(registrationSupport.getDepartmentName(ticket.getDepartmentId()))
                .build();
    }

    public AppointmentResponse prepareAppointmentResponse(Appointment appointment) {
        Ticket ticket = entityValidationService.validateTicket(appointment.getTicket().getId());
        PatientInfo patientInfo = registrationSupport.getPatientRegInfo(PatientRegistrationSearch.builder()
                .registrationNo(ticket.getPatientRegId())
                .build());
        return AppointmentResponse.builder()
                .id(appointment.getId())
                .serialNo(appointment.getSerialNo())
                .ticketId(appointment.getTicket().getId())
                .roomId(appointment.getRoomId())
                .roomName(registrationSupport.getRoomName(appointment.getRoomId()))
                .majorComplaint(appointment.getMajorComplaint())
                .appointmentDate(getStringFromDateTime(appointment.getAppointmentDate(), YYYY_MM_DD))
                .appointmentStatus(appointment.getAppointmentStatus())
                .patientRegId(ticket.getPatientRegId())
                .patientName(patientInfo.getPatientName())
                .age(patientInfo.getAge())
                .gender(patientInfo.getGenderName())
                .departmentId(ticket.getDepartmentId())
                .departmentName(registrationSupport.getDepartmentName(ticket.getDepartmentId()))
                .build();
    }
}
