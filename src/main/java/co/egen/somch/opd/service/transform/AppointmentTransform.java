package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.controller.request_dto.AppointmentSerialSlipDto;
import co.egen.somch.opd.controller.response_dto.AppointmentResponse;
import co.egen.somch.common.dto.opd_service.AppointmentDetailReportDto;
import co.egen.somch.common.dto.opd_service.AppointmentDto;
import co.egen.somch.common.dto.opd_service.TicketDto;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.Ticket;
import org.apache.commons.lang3.StringUtils;

import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.AgeUtil.AGE_SHORT_FORMATTER;
import static co.egen.somch.common.utill.AgeUtil.getAge;
import static co.egen.somch.common.utill.DateUtility.getDate;
import static co.egen.somch.common.utill.DateUtility.today;


public class AppointmentTransform {

  private static final String DATE_FORMAT = "dd/MM/yyyy";

  public static AppointmentResponse prepareAppointmentResponse(
    Appointment appointment,
    PatientRegInfoDto patientRegInfoDto) {

    return AppointmentResponse.builder()
      .id(appointment.getId())
      .appointmentNcId(appointment.getAppointmentNcId())

      .userInputForChiefComplaint(appointment.getUserInputForChiefComplaint())
      .opdLookupDetailIdForChiefComplaint(appointment.getOpdLookupDetailIdForChiefComplaint())
      .opdLookupDetailNameForChiefComplaint(appointment.getOpdLookupDetailNameForChiefComplaint())
      .opdLookupDetailNcIdForChiefComplaint(appointment.getOpdLookupDetailNcIdForChiefComplaint())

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
      .referredAppointmentInfoDto(Objects.nonNull(appointment.getReferredAppointmentInfo()) ?
        ReferredAppointmentInfoTransform.mapReferredAppointmentInfoDto(appointment.getReferredAppointmentInfo()) : null)
      .referredAppointmentInfoDtoId(appointment.getReferredAppointmentInfoId())
      .createdDate(appointment.getCreatedDate())
      .lastModifiedDate(appointment.getLastModifiedDate())
      .dghsHealthId(appointment.getDghsHealthId())
      .patientId(patientRegInfoDto.getId())
      .patientRegId(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRegId())
      .patientName(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientName())
      .phoneNumber(patientRegInfoDto.getPatientRegInfoContactDto().getPhoneNumber())
      .dob(patientRegInfoDto.getPatientRegInfoBasicDto().getDob())
      .genderId(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderId())
      .genderName(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName())
      .bloodGroupId(patientRegInfoDto.getPatientRegInfoBasicDto().getBloodGroupId())
      .bloodGroupName(patientRegInfoDto.getPatientRegInfoBasicDto().getBloodGroupName())
      .profileImageFileId(patientRegInfoDto.getPatientRegInfoBasicDto().getProfileImageFileId())
      .patientTypeEnumKey(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientTypeEnumKey())
      .patientTypeEnumValue(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientTypeEnumValue())
      .registrationTypeEnumKey(patientRegInfoDto.getPatientRegInfoBasicDto().getRegistrationTypeEnumKey())
      .registrationTypeEnumValue(patientRegInfoDto.getPatientRegInfoBasicDto().getRegistrationTypeEnumValue())
      .patientRelationTypeEnumKey(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRelationTypeEnumKey())
      .patientRelationTypeEnumValue(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRelationTypeEnumValue())
      .presentAddressDivision(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressDivision())
      .presentAddressDistrict(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressDistrict())
      .presentAddressUpazila(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressUpazila())
      .presentAddress(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddress())
      .presentDivisionId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentDivisionId())
      .presentDistrictId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentDistrictId())
      .presentUpazilaId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentUpazilaId())
      .permanentDivisionId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentDivisionId())
      .permanentDistrictId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentDistrictId())
      .permanentUpazilaId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentUpazilaId())
      .permanentAddressDivision(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressDivision())
      .permanentAddressDistrict(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressDistrict())
      .permanentAddressUpazila(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressUpazila())
      .permanentAddress(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddress())
      .prescribedAt(appointment.getPrescribedAt())
      .prescribedById(appointment.getPrescribedById())
      .prescribedByName(appointment.getPrescribedByName())
      .referenceReferredAppointmentId(appointment.getReferenceReferredAppointmentId())
      .dghsHealthId(appointment.getDghsHealthId())
      .build();
  }

  public static Appointment prepareAppointment(AppointmentDto appointmentDto, PatientRegInfoDto patientRegInfoDto) {
    return Appointment.builder()
      .id(appointmentDto.getId())
      .appointmentNcId(appointmentDto.getAppointmentNcId())
      .serialNo(appointmentDto.getSerialNo())
      .appointmentDate(appointmentDto.getAppointmentDate())
      .appointmentStatus(appointmentDto.getAppointmentStatus())
      .ticket(new Ticket(appointmentDto.getTicketId()))
      .ticketId(appointmentDto.getTicketId())
      .patientId(appointmentDto.getPatientId())
      .patientName(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientName())
      .patientRegId(appointmentDto.getPatientRegId())
      .departmentId(appointmentDto.getDepartmentId())
      .departmentName(appointmentDto.getDepartmentName())
      .doctorId(appointmentDto.getDoctorId())
      .doctorName(appointmentDto.getDoctorName())
      .roomId(appointmentDto.getRoomId())
      .roomName(appointmentDto.getRoomName())

      .userInputForChiefComplaint(appointmentDto.getUserInputForChiefComplaint())
      .opdLookupDetailIdForChiefComplaint(appointmentDto.getOpdLookupDetailIdForChiefComplaint())
      .opdLookupDetailNameForChiefComplaint(appointmentDto.getOpdLookupDetailNameForChiefComplaint())
      .opdLookupDetailNcIdForChiefComplaint(appointmentDto.getOpdLookupDetailNcIdForChiefComplaint())

      .priorityId(appointmentDto.getPriorityId())
      .priorityDetail(appointmentDto.getPriorityDetail())
      .referredAppointmentInfo( null)
      .referredAppointmentInfoId(appointmentDto.getReferredAppointmentInfoId())
      .referenceReferredAppointmentId(appointmentDto.getReferenceReferredAppointmentId())
      .dghsHealthId(appointmentDto.getDghsHealthId())
      .build();
  }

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

      .userInputForChiefComplaint(appointment.getUserInputForChiefComplaint())
      .opdLookupDetailIdForChiefComplaint(appointment.getOpdLookupDetailIdForChiefComplaint())
      .opdLookupDetailNameForChiefComplaint(appointment.getOpdLookupDetailNameForChiefComplaint())
      .opdLookupDetailNcIdForChiefComplaint(appointment.getOpdLookupDetailNcIdForChiefComplaint())

      .priorityId(appointment.getPriorityId())
      .priorityDetail(appointment.getPriorityDetail())
      .referredAppointmentInfoDto(null)
      .referredAppointmentInfoId(appointment.getReferredAppointmentInfoId())
      .dghsHealthId(appointment.getDghsHealthId())
      .build();
  }

  public static AppointmentSerialSlipDto prepareAppointmentSerialSlipDto(AppointmentResponse appointmentResponse) {
    //todo: showAgeInYMD rewrite the function
    return AppointmentSerialSlipDto.builder()
      .dghsHealthId(appointmentResponse.getDghsHealthId())
      .patientRegId(appointmentResponse.getPatientRegId())
      .patientName(appointmentResponse.getPatientName())
      .appointmentDate(DateTimeFormatter.ofPattern(DATE_FORMAT)
        .format(appointmentResponse.getAppointmentDate()))
      .age(getAge(getDate(appointmentResponse.getDob()), today(), AGE_SHORT_FORMATTER))
      .departmentName(appointmentResponse.getDepartmentName())
      .roomName(appointmentResponse.getRoomName())
      .serialNo(StringUtils.leftPad("" + appointmentResponse.getSerialNo(), 2, '0'))
      .price(Objects.nonNull(appointmentResponse.getTicket()) ? appointmentResponse.getTicket().getPrice(): 0.0)
      .build();
  }

  public static AppointmentDetailReportDto prepareAppointmentDetailReportDto(Appointment appointment) {
    return AppointmentDetailReportDto.builder()
      .departmentName(appointment.getDepartmentName())
      .appointmentDate(DateUtility.getStringFromDate(appointment.getAppointmentDate(), "dd/MM/yyyy"))
      .roomName(appointment.getRoomName())
      .doctorId(appointment.getDoctorId())
      .doctorName(appointment.getDoctorName())
      .patientRegId(appointment.getTicket().getPatientRegId())
      .appointmentNcId(appointment.getAppointmentNcId())
      .serialNo(String.valueOf(appointment.getSerialNo()))
      .appointmentStatus(appointment.getAppointmentStatus().name())
      .build();
  }

  public static List<AppointmentDetailReportDto> appointmentDetailReportDtoList(List<Appointment> appointmentList) {
    return appointmentList.stream()
      .map(itm-> prepareAppointmentDetailReportDto(itm))
      .sorted(Comparator.comparing(AppointmentDetailReportDto::getDepartmentName, Comparator.nullsFirst(Comparator.naturalOrder())))
      .collect(Collectors.toList());
  }

  public static List<String> getPatientIdListFromAppointment(List<Appointment> appointmentList) {
    return appointmentList.stream()
      .map(itm -> itm.getPatientRegId())
      .collect(Collectors.toList());
  }

  public static List<String> getDoctorIdListFromAppointment(List<Appointment> appointmentList) {
    return appointmentList.stream()
      .filter(Objects::nonNull)
      .map(itm-> itm.getDoctorId()).collect(Collectors.toList());
  }


}
