package co.egen.somch.opd.proxy.registration_service.support;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.opd.proxy.registration_service.RegistrationAPI;
import co.egen.somch.opd.proxy.registration_service.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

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

    public PatientInfo getPatientRegInfo(PatientRegistrationSearch patientRegistrationSearch) {
        ApiResponse<Page<PatientRegInfoDto>> apiRes =
            registrationAPI.getPatientRegInfoByRegNo(patientRegistrationSearch).getBody();

        PatientRegInfoDto patientRegInfoDto = apiRes.getData().getContent()
                .stream().findFirst()
                .orElseThrow(()-> new NotFoundException(String
                        .format("Patient not found with id [%s]", patientRegistrationSearch.getPatientRegId())));

        PatientRegInfoBasicDto patientRegInfoBasicDto = patientRegInfoDto.getPatientRegInfoBasicDto();
        String patientName = patientRegInfoBasicDto.getPatientName();
        String genderName = patientRegInfoBasicDto.getGenderName();
        Integer age = getAge(patientRegInfoBasicDto.getAgeInYear(), patientRegInfoBasicDto.getAgeInMonth(),
                patientRegInfoBasicDto.getAgeInDay());
        String phoneNumber = patientRegInfoDto.getPatientRegInfoContactDto().getPhoneNumber();
        String presentAddressDistrict = patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressDistrict();
        String presentAddressUpazila = patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressUpazila();
        String presentAddressThana = patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressThana();
        String presentAddress = patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddress();
        return PatientInfo.builder()
                .id(patientRegInfoDto.getId())
                .patientRegId(patientRegistrationSearch.getPatientRegId())
                .age(age)
                .patientName(patientName)
                .genderName(genderName)
                .phoneNumber(phoneNumber)
                .presentAddressDistrict(presentAddressDistrict)
                .presentAddressUpazila(presentAddressUpazila)
                .presentAddressThana(presentAddressThana)
                .presentAddress(presentAddress)
                .patientType(patientRegInfoBasicDto.getPatientTypeEnumValue())
                .build();
    }

    private Integer getAge(Integer year, Integer month, Integer day) {
        if (year != null) {
            return year;
        } else if (month != null) {
            return month;
        }
        return day;
    }
}
