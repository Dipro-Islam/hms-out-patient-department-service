package co.egen.somch.opd.proxy.registration_service;

import co.egen.somch.common.dto.registration_service.*;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.feign.FeignProxyConfig;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.opd.proxy.registration_service.dto.*;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "registration-service", fallbackFactory = RegistrationAPIFallbackFactory.class,
        configuration = FeignProxyConfig.class)
public interface RegistrationAPI {

    @GetMapping("/api/v1/registration/room/{id}")
    ResponseEntity<ApiResponse<RoomDto>> getRoomById(@PathVariable("id") String id);

    @GetMapping("/api/v1/registration/department/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    ResponseEntity<ApiResponse<DepartmentDto>> getDepartmentById(@PathVariable("id") String id);

    @PostMapping("/api/v1/registration/patient-reg-info/search")
    @PreAuthorize("hasAnyRole('system-admin')")
    ResponseEntity<ApiResponse<Page<PatientRegInfoDto>>> searchPatientRegInfo(
            @RequestBody PatientRegistrationSearch searchDto);

    @PostMapping("/api/v1/registration/employee-resource-wise-access/departmentListByCurrentEmployee")
    @PreAuthorize("hasAnyRole('system-admin')")
    ResponseEntity<ApiResponse<List<EmployeeDepartmentProjection>>> getAllEmployeeDepartmentByCurrentEmployee(
      @RequestBody List<ResourceWiseAccessEnum> resourceWiseAccessEnumList);

    @GetMapping("/api/v1/registration/employee/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    ResponseEntity<ApiResponse<EmployeeDto>> getEmployeeById(@PathVariable("id") String id);

    @PostMapping("/api/v1/registration/employee-resource-wise-access/search")
    @PreAuthorize("hasAnyRole('system-admin')")
    ResponseEntity<ApiResponse<Page<EmployeeResourceWiseAccessDto>>> searchEmployeeResourceAccess(
            @RequestBody EmployeeResourceAccessSearchDto employeeResourceAccessSearchDto);

    @PostMapping("/api/v1/registration/department-room/search")
    @PreAuthorize("hasAnyRole('system-admin')")
    ResponseEntity<ApiResponse<Page<DepartmentRoomProjection>>> searchDepartmentRoomProjectionList(
            @RequestBody DepartmentRoomSearchDto departmentRoomSearchDto);


    @PostMapping("/api/v1/registration/employee-resource-wise-access/employee-wise-room")
    @PreAuthorize("hasAnyRole('system-admin')")
    ResponseEntity<ApiResponse<Page<EmployeeRoomProjection>>> getEmployeeWiseRoom(
            @RequestBody EmployeeResourceAccessSearchDto employeeResourceAccessSearchDto);


    @PostMapping("/api/v1/registration/employee/search")
    @PreAuthorize("hasAnyRole('system-admin')")
    ResponseEntity<ApiResponse<Page<EmployeeDto>>> searchEmployee(
            @RequestBody EmployeeSearchDto searchDto);

}
