package co.egen.somch.opd.proxy.registration_service;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.proxy.registration_service.dto.DepartmentDto;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.proxy.registration_service.dto.RoomDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class RegistrationAPIFallbackFactory implements FallbackFactory<RegistrationAPI> {

    private ApiResponseEntityFactory responseFactory;

    @Autowired
    public RegistrationAPIFallbackFactory(ApiResponseEntityFactory responseFactory) {
        this.responseFactory = responseFactory;
    }

    @Override
    public RegistrationAPI create(Throwable cause) {
        return new RegistrationAPI() {
            @Override
            public ResponseEntity<ApiResponse<RoomDto>>  getRoomById(String id) {
                return responseFactory.errorResponse("room of Registration-service ERROR");
            }

            @Override
            public ResponseEntity<ApiResponse<DepartmentDto>> getDepartmentById(String id) {
                return responseFactory.errorResponse("department of Registration-service ERROR");
            }

            @Override
            public ResponseEntity<ApiResponse<Object>> getPatientRegInfoById(String id) {
                return responseFactory.errorResponse("patientInfo of Registration-service  ERROR");
            }

            @Override
            public ResponseEntity<ApiResponse<Object>> getPatientRegInfoByRegNo(PatientRegistrationSearch searchDto) {
                return responseFactory.errorResponse("patientInfo of Registration-service  ERROR");
            }
        };
    }
}
