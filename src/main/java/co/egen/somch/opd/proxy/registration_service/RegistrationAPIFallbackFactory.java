package co.egen.somch.opd.proxy.registration_service;

import co.egen.somch.common.dto.registration_service.*;
import co.egen.somch.common.dto.registration_service.EmployeeResourceWiseAccessSearchDto;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.exception.UserInformException;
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
      public ResponseEntity<ApiResponse<Page<PatientRegInfoDto>>> searchPatientRegInfo(
        PatientRegistrationSearch searchDto) {
        return responseFactory.errorResponse("patientInfo of Registration-service  ERROR");
      }

      @Override
      public ResponseEntity<ApiResponse<Page<PatientRegInfoDto>>> searchPatientRegInfoForPatient(
        PatientRegistrationSearch searchDto) {
        return responseFactory.errorResponse("patientInfo of Registration-service  ERROR");
      }

      @Override
      public ResponseEntity<ApiResponse<List<EmployeeDepartmentProjection>>> getAllEmployeeDepartmentByCurrentEmployee(
        List<ResourceWiseAccessEnum> resourceWiseAccessEnumList
      ){
        return responseFactory.errorResponse("EmployeeDepartment By CurrentEmployee of Registration-service  ERROR");
      }

      @Override
      public ResponseEntity<ApiResponse<EmployeeDto>> getEmployeeById(String id) {
        return responseFactory.errorResponse("Employee of registration-service ERROR");
      }

      @Override
      public ResponseEntity<ApiResponse<Page<EmployeeResourceWiseAccessDto>>> searchEmployeeWiseResourceAccess(
        EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto) {
        throw new UserInformException("error in search employee resource access");
        //return responseFactory.errorResponse("searchEmployeeResourceAccess of registration-service ERROR");
      }

      @Override
      public ResponseEntity<ApiResponse<Page<DepartmentRoomProjection>>> searchDepartmentRoomProjectionList(DepartmentRoomSearchDto departmentRoomSearchDto) {
        return responseFactory.errorResponse("searchDepartmentRoomProjectionList of registration-service ERROR");
      }

      @Override
      public ResponseEntity<ApiResponse<Page<EmployeeDto>>> searchEmployee(EmployeeSearchDto searchDto) {
        return responseFactory.errorResponse("RegistrationAPIFallbackFactory:searchEmployee  ERROR");
      }
      @Override
      public ResponseEntity<ApiResponse<Page<DepartmentDto>>> searchDepartment(DepartmentSearchDto departmentSearchDto) {
        return responseFactory.errorResponse("RegistrationAPIFallbackFactory:searchDepartment  ERROR");
      }

      @Override
      public ResponseEntity<ApiResponse<Page<EmployeeDepartmentDto>>> searchWithEmployeeAndDepartment(EmployeeDepartmentSearchDto employeeDepartmentSearchDto) {
        return responseFactory.errorResponse("RegistrationAPIFallbackFactory:searchEmployeeDepartment  ERROR");
      }

      @Override
      public ResponseEntity<ApiResponse<Page<EmployeeRoomProjection>>> searchEmployeeWiseRoom(EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto) {
        return responseFactory.errorResponse("RegistrationAPIFallbackFactory:searchEmployeeWiseRoom  ERROR");
      }
    };
  }
}
