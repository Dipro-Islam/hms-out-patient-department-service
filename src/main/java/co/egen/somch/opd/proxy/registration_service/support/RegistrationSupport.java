package co.egen.somch.opd.proxy.registration_service.support;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.opd.proxy.registration_service.RegistrationAPI;
import co.egen.somch.opd.proxy.registration_service.dto.DepartmentDto;
import co.egen.somch.opd.proxy.registration_service.dto.PatientInfo;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.proxy.registration_service.dto.RoomDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.LinkedHashMap;

@Component
public class RegistrationSupport {
    private final RegistrationAPI registrationAPI;

    public RegistrationSupport(RegistrationAPI registrationAPI) {
        this.registrationAPI = registrationAPI;
    }

    public String getRoomName(String roomId) {
        ApiResponse<RoomDto> obj = registrationAPI.getRoomById(roomId).getBody();
        return obj != null ? obj.getData().getName() : null;
    }

    public String getDepartmentName(String departmentId) {
        ApiResponse<DepartmentDto> obj = registrationAPI.getDepartmentById(departmentId).getBody();
        return obj != null ? obj.getData().getName() : null;
    }

    public PatientInfo getPatientRegInfo(PatientRegistrationSearch patientRegistrationSearch) {

        ApiResponse<Object> apiRes = registrationAPI.getPatientRegInfoByRegNo(patientRegistrationSearch).getBody();
        LinkedHashMap data = (LinkedHashMap) apiRes.getData();
        ArrayList<Object> content = (ArrayList<Object>) data.get("content");
        LinkedHashMap obj = (LinkedHashMap) content.get(0);
        String id = (String) obj.get("id");
        LinkedHashMap registrationBasicDto = (LinkedHashMap) obj.get("patientRegInfoBasicDto");
        String patientName = (String) registrationBasicDto.get("patientName");
        String genderName = (String) registrationBasicDto.get("genderName");
        Integer year = (Integer) registrationBasicDto.get("ageInYear");
        Integer month = (Integer) registrationBasicDto.get("ageInMonth");
        Integer day = (Integer) registrationBasicDto.get("ageInDay");
        Integer age = getAge(year, month, day);
        LinkedHashMap registrationContactDto = (LinkedHashMap) obj.get("patientRegInfoContactDto");
        String phoneNumber = (String) registrationContactDto.get("phoneNumber");
        String presentAddressDistrict = (String) registrationContactDto.get("presentAddressDistrict");
        String presentAddressUpazila = (String) registrationContactDto.get("presentAddressUpazila");
        String presentAddressThana = (String) registrationContactDto.get("presentAddressThana");
        String presentAddress = (String) registrationContactDto.get("presentAddress");
        return PatientInfo.builder()
                .id(id)
                .patientRegId(patientRegistrationSearch.getRegistrationNo())
                .age(age)
                .patientName(patientName)
                .genderName(genderName)
                .phoneNumber(phoneNumber)
                .presentAddressDistrict(presentAddressDistrict)
                .presentAddressUpazila(presentAddressUpazila)
                .presentAddressThana(presentAddressThana)
                .presentAddress(presentAddress)
                .build();
    }

    private Integer getAge(Integer year, Integer month, Integer day) {
        Integer age = 0;
        if (year != null) {
            age = year;
        } else if (month != null) {
            age = month;
        } else {
            age = day;
        }
        return age;
    }
}
