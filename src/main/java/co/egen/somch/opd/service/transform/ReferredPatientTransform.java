package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.ReferredPatientDto;
import co.egen.somch.common.dto.opd_service.TicketDto;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.ReferredPatient;
import co.egen.somch.opd.entity.Ticket;

import java.util.Objects;

import static co.egen.somch.opd.service.transform.AppointmentTransform.prepareAppointmentDto;
import static co.egen.somch.opd.service.transform.PrescriptionTransform.mapPrescriptionDto;
import static co.egen.somch.opd.service.transform.TicketTransform.prepareTicketDto;

public class ReferredPatientTransform {
    public static ReferredPatientDto mapReferredPatientDto(ReferredPatient referredPatient) {
        return ReferredPatientDto.builder()
                .id(referredPatient.getId())
                .referredDate(referredPatient.getReferredDate())
                .referredById(referredPatient.getReferredById())
                .referredByName(referredPatient.getReferredByName())
                .fromDepartmentId(referredPatient.getFromDepartmentId())
                .fromDepartmentName(referredPatient.getFromDepartmentName())
                .patientId(referredPatient.getPatientId())
                .patientRegId(referredPatient.getPatientRegId())
                .patientName(referredPatient.getPatientName())
                .toDepartmentId(referredPatient.getToDepartmentId())
                .toDepartmentName(referredPatient.getToDepartmentName())
                .referredToId(referredPatient.getReferredToId())
                .referredToName(referredPatient.getReferredToName())
                .referredToHospitalId(referredPatient.getReferredToHospitalId())
                .referredToHospitalName(referredPatient.getReferredToHospitalName())
                .prescriptionDto(Objects.nonNull(referredPatient.getPrescription()) && Objects.nonNull(referredPatient.getPrescription().getPrescriptionNcId()) ? mapPrescriptionDto(referredPatient.getPrescription()) : null)
                .prescriptionId(referredPatient.getPrescriptionId())
                .prescriptionNcId(referredPatient.getPrescriptionNcId())
                .appointmentDto(Objects.nonNull(referredPatient.getAppointment()) && Objects.nonNull(referredPatient.getAppointment().getAppointmentNcId()) ? prepareAppointmentDto(referredPatient.getAppointment()) : null)
                .appointmentId(referredPatient.getAppointmentId())
                .appointmentNcId(referredPatient.getAppointmentNcId())
                .ticketDto(Objects.nonNull(referredPatient.getTicket()) && Objects.nonNull(referredPatient.getTicket().getTicketNcId()) ? prepareTicketDto(referredPatient.getTicket(), new TicketDto()) : null)
                .ticketId(referredPatient.getTicketId())
                .ticketNcId(referredPatient.getTicketNcId())
                .referredType(referredPatient.getReferredType())
                .createdDate(referredPatient.getCreatedDate())
                .lastModifiedDate(referredPatient.getLastModifiedDate())
                .build();
    }

    public static ReferredPatient mapReferredPatient(ReferredPatientDto referredPatientDto) {
        return ReferredPatient.builder()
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
}
