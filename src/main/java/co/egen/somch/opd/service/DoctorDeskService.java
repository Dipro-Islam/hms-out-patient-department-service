package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.AppointmentDto;
import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.EmployeeResourceWiseAccessDto;
import co.egen.somch.common.dto.registration_service.EmployeeResourceWiseAccessSearchDto;
import co.egen.somch.common.enums.registration_service.ResourceEnum;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.controller.response_dto.DoctorDeskDepartmentResponse;
import co.egen.somch.opd.controller.response_dto.DoctorDeskRoomResponse;
import co.egen.somch.opd.proxy.registration_service.RegistrationAPI;
import co.egen.somch.opd.proxy.registration_service.dto.DepartmentRoomProjection;
import co.egen.somch.opd.proxy.registration_service.dto.DepartmentRoomSearchDto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class DoctorDeskService {

    private final RegistrationAPI registrationAPI;
    private final CurrentEmployeeProvider currentEmployeeProvider;
    private final AppointmentService appointmentService;

    @org.springframework.transaction.annotation.Transactional
    public List<EmployeeResourceWiseAccessDto> getEmployeeRoomListByCurrentEmployeeId(ResourceWiseAccessEnum resourceWiseAccessEnum){
        String currentDoctorId = currentEmployeeProvider.getCurrentEmployee().getId();
        //get room resource list by employee id and CAN_PRESCRIBE_IN_ROOM
        EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto = new EmployeeResourceWiseAccessSearchDto()
            .setEmployeeId(currentDoctorId)
            .setResourceEnumKey(ResourceEnum.ROOM)
            .setResourceWiseAccessEnumKey(resourceWiseAccessEnum);
        return registrationAPI.searchEmployeeWiseResourceAccess(employeeResourceWiseAccessSearchDto)
            .getBody().getData().getContent();
    }

    @org.springframework.transaction.annotation.Transactional
    public List<String> getRoomIdList( List<EmployeeResourceWiseAccessDto> employeeResourceWiseAccessDtoList){
        return employeeResourceWiseAccessDtoList.stream()
            .map(EmployeeResourceWiseAccessDto::getResourceId)
            .collect(Collectors.toList());
    }

    @org.springframework.transaction.annotation.Transactional
    public List<AppointmentDto> getAppointmentDtoListForToday(List<String> roomIdList){
        AppointmentSearchDto appointmentSearchDto = new AppointmentSearchDto()
            .setRoomIdList(roomIdList)
            .setStartDate(LocalDate.now())
            .setEndDate(LocalDate.now());
        return appointmentService.searchAppointmentDtoList(appointmentSearchDto);
    }

    @org.springframework.transaction.annotation.Transactional
    public Integer getTotalPatientInDepartment(String departmentId,List<AppointmentDto> appointmentDtoList){
        return (int) appointmentDtoList.stream()
          .filter(e -> Objects.equals(e.getDepartmentId(), departmentId)).count();
    }

    @org.springframework.transaction.annotation.Transactional
    public Integer getTotalRoomInDepartment(String departmentId,List<DepartmentRoomProjection> departmentRoomProjectionList){
        return  departmentRoomProjectionList.stream()
            .filter( e -> Objects.equals(e.getDepartmentId(), departmentId)  )
            .filter( distinctByKey(a -> a.getRoomId()) )
            .collect( Collectors.toList() )
            .size();
    }

    // Get room list by current employee with authority can_prescribe
    // Get department room by room list
    // Get All appointment of today by those room list  appointmentDtoListForToday
    // set Total Patient In Department by using department id and appointment list
    // set Total Room In Department
    // set DoctorDeskRoomResponse  by departmentId, departmentRoomProjectionList, appointmentDtoList
    // getDoctorList(String roomId)
    @org.springframework.transaction.annotation.Transactional
    public List<DoctorDeskDepartmentResponse> getDoctorDeskStatus(List<String> departmentTypeList) {
        if(CollectionUtils.isEmpty(departmentTypeList)){
           throw new UserInformException("Department type can not be empty");
        }
        //fetching employee's roomIdList by CAN_PRESCRIBE_IN_ROOM access
        List<EmployeeResourceWiseAccessDto> employeeResourceWiseAccessDtoList = this.getEmployeeRoomListByCurrentEmployeeId(
          ResourceWiseAccessEnum.CAN_PRESCRIBE_IN_ROOM);
        List<String> roomIdListByCurrentEmployee = this.getRoomIdList(employeeResourceWiseAccessDtoList);
        //fetching DepartmentRoomProjection by roomIdList and department type
        if(CollectionUtils.isEmpty(roomIdListByCurrentEmployee)){
            throw new UserInformException("No Room assigned to this employee");
        }
        DepartmentRoomSearchDto departmentRoomSearchDto= new DepartmentRoomSearchDto();
        departmentRoomSearchDto.setRoomIdList(roomIdListByCurrentEmployee);
        departmentRoomSearchDto.setDepartmentTypeList(departmentTypeList);
        departmentRoomSearchDto.setEnabled(true);
        departmentRoomSearchDto.setRoomEnabled(true);
        departmentRoomSearchDto.setDepartmentEnabled(true);
        List<DepartmentRoomProjection> departmentRoomProjectionList =registrationAPI
            .searchDepartmentRoomProjectionList(departmentRoomSearchDto).getBody().getData().getContent();
        /*departmentRoomProjectionList.forEach(e -> {
            System.out.println(e.getDepartmentId());
            System.out.println(e.getDepartmentName());
            System.out.println(e.getRoomId());
            System.out.println(e.getRoomName());
        });*/
        if(CollectionUtils.isEmpty(departmentRoomProjectionList)){
            throw new UserInformException("No Department found for employee's Room");
        }

        //fetching today's appointment
        List<AppointmentDto> appointmentDtoListForToday = getAppointmentDtoListForToday(roomIdListByCurrentEmployee);

        // mapping department with room and
        return departmentRoomProjectionList.stream()
            .filter( distinctByKey(DepartmentRoomProjection::getDepartmentId) )
            //.peek(e-> e.getId())
            .map(drp -> new DoctorDeskDepartmentResponse()
                .setDepartmentId(drp.getDepartmentId())
                .setDepartmentName(drp.getDepartmentName())
                .setOpd(drp.getOpd())
                .setIpd(drp.getIpd())
                .setDental(drp.getDental())
                .setEye(drp.getEye())
                .setEmergency(drp.getEmergency())
                .setTherapy(drp.getTherapy())
                .setRadiology(drp.getRadiology())
                .setPathology(drp.getPathology())
                .setLaboratory(drp.getLaboratory())
                .setBloodBank(drp.getBloodBank())
                .setOt(drp.getOt())
                .setIcu(drp.getIcu())
                .setGynecology(drp.getGynecology())
                .setTelemedicine(drp.getTelemedicine())
                .setOther(drp.getOther())
                .setDefaultFlag(drp.getDefaultFlag())
                .setTotalPatientInDepartment(getTotalPatientInDepartment(drp.getDepartmentId(),appointmentDtoListForToday))
                .setTotalRoomInDepartment(getTotalRoomInDepartment(drp.getDepartmentId(),departmentRoomProjectionList))
                .setDoctorDeskRoomResponseList(
                    getDoctorDeskRoomResponseList(drp.getDepartmentId(), departmentRoomProjectionList,appointmentDtoListForToday))
            )
            .collect( Collectors.toList() );
    }

    // get room info with appointment number and doctor list
    @org.springframework.transaction.annotation.Transactional
    public List<DoctorDeskRoomResponse> getDoctorDeskRoomResponseList(
        String departmentId,
        List<DepartmentRoomProjection> departmentRoomProjectionList,
        List<AppointmentDto> appointmentDtoList){

        return  departmentRoomProjectionList.stream()
            .filter( drp -> Objects.equals(drp.getDepartmentId() , departmentId) )
            .filter( distinctByKey(a -> a.getRoomId()) )
            .map(e -> new DoctorDeskRoomResponse()
                .setRoomId(e.getRoomId())
                .setRoomNumber(e.getRoomName())
                .setTotalPatientInRoom(getTotalPatientInRoom(e.getRoomId(),appointmentDtoList))
                .setDoctorList( getDoctorList(e.getRoomId()))
            )
            .collect( Collectors.toList());
    }

    @org.springframework.transaction.annotation.Transactional
    public List<EmployeeDto> getDoctorList(String roomId){
        EmployeeResourceWiseAccessSearchDto employeeResourceAccessSearchDto = new EmployeeResourceWiseAccessSearchDto()
            .setResourceId(roomId)
            .setResourceEnumKey(ResourceEnum.ROOM)
            .setResourceWiseAccessEnumKey(ResourceWiseAccessEnum.CAN_PRESCRIBE_IN_ROOM);

        List<EmployeeResourceWiseAccessDto> employeeResourceWiseAccessDtoListForRoom =
            registrationAPI.searchEmployeeWiseResourceAccess(employeeResourceAccessSearchDto)
            .getBody().getData().getContent();

        return employeeResourceWiseAccessDtoListForRoom.stream()
            .filter( distinctByKey(a -> a.getEmployeeId()) )
            .map(e -> new EmployeeDto()
            .setId(e.getEmployeeId())
            //.setFullName(e.getFullName())
        ).collect(Collectors.toList());
    }

    @org.springframework.transaction.annotation.Transactional
    public Integer getTotalPatientInRoom(String roomId,List<AppointmentDto> appointmentDtoList){
        return  appointmentDtoList.stream()
            .filter( e -> Objects.equals(e.getRoomId(), roomId ) )
            .collect( Collectors.toList() )
            .size();
    }

    // todo move to common
    public static <T> Predicate<T> distinctByKey(Function<? super T, Object> keyExtractor){
        Map<Object, Boolean> map = new ConcurrentHashMap<>();
        return t -> map.putIfAbsent(keyExtractor.apply(t), Boolean.TRUE) == null;
    }

}
