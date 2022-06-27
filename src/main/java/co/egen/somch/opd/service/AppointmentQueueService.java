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
                        a.get().getSerialNo(),
                        b.get().getAppointmentNcId(),
                        b.get().getSerialNo(),
                        a.get().getRoomId(),
                        a.get().getRoomName());
                }else{
                    appointmentQueueResponseDto = new AppointmentQueueResponseDto(
                        a.get().getAppointmentNcId(),
                        a.get().getSerialNo(),
                        null,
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
