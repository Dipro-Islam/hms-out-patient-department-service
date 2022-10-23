package co.egen.somch.opd.proxy.registration_service.support;

import co.egen.somch.common.dto.registration_service.DepartmentDto;
import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.dto.registration_service.RoomDto;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.opd.proxy.registration_service.RegistrationAPI;
import co.egen.somch.opd.proxy.registration_service.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Component
public class RegistrationSupport {
    private final RegistrationAPI registrationAPI;

    public RegistrationSupport(RegistrationAPI registrationAPI) {
        this.registrationAPI = registrationAPI;
    }

    public String getRoomName(String roomId) {
        ApiResponse<RoomDto> obj = registrationAPI.getRoomById(roomId).getBody();
        return obj.getData() != null ? obj.getData().getName() : null;
    }

    public String getDepartmentName(String departmentId) {
        ApiResponse<DepartmentDto> obj = registrationAPI.getDepartmentById(departmentId).getBody();
        return obj.getData() != null ? obj.getData().getName() : null;
    }

    public PatientRegInfoDto getPatientRegInfo(PatientRegistrationSearch patientRegistrationSearch) {
        ApiResponse<Page<PatientRegInfoDto>> apiRes =
            registrationAPI.searchPatientRegInfo(patientRegistrationSearch).getBody();

        PatientRegInfoDto patientRegInfoDto = apiRes.getData().getContent()
                .stream().findFirst()
                .orElseThrow(()-> new NotFoundException(String
                        .format("Patient not found with id [%s]", patientRegistrationSearch.getPatientRegId())));

      return patientRegInfoDto;
    }

    public List<PatientRegInfoDto> getPatientRegInfoList(PatientRegistrationSearch patientRegistrationSearch) {
        ApiResponse<Page<PatientRegInfoDto>> apiRes =
            registrationAPI.searchPatientRegInfo(patientRegistrationSearch).getBody();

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
}
