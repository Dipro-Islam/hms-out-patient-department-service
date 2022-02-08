package co.egen.somch.opd.proxy.registration_service;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.proxy.registration_service.dto.DepartmentDto;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegInfoDto;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.proxy.registration_service.dto.RoomDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;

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
            public ResponseEntity<ApiResponse<Page<PatientRegInfoDto>>> getPatientRegInfoByRegNo(
                PatientRegistrationSearch searchDto) {
                return responseFactory.errorResponse("patientInfo of Registration-service  ERROR");
            }
        };
    }
}
