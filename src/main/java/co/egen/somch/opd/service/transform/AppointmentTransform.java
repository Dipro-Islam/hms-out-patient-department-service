package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.controller.request_dto.AppointmentRequest;
import co.egen.somch.opd.controller.response_dto.AppointmentResponse;
import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.proxy.registration_service.dto.PatientInfo;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.repository.AppointmentRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.core.types.Predicate;
import org.springframework.stereotype.Component;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import static co.egen.somch.common.utill.DateUtility.getStringFromDateTime;
import static co.egen.somch.opd.service.predicate.AppointmentPredicateService.getAppointmentPredicate;

@Component
public class AppointmentTransform {
    public static final String YYYY_MM_DD = "yyyy-MM-dd HH:mm:ss";

    private final RegistrationSupport registrationSupport;
    private final EntityValidationService entityValidationService;
    private final AppointmentRepository appointmentRepository;

    public AppointmentTransform(RegistrationSupport registrationSupport, EntityValidationService entityValidationService,
                                AppointmentRepository appointmentRepository) {
        this.registrationSupport = registrationSupport;
        this.entityValidationService = entityValidationService;
        this.appointmentRepository = appointmentRepository;
    }

    public AppointmentResponse prepareAppointmentResponse(AppointmentRequest appointmentRequest, Ticket ticket,
                                                          Integer serialNo, Integer appointmentStatus) {
        PatientInfo patientInfo = new PatientInfo();
        /*registrationSupport.getPatientRegInfo(PatientRegistrationSearch.builder()
                .patientRegId(ticket.getPatientRegId())
                .page(0)
                .build())*/;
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
                //.age(patientInfo.getAge())
                .gender(patientInfo.getGenderName())
                .departmentId(appointmentRequest.getDepartmentId())
                .departmentName(registrationSupport.getDepartmentName(appointmentRequest.getDepartmentId()))
                .phoneNumber(patientInfo.getPhoneNumber())
                .build();
    }

    public AppointmentResponse prepareAppointmentResponse(Appointment appointment) {
        Ticket ticket = entityValidationService.validateTicket(appointment.getTicket().getId());
      PatientInfo patientInfo = new PatientInfo();

      /*registrationSupport.getPatientRegInfo(PatientRegistrationSearch.builder()
                .patientRegId(ticket.getPatientRegId())
                .page(0)
                .build());*/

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
                //.age(patientInfo.getAge())
                .gender(patientInfo.getGenderName())
                .departmentId(appointment.getDepartmentId())
                .departmentName(registrationSupport.getDepartmentName(appointment.getDepartmentId()))
                .phoneNumber(patientInfo.getPhoneNumber())
                .build();
    }

    public Iterable<Appointment> retrieveAppointments(AppointmentSearchDto searchDto) {
        Predicate predicate = getAppointmentPredicate(searchDto);
        return appointmentRepository.findAll(predicate);
    }

    public List<Appointment> convertToAppointmentList(Iterable<Appointment> iterable) {
        Iterator<Appointment> appointmentList = iterable.iterator();
        List<Appointment> list = new LinkedList<>();
        appointmentList.forEachRemaining(list::add);
        return list;
    }
}
