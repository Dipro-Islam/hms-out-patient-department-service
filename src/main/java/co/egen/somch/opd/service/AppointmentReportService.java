package co.egen.somch.opd.service;

import co.egen.somch.common.service.ReportService;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.dto.AppointmentDetailReportDto;
import co.egen.somch.opd.dto.TicketCollectionDetailReportDTO;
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
import com.querydsl.core.Tuple;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.hibernate.criterion.Projection;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.io.InputStream;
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
    private final String DATE_PATTERN = "dd/MM/yyyy";

    public byte[] generateTicketAppointmentDetailReport(AppointmentSearchDto searchDto) throws Exception {

        Predicate predicate = AppointmentPredicateReportService.getAppointmentPredicate(searchDto);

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


        InputStream reportFile = this.getClass().getResourceAsStream("/reports/jrxml/opd_appointment_ticket_detail_report2.jrxml");

        Map<String, Object> params = new HashMap<>();
        params.put("startDate", DateUtility.getStringFromDate(searchDto.getStartDate(), DATE_PATTERN));
        params.put("endDate", DateUtility.getStringFromDate(searchDto.getEndDate(), DATE_PATTERN));

        JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JRBeanCollectionDataSource(appointmentList));

//        return reportService.generateByte(jasperBuildFileLocation, params, new JRBeanCollectionDataSource(appointmentList));

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }


    public byte[] generateTicketAppointmentSummaryReport(AppointmentSearchDto searchDto) throws JRException {

        Predicate predicate = AppointmentPredicateReportService.getAppointmentPredicate(searchDto);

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
                }).flatMap(List::stream)
                .sorted(Comparator.comparing(AppointmentSummaryReportDto::getDepartmentName))
                .collect(Collectors.toList());

        InputStream reportFile = this.getClass().getResourceAsStream("/reports/jrxml/opd_appointment_ticket_summary_report.jrxml");

        var params = new HashMap<String, Object>();
        params.put("startDate", DateUtility.getStringFromDate(searchDto.getStartDate(), DATE_PATTERN));
        params.put("endDate", DateUtility.getStringFromDate(searchDto.getEndDate(), DATE_PATTERN));

        JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JRBeanCollectionDataSource(appointmentSummaryList));

//        return reportService.generateByte(jasperBuildFileLocation, params, new JRBeanCollectionDataSource(appointmentSummaryList));
        return JasperExportManager.exportReportToPdf(jasperPrint);
    }


    public byte[] generateTicketSummaryReport(AppointmentSearchDto searchDto) throws Exception {

        InputStream reportFile = this.getClass().getResourceAsStream("/reports/jrxml/ticketCollectionSummary.jrxml");

        Predicate predicate = AppointmentPredicateReportService.getAppointmentPredicate(searchDto);

        final QTicket ticket = QTicket.ticket;
        final JPAQuery<Ticket> query = new JPAQuery<>(entityManager);

        List<Tuple> tuples = query.select(ticket.id.count(), ticket.ticketDate, ticket.price.sum())
                .from(ticket)
                .groupBy(ticket.ticketDate)
//                .where(predicate)
                .fetch();

        List<TicketCollectionSummaryDTO> ticketCollectionSummaryDTOList = tuples.stream().map(tuple -> TicketCollectionSummaryDTO.builder()
                .quantity(tuple.get(0, Long.class))
                .ticketDate(tuple.get(1, LocalDate.class).toString())
                .price(tuple.get(2, Double.class))
                .build()
        ).collect(Collectors.toList());

        Map<String, Object> params = new HashMap<>();
        params.put("startDate", DateUtility.getStringFromDate(searchDto.getStartDate(), DATE_PATTERN));
        params.put("endDate", DateUtility.getStringFromDate(searchDto.getEndDate(), DATE_PATTERN));

        JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JRBeanCollectionDataSource(ticketCollectionSummaryDTOList));

//        return reportService.generateByte(jrxmlPath, params, new JRBeanCollectionDataSource(ticketCollectionSummaryDTOList));
        return JasperExportManager.exportReportToPdf(jasperPrint);

    }




    public byte[] generateTicketDetailReport(AppointmentSearchDto searchDto) throws Exception {


        InputStream reportFile = this.getClass().getResourceAsStream("/reports/jrxml/ticketCollectionDetail.jrxml");

        Predicate predicate = AppointmentPredicateReportService.getAppointmentPredicate(searchDto);

        final QTicket ticket = QTicket.ticket;
        final JPAQuery<Ticket> query = new JPAQuery<>(entityManager);

        List<TicketCollectionDetailReportDTO> ticketCollectionDetailReportDTOList = query.select(ticket.ticketDate,ticket.ticketNcId,ticket.price,ticket.invoiceNumber,ticket.createdBy)
                .from(ticket)
                .orderBy(ticket.ticketNcId.asc())
                .fetch()
                .stream()
                .map(tuple -> TicketCollectionDetailReportDTO.builder()
                .ticketDate(tuple.get(0, LocalDate.class).toString())
                .ticketNcId(tuple.get(1, String.class))
                .price(tuple.get(2, Double.class))
                .invoiceNumber(tuple.get(3, String.class))
                .collectedBy("S.Sorkar")
                .build()
                ).collect(Collectors.toList());

        Map<String, Object> params = new HashMap<>();
        params.put("startDate", DateUtility.getStringFromDate(searchDto.getStartDate(), DATE_PATTERN));
        params.put("endDate", DateUtility.getStringFromDate(searchDto.getEndDate(), DATE_PATTERN));

        JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JRBeanCollectionDataSource(ticketCollectionDetailReportDTOList));

//        return reportService.generateByte(jrxmlPath, params, new JRBeanCollectionDataSource(ticketCollectionDetailReportDTOList));
        return JasperExportManager.exportReportToPdf(jasperPrint);

    }






}
