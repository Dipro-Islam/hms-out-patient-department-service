package co.egen.somch.opd.service;

import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.controller.response_dto.DoctorDeskDepartmentResponse;
import co.egen.somch.opd.controller.response_dto.DoctorDeskRoomResponse;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.proxy.registration_service.RegistrationAPI;
import co.egen.somch.opd.repository.AppointmentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@AllArgsConstructor
public class DoctorDeskService {

    private AppointmentRepository appointmentRepository;
    private final RegistrationAPI registrationAPI;


    public List<DoctorDeskDepartmentResponse> getDoctorDeskStatus(String doctorId) {

        var departmentRoomList = registrationAPI
                .getEmployeeDepartmentRoomList(doctorId).getBody().getData();

        //todo: need to assign current date
        var appointmentDate = LocalDate.of(2022, 4, 12);

        var appointmentList = appointmentRepository
                .findAllByDoctorIdAndAppointmentDate(doctorId, appointmentDate);

        var roomGroup = appointmentList.stream()
                .collect(Collectors.groupingBy(Appointment::getRoomId));

        var departmentGroup = appointmentList.stream()
                .collect(Collectors.groupingBy(Appointment::getDepartmentId));

        return departmentRoomList.stream()
                .map(itm -> DoctorDeskDepartmentResponse.builder()
                        .departmentName(itm.getDepartmentName())
                        .totalRoom(itm.getRooms().size())
                        .date(DateUtility.getStringFromDate(LocalDate.now(), "dd-MM-yyyy"))
                        .roomList(itm.getRooms().stream()
                                .map(ra -> DoctorDeskRoomResponse.builder()
                                        .roomNumber(ra.getRoomName())
                                        .totalPatient(roomGroup.get(ra.getRoomId()) != null ? roomGroup.get(ra.getRoomId()).size() : 0)
                                        .build()).collect(Collectors.toList()))
                        .totalPatient(departmentGroup.get(itm.getDepartmentId()) != null ? departmentGroup.get(itm.getDepartmentId()).size() : 0)
                        .build()).sorted(Comparator.comparing(DoctorDeskDepartmentResponse::getDepartmentName))
                .collect(Collectors.toList());
    }

}
