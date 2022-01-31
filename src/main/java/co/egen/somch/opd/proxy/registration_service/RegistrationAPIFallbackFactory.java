package co.egen.somch.opd.proxy.registration_service;

import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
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
            public ResponseEntity<Object> getRoomById(String id) {
                return responseFactory.errorResponse("room of Registration-service ERROR", new Exception(cause));
            }

            @Override
            public ResponseEntity<Object> getDepartmentById(String id) {
                return responseFactory.errorResponse("department of Registration-service ERROR", new Exception(cause));
            }

            @Override
            public ResponseEntity<?> getPatientRegInfoById(String id) {
                return responseFactory.errorResponse("patientInfo of Registration-service  ERROR", new Exception(cause));
            }

            @Override
            public ResponseEntity<?> getPatientRegInfoByRegNo(PatientRegistrationSearch searchDto) {
                return responseFactory.errorResponse("patientInfo of Registration-service  ERROR", new Exception(cause));
            }
        };
    }
}
