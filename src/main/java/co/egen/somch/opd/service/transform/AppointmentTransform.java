package co.egen.somch.opd.service.transform;

import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.controller.request_dto.AppointmentSerialSlipDto;
import co.egen.somch.opd.controller.response_dto.AppointmentResponse;
import co.egen.somch.opd.dto.AppointmentDetailReportDto;
import co.egen.somch.opd.dto.AppointmentDto;
import co.egen.somch.opd.dto.TicketDto;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegInfoDto;

import java.time.format.DateTimeFormatter;
import java.util.Objects;


public class AppointmentTransform {

    public static AppointmentResponse prepareAppointmentResponse(
            Appointment appointment,
            PatientRegInfoDto patientRegInfoDto) {

        return AppointmentResponse.builder()
                .id(appointment.getId())
                .appointmentNcId(appointment.getAppointmentNcId())
                .chiefComplain(appointment.getChiefComplain())
                .priorityId(appointment.getPriorityId())
                .priorityDetail(appointment.getPriorityDetail())
                .serialNo(appointment.getSerialNo())
                .appointmentDate(appointment.getAppointmentDate())
                .appointmentStatus(appointment.getAppointmentStatus())
                .ticket(TicketTransform.prepareTicketDto(appointment.getTicket(), new TicketDto()))
                .ticketId(appointment.getTicketId())
                .ticketNcId(appointment.getTicketNcId())
                .departmentId(appointment.getDepartmentId())
                .departmentName(appointment.getDepartmentName())
                .doctorId(appointment.getDoctorId())
                .doctorName(appointment.getDoctorName())
                .roomId(appointment.getRoomId())
                .roomName(appointment.getRoomName())
                .createdDate(appointment.getCreatedDate())
                .lastModifiedDate(appointment.getLastModifiedDate())
                .patientId(patientRegInfoDto.getId())
                .patientRegId(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRegId())
                .patientName(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientName())
                .phoneNumber(patientRegInfoDto.getPatientRegInfoContactDto().getPhoneNumber())
                .dob(patientRegInfoDto.getPatientRegInfoBasicDto().getDob())
                .ageInDay(patientRegInfoDto.getPatientRegInfoBasicDto().getAgeInDay())
                .ageInMonth(patientRegInfoDto.getPatientRegInfoBasicDto().getAgeInMonth())
                .ageInYear(patientRegInfoDto.getPatientRegInfoBasicDto().getAgeInYear())
                .genderId(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderId())
                .genderName(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName())
                .bloodGroupId(patientRegInfoDto.getPatientRegInfoBasicDto().getBloodGroupId())
                .bloodGroupName(patientRegInfoDto.getPatientRegInfoBasicDto().getBloodGroupName())
                .patientTypeEnumKey(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientTypeEnumKey())
                .patientTypeEnumValue(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientTypeEnumValue())
                .registrationTypeEnumKey(patientRegInfoDto.getPatientRegInfoBasicDto().getRegistrationTypeEnumKey())
                .registrationTypeEnumValue(patientRegInfoDto.getPatientRegInfoBasicDto().getRegistrationTypeEnumValue())
                .patientRelationTypeEnumKey(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRelationTypeEnumKey())
                .patientRelationTypeEnumValue(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRelationTypeEnumValue())
                .presentAddressDivision(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressDivision())
                .presentAddressDistrict(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressDistrict())
                .presentAddressUpazila(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressUpazila())
                .presentAddressThana(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressThana())
                .presentAddress(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddress())
                .presentDivisionId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentDivisionId())
                .presentDistrictId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentDistrictId())
                .presentUpazilaId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentUpazilaId())
                .presentThanaId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentThanaId())
                .permanentDivisionId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentDivisionId())
                .permanentDistrictId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentDistrictId())
                .permanentUpazilaId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentUpazilaId())
                .permanentThanaId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentThanaId())
                .permanentAddressDivision(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressDivision())
                .permanentAddressDistrict(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressDistrict())
                .permanentAddressUpazila(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressUpazila())
                .permanentAddressThana(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressThana())
                .permanentAddress(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddress())
                .build();
    }

    public static Appointment prepareAppointment(AppointmentDto appointmentDto) {
        return Appointment.builder()
            .id(appointmentDto.getId())
            .appointmentNcId(appointmentDto.getAppointmentNcId())
            .serialNo(appointmentDto.getSerialNo())
            .appointmentDate(appointmentDto.getAppointmentDate())
            .appointmentStatus(appointmentDto.getAppointmentStatus())
            .ticket(new Ticket(appointmentDto.getTicketId()))
            .ticketId(appointmentDto.getTicketId())
            .patientId(appointmentDto.getPatientId())
            .patientRegId(appointmentDto.getPatientRegId())
            .departmentId(appointmentDto.getDepartmentId())
            .departmentName(appointmentDto.getDepartmentName())
            .doctorId(appointmentDto.getDoctorId())
            .doctorName(appointmentDto.getDoctorName())
            .roomId(appointmentDto.getRoomId())
            .roomName(appointmentDto.getRoomName())
            .chiefComplain(appointmentDto.getChiefComplain())
            .priorityId(appointmentDto.getPriorityId())
            .priorityDetail(appointmentDto.getPriorityDetail())
            .build();
    }

  //todo: need to fix
    public static AppointmentDto prepareAppointmentDto(Appointment appointment) {
        return AppointmentDto.builder()
            .id(appointment.getId())
            .appointmentNcId(appointment.getAppointmentNcId())
            .serialNo(appointment.getSerialNo())
            .appointmentDate(appointment.getAppointmentDate())
            .appointmentStatus(appointment.getAppointmentStatus())
            .ticket(Objects.nonNull(appointment.getTicket()) ?
                TicketTransform.prepareTicketDto(appointment.getTicket(), new TicketDto()) : null)
            .ticketId(appointment.getTicketId())
            .departmentId(appointment.getDepartmentId())
            .departmentName(appointment.getDepartmentName())
            .doctorId(appointment.getDoctorId())
            .doctorName(appointment.getDoctorName())
            .roomId(appointment.getRoomId())
            .roomName(appointment.getRoomName())
            .chiefComplain(appointment.getChiefComplain())
            .priorityId(appointment.getPriorityId())
            .priorityDetail(appointment.getPriorityDetail())
            .build();
    }

  public static String showAgeInYMD(Integer ageInYear,Integer ageInMonth, Integer ageInDay) {
    return  new StringBuilder()
      .append(ageInYear != null && ageInYear > 0 ? ageInYear + "Y " : "")
      .append(ageInMonth != null && ageInMonth > 0 ? ageInMonth + "M " : "")
      .append(ageInDay != null && ageInDay > 0 ? ageInDay + "D" : "")
      .toString();
  }

    public static AppointmentSerialSlipDto prepareAppointmentSerialSlipDto(AppointmentResponse appointmentResponse) {
      //todo: showAgeInYMD rewrite the function
        return AppointmentSerialSlipDto.builder()
                .patientRegId(appointmentResponse.getPatientRegId())
                .patientName(appointmentResponse.getPatientName())
                .appointmentDate(DateTimeFormatter.ofPattern("dd-MM-yyyy")
                        .format(appointmentResponse.getAppointmentDate()))
                .age(showAgeInYMD(appointmentResponse.getAgeInYear(),
                  appointmentResponse.getAgeInMonth(), appointmentResponse.getAgeInDay()))
                .departmentName(appointmentResponse.getDepartmentName())
                .roomName(appointmentResponse.getRoomName())
                .serialNo(String.valueOf(appointmentResponse.getSerialNo()))
                .build();
    }

    public static AppointmentDetailReportDto prepareAppointmentDetailReportDto(Appointment appointment) {
        return AppointmentDetailReportDto.builder()
                .departmentName(appointment.getDepartmentName())
                .appointmentDate(DateUtility.getStringFromDate(appointment.getAppointmentDate(), "dd/MM/yyyy"))
                .roomName(appointment.getRoomName())
                .doctorName(appointment.getDoctorName())
                .serialNo(String.valueOf(appointment.getSerialNo()))
                .patientRegId(appointment.getTicket().getPatientRegId())
                .build();
    }


}
