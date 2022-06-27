package co.egen.somch.opd.service;

import co.egen.somch.common.enums.opd_service.AppointmentStatus;
import co.egen.somch.opd.controller.response_dto.AppointmentQueueResponseDto;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.QAppointment;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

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
            
            Optional<Appointment> prescribingAppointment = appointmentList.stream()
                .filter(e-> e.getAppointmentStatus().equals(AppointmentStatus.Prescribing)
                    && e.getRoomId().equals(roomId))
                .findFirst();
            
            AppointmentQueueResponseDto appointmentQueueResponseDto;
            
            if(prescribingAppointment.isPresent()){
                
                Optional<Appointment> nextPendingAppointment  = appointmentList.stream()
                    .sorted(Comparator.comparingInt(Appointment::getSerialNo))
                    .filter(e-> e.getAppointmentStatus().equals(AppointmentStatus.Pending)
                        && e.getRoomId().equals(roomId)
                        && e.getSerialNo() > prescribingAppointment.get().getSerialNo())
                    .findFirst();
                
                if(nextPendingAppointment.isPresent()) {
                    appointmentQueueResponseDto = new AppointmentQueueResponseDto(
                        prescribingAppointment.get().getAppointmentNcId(),
                        prescribingAppointment.get().getSerialNo(),
                        nextPendingAppointment.get().getAppointmentNcId(),
                        nextPendingAppointment.get().getSerialNo(),
                        prescribingAppointment.get().getRoomId(),
                        prescribingAppointment.get().getRoomName());
                }else{
                    appointmentQueueResponseDto = new AppointmentQueueResponseDto(
                        prescribingAppointment.get().getAppointmentNcId(),
                        prescribingAppointment.get().getSerialNo(),
                        null,
                        null,
                        prescribingAppointment.get().getRoomId(),
                        prescribingAppointment.get().getRoomName());
                }
            } else{
                Optional<Appointment> nextPendingAppointment  = appointmentList.stream()
                    .sorted(Comparator.comparingInt(Appointment::getSerialNo))
                    .filter(e-> e.getAppointmentStatus().equals(AppointmentStatus.Pending)
                        && e.getRoomId().equals(roomId))
                    .findFirst();
                if(nextPendingAppointment.isPresent()){
                    appointmentQueueResponseDto = new AppointmentQueueResponseDto(
                        null,
                        null,
                        nextPendingAppointment.get().getAppointmentNcId(),
                        nextPendingAppointment.get().getSerialNo(),
                        nextPendingAppointment.get().getRoomId(),
                        nextPendingAppointment.get().getRoomName());
                }else{
                    appointmentQueueResponseDto = new AppointmentQueueResponseDto(
                        null,
                        null,
                        null,
                        null,
                        null,
                        null);
                }
                
            }
            appointmentQueueResponseDtoList.add(appointmentQueueResponseDto);
            
        }
        return appointmentQueueResponseDtoList;
    }
    
}
