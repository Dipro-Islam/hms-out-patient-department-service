package co.egen.somch.opd.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.controller.response_dto.AppointmentQueueResponseDto;
import co.egen.somch.opd.controller.response_dto.AppointmentResponse;
import co.egen.somch.opd.dto.*;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.QAppointment;
import co.egen.somch.opd.entity.QTicket;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.enums.AppointmentStatus;
import co.egen.somch.opd.proxy.registration_service.RegistrationAPI;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.enums.AppointmentSortKey;
import co.egen.somch.opd.service.predicate.AppointmentPredicateReportService;
import co.egen.somch.opd.service.transform.AppointmentTransform;
import com.querydsl.core.Tuple;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.opd.service.predicate.AppointmentPredicateService.getAppointmentPredicate;
import static co.egen.somch.opd.service.transform.AppointmentTransform.prepareAppointment;

@Service
@Transactional
@RequiredArgsConstructor
public class AppointmentQueueService {
    
    private final EntityManager entityManager;
    private final EntityValidationService entityValidationService;
    
    public List<AppointmentQueueResponseDto> getAllAppointmentQueueList(List<String> roomIdList) {
        
        final QAppointment appointment = QAppointment.appointment;
        final JPAQuery<Appointment> query = new JPAQuery<>(entityManager);
        
        List<Appointment> appointmentList = query.from(appointment)
            .where(appointment.roomId.in(roomIdList)
                       .and(appointment.appointmentDate.eq(LocalDate.now())))
            .fetch();
        
        List<AppointmentQueueResponseDto> appointmentQueueResponseDtoList = new ArrayList<>();
        
        //todo make it more functional
        for(String roomId: roomIdList){
            
            Optional<Appointment> a = appointmentList.stream()
                .filter(e-> e.getAppointmentStatus().equals(AppointmentStatus.Prescribing)
                    && e.getRoomId().equals(roomId))
                .findFirst();
            
            if(a.isPresent()){
                AppointmentQueueResponseDto appointmentQueueResponseDto;
                Optional<Appointment> b = appointmentList.stream()
                    .sorted(Comparator.comparingInt(Appointment::getSerialNo))
                    .filter(e-> e.getAppointmentStatus().equals(AppointmentStatus.Pending)
                        && e.getRoomId().equals(roomId))
                    .findFirst();
                
                if(b.isPresent()){
                    appointmentQueueResponseDto =new AppointmentQueueResponseDto(
                        a.get().getAppointmentNcId(),
                        b.get().getAppointmentNcId(),
                        a.get().getRoomId(),
                        a.get().getRoomName());
                }else{
                    appointmentQueueResponseDto = new AppointmentQueueResponseDto(
                        a.get().getAppointmentNcId(),
                        null,
                        a.get().getRoomId(),
                        a.get().getRoomName());
                }
                appointmentQueueResponseDtoList.add(appointmentQueueResponseDto);
            }
        }
        return appointmentQueueResponseDtoList;
    }
    
}
