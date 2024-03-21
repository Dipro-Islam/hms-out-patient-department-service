package co.egen.somch.opd.proxy.registration_service.support;

import co.egen.somch.common.dto.registration_service.*;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.exception.ForbiddenException;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.opd.proxy.registration_service.RegistrationAPI;
import co.egen.somch.opd.proxy.registration_service.dto.*;
import feign.FeignException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
public class RegistrationSupport {

    private final RegistrationAPI registrationAPI;

    public RegistrationSupport(RegistrationAPI registrationAPI) {
        this.registrationAPI = registrationAPI;
    }


    public PatientRegInfoDto getPatientRegInfo(PatientRegistrationSearch patientRegistrationSearch) {
        ApiResponse<Page<PatientRegInfoDto>> apiRes =
          registrationAPI.searchPatientRegInfo(patientRegistrationSearch).getBody();

        PatientRegInfoDto patientRegInfoDto = apiRes.getData().getContent()
          .stream().findFirst()
          .orElseThrow(()-> new UserInformException(String
            .format("Patient not found with id [%s]", patientRegistrationSearch.getPatientRegId())));

        return patientRegInfoDto;
    }

    public List<PatientRegInfoDto> getPatientRegInfoList(PatientRegistrationSearch patientRegistrationSearch) {
        ApiResponse<Page<PatientRegInfoDto>> apiRes;
        try{
             apiRes = registrationAPI.searchPatientRegInfo(patientRegistrationSearch).getBody();
        }catch(FeignException.FeignClientException.Forbidden fe){
            log.error(fe.getMessage());
            throw new ForbiddenException("Do not have access to patient reg info");
        }
        return apiRes.getData().getContent();
    }

    public List<PatientRegInfoDto> getPatientRegInfoListForPatient(PatientRegistrationSearch patientRegistrationSearch) {
        ApiResponse<Page<PatientRegInfoDto>> apiRes =
          registrationAPI.searchPatientRegInfoForPatient(patientRegistrationSearch).getBody();

        return apiRes.getData().getContent();
    }

    public List<EmployeeDepartmentProjection> getAllEmployeeDepartmentByEmployeeId(List<ResourceWiseAccessEnum> resourceWiseAccessEnumList) {
        ApiResponse<List<EmployeeDepartmentProjection>> apiRes =
          registrationAPI.getAllEmployeeDepartmentByCurrentEmployee(resourceWiseAccessEnumList).getBody();
        return apiRes.getData();
    }

    public EmployeeDto getEmployeeById(String id) {
        ApiResponse<EmployeeDto> apiRes = registrationAPI.getEmployeeById(id).getBody();
        return apiRes.getData();
    }

    public Page<DepartmentDto> searchDepartment(DepartmentSearchDto departmentSearchDto) {
        ApiResponse<Page<DepartmentDto>> apiResponse = registrationAPI.searchDepartment(departmentSearchDto).getBody();
        return apiResponse.getData();
    }

    public Page<EmployeeDepartmentDto> searchEmployeeDepartment(EmployeeDepartmentSearchDto employeeDepartmentSearchDto) {
        ApiResponse<Page<EmployeeDepartmentDto>> apiResponse = registrationAPI.searchWithEmployeeAndDepartment(employeeDepartmentSearchDto).getBody();
        return apiResponse.getData();
    }

    public Page<EmployeeRoomProjection> getEmployeeWiseRoom(EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto) {
        ApiResponse<Page<EmployeeRoomProjection>> apiResponse = registrationAPI.searchEmployeeWiseRoom(employeeResourceWiseAccessSearchDto).getBody();
        return apiResponse.getData();
    }


}
