package co.egen.somch.opd.registrationapi.support;

import co.egen.somch.opd.registrationapi.RegistrationAPI;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;

@Component
public class RegistrationService {
    private final RegistrationAPI registrationAPI;

    public RegistrationService(RegistrationAPI registrationAPI) {
        this.registrationAPI = registrationAPI;
    }

    public String getRoomName(String roomId) {
        LinkedHashMap apiResponse = (LinkedHashMap) registrationAPI.getRoomById(roomId).getBody();
        LinkedHashMap room = (LinkedHashMap) apiResponse.get("data");
        String roomName = (String) room.get("name");
        return roomName;
    }

    public String getDepartmentName(String departmentId) {
        LinkedHashMap apiResponse = (LinkedHashMap) registrationAPI.getDepartmentById(departmentId).getBody();
        LinkedHashMap department = (LinkedHashMap) apiResponse.get("data");
        String roomName = (String) department.get("name");
        return roomName;
    }

    public String getPatientRegInfo(String patientRegId) {
        LinkedHashMap apiResponse = (LinkedHashMap) registrationAPI.getPatientRegInfoById(patientRegId).getBody();
        LinkedHashMap patient = (LinkedHashMap) apiResponse.get("data");
        String roomName = (String) patient.get("name");
        return roomName;
    }
}
