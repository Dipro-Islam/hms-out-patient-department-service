package co.egen.somch.opd.proxy.registration_service.support;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.opd.proxy.registration_service.RegistrationAPI;
import co.egen.somch.opd.proxy.registration_service.dto.DepartmentDto;
import co.egen.somch.opd.proxy.registration_service.dto.PatientInfo;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.proxy.registration_service.dto.RoomDto;
import org.apache.commons.lang3.reflect.FieldUtils;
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
        ApiResponse<RoomDto> apiRes = registrationAPI.getRoomById(roomId).getBody();
        return apiRes.getData().getName();
    }

    public String getDepartmentName(String departmentId) {;
        ApiResponse<DepartmentDto> apiRes =  registrationAPI.getDepartmentById(departmentId).getBody();
        return apiRes.getData().getName();
    }

    public PatientInfo getPatientRegInfo(PatientRegistrationSearch patientRegistrationSearch) {
        ApiResponse<Object> apiRes = registrationAPI.getPatientRegInfoByRegNo(patientRegistrationSearch).getBody();
        LinkedHashMap data = (LinkedHashMap) apiRes.getData();
        ArrayList<Object> content = (ArrayList<Object>) data.get("content");
        LinkedHashMap obj = (LinkedHashMap) content.get(0);
        String id = (String) obj.get("id");
        LinkedHashMap registrationBasicDto = (LinkedHashMap) obj.get("registrationBasicDto");
        String patientName =(String) registrationBasicDto.get("patientName");
        String genderName =(String) registrationBasicDto.get("genderName");
        Integer age =(Integer) registrationBasicDto.get("age");
        LinkedHashMap registrationContactDto = (LinkedHashMap)obj.get("registrationContactDto");
        String phoneNumber =(String) registrationContactDto.get("phoneNumber");
        String presentAddressDistrict =(String) registrationContactDto.get("presentAddressDistrict");
        String presentAddressUpazila =(String) registrationContactDto.get("presentAddressUpazila");
        String presentAddressThana =(String) registrationContactDto.get("presentAddressThana");
        String presentAddress =(String) registrationContactDto.get("presentAddress");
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
}
