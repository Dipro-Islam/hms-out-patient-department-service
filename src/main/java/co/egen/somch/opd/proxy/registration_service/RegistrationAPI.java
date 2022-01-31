package co.egen.somch.opd.proxy.registration_service;

import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "registration-service", fallbackFactory  = RegistrationAPIFallbackFactory.class,
configuration = RegistrationServiceProxyConfiguration.class)
public interface RegistrationAPI {
    @GetMapping("/api/v1/registration/room/{id}")
    ResponseEntity<Object> getRoomById(@PathVariable("id") String id);

    @GetMapping("/api/v1/registration/department/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    ResponseEntity<Object> getDepartmentById(@PathVariable("id") String id);

    @GetMapping("/api/v1/registration/patient-reg-info/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    ResponseEntity<?> getPatientRegInfoById(@PathVariable("id") String id);

    @PostMapping("/api/v1/registration/patient-reg-info/search")
    @PreAuthorize("hasAnyRole('system-admin')")
    ResponseEntity<?> getPatientRegInfoByRegNo(@RequestBody PatientRegistrationSearch searchDto);
}
