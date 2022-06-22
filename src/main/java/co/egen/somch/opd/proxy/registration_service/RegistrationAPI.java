package co.egen.somch.opd.proxy.registration_service;

import co.egen.somch.common.dto.registration_service.DepartmentDto;
import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.dto.registration_service.RoomDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.opd.proxy.configuration.ProxyConfiguration;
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
    configuration = ProxyConfiguration.class)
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

  @GetMapping("/api/v1/registration/employee-department/getByEmployeeId")
  @PreAuthorize("hasAnyRole('system-admin')")
  ResponseEntity<ApiResponse<List<EmployeeDepartmentProjection>>> getAllEmployeeDepartmentByEmployeeId();

  @GetMapping("/api/v1/registration/employee/department-room/employee/{employeeId}")
  @PreAuthorize("hasAnyRole('system-admin')")
  ResponseEntity<ApiResponse<List<DepartmentRoomResponse>>> getEmployeeDepartmentRoomList(@PathVariable String employeeId);

  @GetMapping("/api/v1/registration/employee/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  ResponseEntity<ApiResponse<EmployeeDto>> getEmployeeById(@PathVariable("id") String id);
}
