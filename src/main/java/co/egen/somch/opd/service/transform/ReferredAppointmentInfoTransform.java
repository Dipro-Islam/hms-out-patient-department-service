package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.AppointmentDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.dto.opd_service.ReferredAppointmentInfoDto;
import co.egen.somch.common.dto.opd_service.TicketDto;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.ReferredAppointmentInfo;
import co.egen.somch.opd.entity.Ticket;

import java.time.LocalDate;
import java.util.Objects;

import static co.egen.somch.opd.service.transform.AppointmentTransform.prepareAppointmentDto;
import static co.egen.somch.opd.service.transform.PrescriptionTransform.mapPrescriptionDto;
import static co.egen.somch.opd.service.transform.TicketTransform.prepareTicketDto;

public class ReferredAppointmentInfoTransform {

    public static ReferredAppointmentInfoDto mapReferredAppointmentInfoDto(ReferredAppointmentInfo referredAppointmentInfo) {
        return ReferredAppointmentInfoDto.builder()
                .id(referredAppointmentInfo.getId())
                .referredDate(referredAppointmentInfo.getReferredDate())
                .referredById(referredAppointmentInfo.getReferredById())
                .referredByName(referredAppointmentInfo.getReferredByName())
                .fromDepartmentId(referredAppointmentInfo.getFromDepartmentId())
                .fromDepartmentName(referredAppointmentInfo.getFromDepartmentName())
                .patientId(referredAppointmentInfo.getPatientId())
                .patientRegId(referredAppointmentInfo.getPatientRegId())
                .patientName(referredAppointmentInfo.getPatientName())
                .toDepartmentId(referredAppointmentInfo.getToDepartmentId())
                .toDepartmentName(referredAppointmentInfo.getToDepartmentName())
                .referredToId(referredAppointmentInfo.getReferredToId())
                .referredToName(referredAppointmentInfo.getReferredToName())
                .referredToHospitalId(referredAppointmentInfo.getReferredToHospitalId())
                .referredToHospitalName(referredAppointmentInfo.getReferredToHospitalName())
                .prescriptionDto(Objects.nonNull(referredAppointmentInfo.getPrescription())
                  && Objects.nonNull(referredAppointmentInfo.getPrescription().getPrescriptionNcId())
                  ? mapPrescriptionDto(referredAppointmentInfo.getPrescription()) : null)
                .prescriptionId(referredAppointmentInfo.getPrescriptionId())
                .prescriptionNcId(referredAppointmentInfo.getPrescriptionNcId())
                .appointmentDto(Objects.nonNull(referredAppointmentInfo.getAppointment())
                  && Objects.nonNull(referredAppointmentInfo.getAppointment().getAppointmentNcId())
                  ? prepareAppointmentDto(referredAppointmentInfo.getAppointment()) : null)
                .appointmentId(referredAppointmentInfo.getAppointmentId())
                .appointmentNcId(referredAppointmentInfo.getAppointmentNcId())
                .ticketDto(Objects.nonNull(referredAppointmentInfo.getTicket())
                  && Objects.nonNull(referredAppointmentInfo.getTicket().getTicketNcId())
                  ? prepareTicketDto(referredAppointmentInfo.getTicket(), new TicketDto()) : null)
                .ticketId(referredAppointmentInfo.getTicketId())
                .ticketNcId(referredAppointmentInfo.getTicketNcId())
                .referredType(referredAppointmentInfo.getReferredType())
                .createdDate(referredAppointmentInfo.getCreatedDate())
                .lastModifiedDate(referredAppointmentInfo.getLastModifiedDate())
                .build();
    }

    public static ReferredAppointmentInfo mapReferredPatient(ReferredAppointmentInfoDto referredPatientDto) {
        return ReferredAppointmentInfo.builder()
                .id(referredPatientDto.getId())
                .referredDate(referredPatientDto.getReferredDate())
                .referredById(referredPatientDto.getReferredById())
                .referredByName(referredPatientDto.getReferredByName())
                .fromDepartmentId(referredPatientDto.getFromDepartmentId())
                .fromDepartmentName(referredPatientDto.getFromDepartmentName())
                .patientId(referredPatientDto.getPatientId())
                .patientRegId(referredPatientDto.getPatientRegId())
                .patientName(referredPatientDto.getPatientName())
                .toDepartmentId(referredPatientDto.getToDepartmentId())
                .toDepartmentName(referredPatientDto.getToDepartmentName())
                .referredToId(referredPatientDto.getReferredToId())
                .referredToName(referredPatientDto.getReferredToName())
                .referredToHospitalId(referredPatientDto.getReferredToHospitalId())
                .referredToHospitalName(referredPatientDto.getReferredToHospitalName())
                .prescription(new Prescription(referredPatientDto.getPrescriptionId()))
                .prescriptionId(referredPatientDto.getPrescriptionId())
                .prescriptionNcId(referredPatientDto.getPrescriptionNcId())
                .appointment(new Appointment(referredPatientDto.getAppointmentId()))
                .appointmentId(referredPatientDto.getAppointmentId())
                .appointmentNcId(referredPatientDto.getAppointmentNcId())
                .ticket(new Ticket(referredPatientDto.getTicketId()))
                .ticketId(referredPatientDto.getTicketId())
                .ticketNcId(referredPatientDto.getTicketNcId())
                .referredType(referredPatientDto.getReferredType())
                .build();
    }

