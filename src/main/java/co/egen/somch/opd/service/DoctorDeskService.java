package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.AppointmentDto;
import co.egen.somch.common.dto.registration_service.EmployeeResourceWiseAccessDto;
import co.egen.somch.common.enums.registration_service.ResourceEnum;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.service.CurrentEmployeeProvider;
import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.controller.response_dto.DoctorDeskDepartmentResponse;
import co.egen.somch.opd.controller.response_dto.DoctorDeskRoomResponse;
import co.egen.somch.opd.proxy.registration_service.RegistrationAPI;
import co.egen.somch.opd.proxy.registration_service.dto.EmployeeResourceAccessSearchDto;
import co.egen.somch.opd.repository.AppointmentRepository;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

@Service
@Transactional
@AllArgsConstructor
public class DoctorDeskService {
    
    private AppointmentRepository appointmentRepository;
    private final RegistrationAPI registrationAPI;
    private final CurrentEmployeeProvider currentEmployeeProvider;
    private final AppointmentService appointmentService;
    
    //var doctorId = "5f76532a-01ef-4e6c-af2f-413e95b1018d";
    public List<DoctorDeskDepartmentResponse> getDoctorDeskStatus(String departmentName) {
        
        String doctorId = currentEmployeeProvider.getCurrentEmployee().getUserId();
  
        //get room resource list by employee id and CAN_PRESCRIBE_IN_ROOM
        EmployeeResourceAccessSearchDto employeeResourceAccessSearchDto = new EmployeeResourceAccessSearchDto()
            .setEmployeeId(doctorId)
            .setResourceEnum(ResourceEnum.ROOM)
            .setResourceWiseAccessEnum(ResourceWiseAccessEnum.CAN_PRESCRIBE_IN_ROOM);
        System.out.println(employeeResourceAccessSearchDto.getEmployeeId());
        System.out.println(employeeResourceAccessSearchDto.getResourceEnum());
        System.out.println(employeeResourceAccessSearchDto.getResourceWiseAccessEnum());
        
        List<EmployeeResourceWiseAccessDto> employeeResourceAccessDtoList = registrationAPI
            .searchEmployeeResourceAccess(employeeResourceAccessSearchDto).getBody().getData().getContent();
    
       
        
        List<String> roomIdList = employeeResourceAccessDtoList.stream()
            .map(i -> i.getResourceId())
            .collect(Collectors.toList());
        
        AppointmentSearchDto appointmentSearchDto = new AppointmentSearchDto()
            .setRoomIdList(roomIdList)
            .setStartDate(LocalDate.now())
            .setEndDate(LocalDate.now());
        
        List<AppointmentDto> appointmentDtoList = appointmentService.searchAppointmentDtoList(appointmentSearchDto);
        
        /*Map<String,List<AppointmentDto>> departmentIdWiseAppointmentDtoList = appointmentDtoList.stream()
            .collect(Collectors.groupingBy(AppointmentDto::getDepartmentId));
        List<DoctorDeskDepartmentResponse> collect =
            appointmentDtoList.stream().sorted(Comparator.comparing(DoctorDeskDepartmentResponse::getDepartmentName))
                .collect(Collectors.toList()); */
        
        List<DoctorDeskDepartmentResponse> doctorDeskDepartmentResponseList= appointmentDtoList.stream()
            .filter( distinctByKey(a -> a.getDepartmentId()) )
            .peek(e-> e.getId())
            .map(e -> new DoctorDeskDepartmentResponse()
                .setDepartmentId(e.getDepartmentId())
                .setDepartmentName(e.getDepartmentName())
                .setTotalPatientInDepartment(getTotalPatientInDepartment(e.getDepartmentId(),appointmentDtoList))
                .setTotalRoomInDepartment(getTotalRoomInDepartment(e.getDepartmentId(),appointmentDtoList))
                .setDoctorDeskRoomResponseList(getDoctorDeskRoomResponseList(e,appointmentDtoList))
            )
            .collect( Collectors.toList() );
        
        return doctorDeskDepartmentResponseList;
        
    }
    
    public Integer getTotalPatientInDepartment(String departmentId,List<AppointmentDto> appointmentDtoList){
        return  appointmentDtoList.stream()
            .filter( e -> e.getDepartmentId().equals(departmentId) )
            .collect( Collectors.toList() )
            .size();
    }
    
    public Integer getTotalRoomInDepartment(String departmentId,List<AppointmentDto> appointmentDtoList){
        return  appointmentDtoList.stream()
            .filter( distinctByKey(a -> a.getDepartmentId()) )
            .collect( Collectors.toList() )
            .size();
    }
    
    public List<DoctorDeskRoomResponse> getDoctorDeskRoomResponseList(AppointmentDto appointmentDto, List<AppointmentDto> appointmentDtoList){
        return  appointmentDtoList.stream()
            .filter( distinctByKey(a -> a.getDepartmentId()) )
            .map(e -> new DoctorDeskRoomResponse()
                .setTotalPatientInRoom(getTotalPatientInRoom(e.getRoomId(),appointmentDtoList))
                .setRoomId(e.getRoomId())
                .setRoomNumber(e.getRoomName())
                .setEmployeeId(e.getDoctorId())
                .setDoctorName(e.getDoctorName())
            )
            .collect( Collectors.toList());
    }
    
    public Integer getTotalPatientInRoom(String roomId,List<AppointmentDto> appointmentDtoList){
        return  appointmentDtoList.stream()
            .filter( distinctByKey(a -> a.getRoomId()) )
            .collect( Collectors.toList() )
            .size();
    }
    
    public static <T> Predicate<T> distinctByKey(Function<? super T, Object> keyExtractor){
        Map<Object, Boolean> map = new ConcurrentHashMap<>();
        return t -> map.putIfAbsent(keyExtractor.apply(t), Boolean.TRUE) == null;
    }
    
}
