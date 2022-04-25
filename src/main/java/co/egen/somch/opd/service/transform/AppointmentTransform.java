package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.controller.response_dto.AppointmentResponse;
import co.egen.somch.opd.dto.AppointmentDto;
import co.egen.somch.opd.dto.TicketDto;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegInfoDto;


public class AppointmentTransform {

    public static AppointmentResponse prepareAppointmentResponse(
            Appointment appointment,
            PatientRegInfoDto patientRegInfoDto) {

        return AppointmentResponse.builder()
                .id(appointment.getId())
                .appointmentId(appointment.getAppointmentId())
                .chiefComplain(appointment.getChiefComplain())
                .priorityId(appointment.getPriorityId())
                .priorityDetail(appointment.getPriorityDetail())
                .serialNo(appointment.getSerialNo())
                .appointmentDate(appointment.getAppointmentDate())
                .appointmentStatus(appointment.getAppointmentStatus())
                .ticket(TicketTransform.prepareTicketDto(appointment.getTicket(), new TicketDto()))
                .ticketId(appointment.getTicketId())
                .departmentId(appointment.getDepartmentId())
                .departmentName(appointment.getDepartmentName())
                .doctorId(appointment.getDoctorId())
                .doctorName(appointment.getDoctorName())
                .roomId(appointment.getRoomId())
                .roomName(appointment.getRoomName())
                .createdDate(appointment.getCreatedDate())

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

    public static Appointment prepareAppointment(Appointment appointment, AppointmentDto appointmentDto) {
        return appointment
                .setId(appointmentDto.getId())
                .setAppointmentId(appointmentDto.getAppointmentId())
                .setSerialNo(appointmentDto.getSerialNo())
                .setAppointmentDate(appointmentDto.getAppointmentDate())
                .setAppointmentStatus(appointmentDto.getAppointmentStatus())
                .setTicket(new Ticket(appointmentDto.getTicketId()))
                .setTicketId(appointmentDto.getTicketId())
                .setDepartmentId(appointmentDto.getDepartmentId())
                .setDepartmentName(appointmentDto.getDepartmentName())
                .setDoctorId(appointmentDto.getDoctorId())
                .setDoctorName(appointmentDto.getDoctorName())
                .setRoomId(appointmentDto.getRoomId())
                .setRoomName(appointmentDto.getRoomName())
                .setChiefComplain(appointmentDto.getChiefComplain())
                .setPriorityId(appointmentDto.getPriorityId())
                .setPriorityDetail(appointmentDto.getPriorityDetail());
    }

    public static AppointmentDto prepareAppointmentDto(Appointment appointment, AppointmentDto appointmentDto) {
        return appointmentDto
                .setId(appointment.getId())
                .setAppointmentId(appointmentDto.getAppointmentId())
                .setSerialNo(appointment.getSerialNo())
                .setAppointmentDate(appointment.getAppointmentDate())
                .setAppointmentStatus(appointment.getAppointmentStatus())
                .setTicket(TicketTransform.prepareTicketDto(appointment.getTicket(), new TicketDto()))
                .setTicketId(appointment.getTicketId())
                .setDepartmentId(appointment.getDepartmentId())
                .setDepartmentName(appointment.getDepartmentName())
                .setDoctorId(appointment.getDoctorId())
                .setDoctorName(appointment.getDoctorName())
                .setRoomId(appointment.getRoomId())
                .setRoomName(appointment.getRoomName())
                .setChiefComplain(appointmentDto.getChiefComplain())
                .setPriorityId(appointmentDto.getPriorityId())
                .setPriorityDetail(appointmentDto.getPriorityDetail());
    }


/*    public Iterable<Appointment> retrieveAppointments(AppointmentSearchDto searchDto) {
        Predicate predicate = getAppointmentPredicate(searchDto);
        return appointmentRepository.findAll(predicate);
    }

    public List<Appointment> convertToAppointmentList(Iterable<Appointment> iterable) {
        Iterator<Appointment> appointmentList = iterable.iterator();
        List<Appointment> list = new LinkedList<>();
        appointmentList.forEachRemaining(list::add);
        return list;
    }*/
}
