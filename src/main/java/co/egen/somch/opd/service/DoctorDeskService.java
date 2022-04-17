package co.egen.somch.opd.service;

import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.controller.response_dto.DoctorDeskDepartmentRest;
import co.egen.somch.opd.controller.response_dto.DoctorDeskRoomRest;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.repository.AppointmentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@Transactional
@AllArgsConstructor
public class DoctorDeskService {

    private AppointmentRepository appointmentRepository;


    public List<DoctorDeskDepartmentRest> getDoctorDeskStatus(String doctorId) {

//        var appointmentDate =  LocalDate.now();
        var appointmentDate =  LocalDate.of(2022,4,12);

        var appointmentList = appointmentRepository
                .findAllByDoctorIdAndAppointmentDate(doctorId, appointmentDate);

        var departmentGroup = appointmentList.stream()
                .collect(Collectors.groupingBy(Appointment::getDepartmentId));

        var departmentMap = appointmentList.stream()
                .collect(Collectors
                        .toMap(itm -> itm.getDepartmentId(), itm -> itm.getDepartmentName(), (itm1, itm2) -> itm1));

        var roomMap = appointmentList.stream()
                .collect(Collectors
                        .toMap(itm -> itm.getRoomId(), itm -> itm.getRoomName(), (itm1, itm2) -> itm1));

        return departmentGroup.entrySet().stream()
                .map(itm -> {

                    var roomMapGroup = itm.getValue().stream()
                            .collect(Collectors.groupingBy(Appointment::getRoomId));
                    var roomList = roomMapGroup.entrySet()
                            .stream()
                            .map(room -> DoctorDeskRoomRest.builder()
                                    .doctorName(itm.getValue().stream()
                                            .map(doc -> doc.getDoctorName()).findFirst().orElseThrow())
                                    .roomNumber(roomMap.get(room.getKey()))
                                    .totalPatient(room.getValue().size())
                                    .build()).collect(Collectors.toList());

                    return DoctorDeskDepartmentRest.builder()
                            .departmentName(departmentMap.get(itm.getKey()))
                            .totalRoom(roomList.size())
                            .date(DateUtility.getStringFromDate(LocalDate.now(), "dd-MM-yyyy"))
                            .roomList(roomList)
                            .totalPatient(roomList.stream()
                                    .mapToInt(pat -> pat.getTotalPatient()).sum())
                            .build();
                }).sorted(Comparator.comparing(DoctorDeskDepartmentRest::getDepartmentName))
                .collect(Collectors.toList());
    }
}