    public static ReferredAppointmentInfoDto toReferredAppointmentInfoDto(ReferredAppointmentInfo referredAppointmentInfo) {

        return ReferredAppointmentInfoDto.builder()
          .id(referredAppointmentInfo.getId())
          .referredDate(referredAppointmentInfo.getReferredDate())
          .referredById(referredAppointmentInfo.getReferredById())
          .referredByName(referredAppointmentInfo.getReferredByName())
          .fromDepartmentId(referredAppointmentInfo.getFromDepartmentId())
          .fromDepartmentName(referredAppointmentInfo.getFromDepartmentName())
          .patientId(referredAppointmentInfo.getPatientId())
          .patientRegId(referredAppointmentInfo.getPatientRegId())
          .patientName(referredAppointmentInfo.getPatientName())
          .toDepartmentId(referredAppointmentInfo.getToDepartmentId())
          .toDepartmentName(referredAppointmentInfo.getToDepartmentName())
          .referredToId(referredAppointmentInfo.getReferredToId())
          .referredToName(referredAppointmentInfo.getReferredToName())
          .referredToHospitalId(referredAppointmentInfo.getReferredToHospitalId())
          .referredToHospitalName(referredAppointmentInfo.getReferredToHospitalName())
          .prescriptionDto(new PrescriptionDto(referredAppointmentInfo.getPrescriptionId()))
          .prescriptionId(referredAppointmentInfo.getPrescriptionId())
          .prescriptionNcId(referredAppointmentInfo.getPrescriptionNcId())
          .appointmentDto(new AppointmentDto(referredAppointmentInfo.getAppointmentId()))
          .appointmentId(referredAppointmentInfo.getAppointmentId())
          .appointmentNcId(referredAppointmentInfo.getAppointmentNcId())
          .ticketDto(new TicketDto(referredAppointmentInfo.getTicketId()))
          .ticketId(referredAppointmentInfo.getTicketId())
          .ticketNcId(referredAppointmentInfo.getTicketNcId())
          .referredType(referredAppointmentInfo.getReferredType())
          .build();
    }


    public static AppointmentDto toAppointmentDto(ReferredAppointmentInfo referredAppointmentInfo, PrescriptionDto prescriptionDto) {
        return AppointmentDto.builder()
          .referredAppointmentInfoId(referredAppointmentInfo.getId())
          .ticketId(referredAppointmentInfo.getTicket().getId())
          .ticketNcId(referredAppointmentInfo.getTicketNcId())
          .departmentId(referredAppointmentInfo.getToDepartmentId())
          .departmentName(referredAppointmentInfo.getToDepartmentName())
          .roomId(referredAppointmentInfo.getToRoomId())
          .roomName(referredAppointmentInfo.getToRoomName())
          .doctorId(referredAppointmentInfo.getReferredToId())
          .doctorName(referredAppointmentInfo.getReferredToName())
          .patientId(referredAppointmentInfo.getPatientId())
          .patientRegId(referredAppointmentInfo.getPatientRegId())
          .appointmentDate(LocalDate.now())
          .userInputForChiefComplaint(prescriptionDto.getAppointmentDto().getTicket().getUserInputForChiefComplaint())
          .opdLookupDetailIdForChiefComplaint(prescriptionDto.getAppointmentDto().getTicket().getOpdLookupDetailIdForChiefComplaint())
          .opdLookupDetailNameForChiefComplaint(prescriptionDto.getAppointmentDto().getTicket().getOpdLookupDetailNameForChiefComplaint())
          .opdLookupDetailNcIdForChiefComplaint(prescriptionDto.getAppointmentDto().getTicket().getOpdLookupDetailNcIdForChiefComplaint())
          .referenceReferredAppointmentId(referredAppointmentInfo.getId())
          .build();
    }

}
