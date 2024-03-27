package co.egen.somch.opd.proxy.registration_service;

import co.egen.somch.common.dto.registration_service.*;
import co.egen.somch.common.dto.registration_service.EmployeeResourceWiseAccessSearchDto;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.feign.FeignProxyConfig;
import co.egen.somch.common.feign.OpdMicroServiceUsingFeignApi;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.opd.proxy.registration_service.dto.*;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "registration-service",  configuration = FeignProxyConfig.class)
public interface  RegistrationAPI {

    @PostMapping(OpdMicroServiceUsingFeignApi.RegistrationAPISearchPatientRegInfo)
    ResponseEntity<ApiResponse<Page<PatientRegInfoDto>>> searchPatientRegInfo(
            @RequestBody PatientRegistrationSearch searchDto);

    @PostMapping(OpdMicroServiceUsingFeignApi.RegistrationAPISearchPatientRegInfoForPatient)
    ResponseEntity<ApiResponse<Page<PatientRegInfoDto>>> searchPatientRegInfoForPatient(
            @RequestBody PatientRegistrationSearch searchDto);

    @PostMapping(OpdMicroServiceUsingFeignApi.RegistrationGetAllEmployeeDepartmentByCurrentEmployee)
    ResponseEntity<ApiResponse<List<EmployeeDepartmentProjection>>> getAllEmployeeDepartmentByCurrentEmployee(
      @RequestBody List<ResourceWiseAccessEnum> resourceWiseAccessEnumList);

    @GetMapping(OpdMicroServiceUsingFeignApi.RegistrationAPIGetEmployeeById)
    ResponseEntity<ApiResponse<EmployeeDto>> getEmployeeById(@RequestParam("id") String id);

    @PostMapping(OpdMicroServiceUsingFeignApi.RegistrationAPISearchEmployeeWiseResourceAccess)
    ResponseEntity<ApiResponse<Page<EmployeeResourceWiseAccessDto>>> searchEmployeeWiseResourceAccess(
            @RequestBody EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto);

    @PostMapping(OpdMicroServiceUsingFeignApi.RegistrationAPISearchDepartmentRoomProjectionList)
    ResponseEntity<ApiResponse<Page<DepartmentRoomProjection>>> searchDepartmentRoomProjectionList(
            @RequestBody DepartmentRoomSearchDto departmentRoomSearchDto);

    @PostMapping(OpdMicroServiceUsingFeignApi.RegistrationAPISearchEmployee)
    ResponseEntity<ApiResponse<Page<EmployeeDto>>> searchEmployee(@RequestBody EmployeeSearchDto searchDto);

    @PostMapping(OpdMicroServiceUsingFeignApi.RegistrationAPISearchDepartment)
    ResponseEntity<ApiResponse<Page<DepartmentDto>>> searchDepartment(@RequestBody DepartmentSearchDto departmentSearchDto);

    @PostMapping(OpdMicroServiceUsingFeignApi.RegistrationAPISearchEmployeeDepartment)
    ResponseEntity<ApiResponse<Page<EmployeeDepartmentDto>>> searchWithEmployeeAndDepartment(@RequestBody EmployeeDepartmentSearchDto employeeDepartmentSearchDto);

    @PostMapping(OpdMicroServiceUsingFeignApi.RegistrationAPISearchEmployeeWiseRoom)
    ResponseEntity<ApiResponse<Page<EmployeeRoomProjection>>> searchEmployeeWiseRoom(@RequestBody EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto);

}
