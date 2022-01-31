package com.egen.somch.opd.controller;

import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.AppointmentController;
import co.egen.somch.opd.dto.AppointmentResponse;
import co.egen.somch.opd.service.AppointmentService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.http.ResponseEntity;

import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class AppointmentControllerTest {
    @Mock
    ApiResponseEntityFactory responseFactory;
    @Mock
    AppointmentService appointmentService;
    @Mock
    private ResponseEntity<Object> res;
    @InjectMocks
    AppointmentController appointmentController;

    @Test
    public void getAppointmentByIdTest() throws Exception {
        AppointmentResponse appointmentResponse = prepareAppointmentResponse();
        when(appointmentService.getAppointmentById("id")).thenReturn(appointmentResponse);
        when(responseFactory.getResponse(appointmentResponse)).thenReturn(res);
        ResponseEntity<?> response = appointmentController.getAppointmentById("id");
        assertNotNull(response);
    }

    private AppointmentResponse prepareAppointmentResponse() {
        return AppointmentResponse.builder()
                .id("id")
                .gender("male")
                .departmentId("departmentId")
                .age(30)
                .serialNo("SI01")
                .appointmentStatus(1)
                .roomName("room-01")
                .patientName("patientName")
                .departmentName("Eye")
                .patientRegId("R20122022-001")
                .appointmentDate("20-02-2022")
                .roomId("roomId")
                .ticketId("ticketId")
                .majorComplaint("headache")
                .build();
    }
}
