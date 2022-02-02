package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.AppointmentResponse;
import co.egen.somch.opd.entity.Appointment;

public class AppointmentTransform {
    public static AppointmentResponse convertToResponse(Appointment appointment, AppointmentResponse response) {
        response.setId(appointment.getId());
        return response;
    }
}
