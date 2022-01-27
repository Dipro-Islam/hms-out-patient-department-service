package co.egen.somch.opd.registrationapi;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "registration-service", url = "http://localhost:9014/api/v1/registration", fallbackFactory  = RegistrationAPIFallbackFactory.class)
public interface RegistrationAPI {
    @GetMapping("/room/{id}")
    ResponseEntity<Object> getRoomById(@PathVariable("id") String id);

    @GetMapping("/department/{id}")
//    @PreAuthorize("hasAnyRole('system-admin')")
    ResponseEntity<Object> getDepartmentById(@PathVariable("id") String id);

    @GetMapping("/patient-reg-info/{id}")
//    @PreAuthorize("hasAnyRole('system-admin')")
    ResponseEntity<?> getPatientRegInfoById(@PathVariable("id") String id);
}
