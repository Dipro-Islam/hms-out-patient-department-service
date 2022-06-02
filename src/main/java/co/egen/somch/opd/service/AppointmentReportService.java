package co.egen.somch.opd.service;

import co.egen.somch.common.service.ReportService;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.dto.AppointmentDetailReportDto;
import co.egen.somch.opd.dto.TicketCollectionSummaryDTO;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.QAppointment;
import co.egen.somch.opd.entity.QTicket;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.dto.AppointmentSummaryReportDto;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.QAppointment;
import co.egen.somch.opd.entity.QTicket;
import co.egen.somch.opd.enums.AppointmentStatus;
import co.egen.somch.opd.proxy.registration_service.RegistrationAPI;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.service.predicate.AppointmentPredicateReportService;
import co.egen.somch.opd.service.transform.AppointmentTransform;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@Transactional
@AllArgsConstructor
public class AppointmentReportService {

    private final EntityManager entityManager;
    private final ReportService reportService;
    private final RegistrationAPI registrationAPI;

    public byte[] generateTicketAppointmentDetailReport(AppointmentSearchDto searchDto) throws Exception {

        Predicate predicate = AppointmentPredicateReportService.getAppointmentDetailPredicate(searchDto);

        final QAppointment appointment = QAppointment.appointment;
        final QTicket ticket = QTicket.ticket;
        final JPAQuery<Appointment> query = new JPAQuery<>(entityManager);

        var appointmentList = query.from(appointment)
                .leftJoin(appointment.ticket, ticket).fetchJoin()
                .where(predicate)
                .fetch()
                .stream()
                .map(AppointmentTransform::prepareAppointmentDetailReportDto)
                .sorted(Comparator.comparing(AppointmentDetailReportDto::getDepartmentName))
                .collect(Collectors.toList());

        var patientRegIdList = appointmentList.stream()
                .map(itm -> itm.getPatientRegId())
                .collect(Collectors.toList());

        var patientRegListMap = registrationAPI
                .searchPatientRegInfo(PatientRegistrationSearch.builder()
                        .patientRegIdList(patientRegIdList)
                        .build()).getBody().getData().stream()
                .collect(Collectors
                        .toMap(itm -> itm.getPatientRegInfoBasicDto().getPatientRegId(), itm -> itm.getPatientRegInfoBasicDto()));

        appointmentList.stream().map(itm -> {
            var patient = patientRegListMap.get(itm.getPatientRegId());
            itm.setPatientName(patient.getPatientName());
            itm.setGender(Objects.requireNonNullElse(patient.getGenderName(), null));
            return itm;
        }).collect(Collectors.toList());

        String jasperBuildFileLocation = "/reports/jrxml/opd_appointment_ticket_detail_report2.jrxml";

        Map<String, Object> params = new HashMap<>();
        params.put("startDate", DateUtility.getStringFromDate(searchDto.getStartDate(), "dd/MM/yyyy"));
        params.put("endDate", DateUtility.getStringFromDate(searchDto.getEndDate(), "dd/MM/yyyy"));

        return reportService.generateByte(jasperBuildFileLocation, params, new JRBeanCollectionDataSource(appointmentList));
    }


    public void generateTicketAppointmentSummaryReport(AppointmentSearchDto searchDto) throws Exception {

        Predicate predicate = AppointmentPredicateReportService.getAppointmentDetailPredicate(searchDto);

        final QAppointment appointment = QAppointment.appointment;
        final QTicket ticket = QTicket.ticket;
        final JPAQuery<Appointment> query = new JPAQuery<>(entityManager);

        var appointmentList = query.from(appointment)
                .leftJoin(appointment.ticket, ticket).fetchJoin()
                .where(predicate)
                .fetch()
                .stream()
                .collect(Collectors.toList());

        var departmentGroupMap = appointmentList.stream()
                .collect(Collectors.groupingBy(Appointment::getDepartmentId));

        var appointmentSummaryList = departmentGroupMap.entrySet()
                .stream()
                .map(itm -> {

                    var departmentName = itm.getValue().stream()
                            .map(dept -> dept.getDepartmentName())
                            .findFirst().orElseThrow();

                    var roomGroupMap = itm.getValue().stream()
                            .collect(Collectors.groupingBy(Appointment::getRoomId));

                    return roomGroupMap.entrySet()
                            .stream()
                            .map(room -> {
                                var roomName = room.getValue().stream()
                                        .map(r -> r.getRoomName())
                                        .findFirst()
                                        .orElseThrow();

                                var totalAppointment = room.getValue().stream()
                                        .filter(app -> !app.getAppointmentStatus().equals(AppointmentStatus.Prescribed))
                                        .count();

                                var totalPrescribed = room.getValue().stream()
                                        .filter(app -> app.getAppointmentStatus().equals(AppointmentStatus.Prescribed))
                                        .count();

                                return AppointmentSummaryReportDto.builder()
                                        .departmentName(departmentName)
                                        .roomName(roomName)
                                        .totalPatient(totalAppointment)
                                        .totalPrescribedPatient(totalPrescribed)
                                        .build();
                            }).collect(Collectors.toList());
                }).flatMap(itm -> itm.stream()).collect(Collectors.toList());

        String jasperBuildFileLocation = "/reports/jrxml/opd_appointment_ticket_detail_report2.jrxml";

        Map<String, Object> params = new HashMap<>();
        params.put("startDate", DateUtility.getStringFromDate(searchDto.getStartDate(), "dd/MM/yyyy"));
        params.put("endDate", DateUtility.getStringFromDate(searchDto.getEndDate(), "dd/MM/yyyy"));

        //return reportService.generateByte(jasperBuildFileLocation, params, new JRBeanCollectionDataSource(appointmentList));
    }




    public byte[] generateTicketSummaryReport(AppointmentSearchDto searchDto) throws Exception {

        Predicate predicate = AppointmentPredicateReportService.getAppointmentDetailPredicate(searchDto);

        final QTicket ticket = QTicket.ticket;
        final JPAQuery<Ticket> query = new JPAQuery<>(entityManager);

        List<Ticket> ticketCollectionList = query.from(ticket)
//                .where(predicate)
                .fetch();


       Map<LocalDate, List<Ticket>> dateGroupMap = ticketCollectionList.stream()
                .collect(Collectors.groupingBy(Ticket::getTicketDate));

       List<TicketCollectionSummaryDTO> ticketCollectionSummaryDTOList = dateGroupMap.entrySet()
                .stream()
                .map(itm-> TicketCollectionSummaryDTO.builder()
                        .ticketDate(DateUtility.getStringFromDate(itm.getKey(), "dd/MM/yyyy"))
                        .quantity(Long.valueOf(itm.getValue().size()))
                        .price(itm.getValue().stream().mapToDouble(p-> p.getPrice()).sum())
                        .build())
               .collect(Collectors.toList());

        String jasperBuildFileLocation = "/reports/jrxml/ticketCollectionSummary.jrxml";

        Map<String, Object> params = new HashMap<>();
        params.put("startDate", DateUtility.getStringFromDate(searchDto.getStartDate(), "dd/MM/yyyy"));
        params.put("endDate", DateUtility.getStringFromDate(searchDto.getEndDate(), "dd/MM/yyyy"));

        return reportService.generateByte(jasperBuildFileLocation, params, new JRBeanCollectionDataSource(ticketCollectionSummaryDTOList));

    }



}
