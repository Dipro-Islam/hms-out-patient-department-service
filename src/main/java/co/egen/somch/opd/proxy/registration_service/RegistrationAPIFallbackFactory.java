package co.egen.somch.opd.proxy.registration_service;

import co.egen.somch.common.dto.registration_service.*;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.proxy.registration_service.dto.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RegistrationAPIFallbackFactory implements FallbackFactory<RegistrationAPI> {

    private final ApiResponseEntityFactory responseFactory;

    @Autowired
    public RegistrationAPIFallbackFactory(ApiResponseEntityFactory responseFactory) {
        this.responseFactory = responseFactory;
    }

    @Override
    public RegistrationAPI create(Throwable cause) {
        return new RegistrationAPI() {
            @Override
            public ResponseEntity<ApiResponse<RoomDto>> getRoomById(String id) {
                return responseFactory.errorResponse("room of Registration-service ERROR");
            }

            @Override
            public ResponseEntity<ApiResponse<DepartmentDto>> getDepartmentById(String id) {
                return responseFactory.errorResponse("department of Registration-service ERROR");
            }

            @Override
            public ResponseEntity<ApiResponse<Page<PatientRegInfoDto>>> searchPatientRegInfo(
                PatientRegistrationSearch searchDto) {
                return responseFactory.errorResponse("patientInfo of Registration-service  ERROR");
            }

            @Override
            public ResponseEntity<ApiResponse<List<EmployeeDepartmentProjection>>> getAllEmployeeDepartmentByCurrentEmployee(){
                return responseFactory.errorResponse("EmployeeDepartment of Registration-service  ERROR");
            }
            

            @Override
            public ResponseEntity<ApiResponse<EmployeeDto>> getEmployeeById(String id) {
                return responseFactory.errorResponse("Employee of registration-service ERROR");
            }
    
            @Override
            public ResponseEntity<ApiResponse<Page<EmployeeResourceWiseAccessDto>>> searchEmployeeResourceAccess(
                EmployeeResourceAccessSearchDto employeeResourceAccessSearchDto) {
                return responseFactory.errorResponse("searchEmployeeResourceAccess of registration-service ERROR");
            }

            @Override
            public ResponseEntity<ApiResponse<Page<DepartmentRoomProjection>>> searchDepartmentRoomProjectionList(DepartmentRoomSearchDto departmentRoomSearchDto) {
                return responseFactory.errorResponse("searchDepartmentRoomProjectionList of registration-service ERROR");
            }

            @Override
            public ResponseEntity<ApiResponse<Page<EmployeeRoomProjection>>> getEmployeeWiseRoom(EmployeeResourceAccessSearchDto employeeResourceAccessSearchDto) {
                return responseFactory.errorResponse("getEmployeeWiseRoom of registration-service ERROR");
            }

            @Override
            public ResponseEntity<ApiResponse<Page<EmployeeDto>>> searchEmployee(EmployeeSearchDto searchDto) {
                return responseFactory.errorResponse("RegistrationAPIFallbackFactory:searchEmployee  ERROR");
            }
        };
    }
}
