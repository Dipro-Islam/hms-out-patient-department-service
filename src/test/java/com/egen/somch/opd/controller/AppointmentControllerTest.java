package com.egen.somch.opd.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.AppointmentController;
import co.egen.somch.opd.dto.AppointmentRequest;
import co.egen.somch.opd.dto.AppointmentResponse;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.service.AppointmentService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class AppointmentControllerTest {
    @Mock
    ApiResponseEntityFactory responseFactory;
    @Mock
    AppointmentService appointmentService;
    @Mock
    private ResponseEntity<ApiResponse<Object>> res;
    @Mock
    private PageImpl pagedData;
    @InjectMocks
    AppointmentController appointmentController;

    @Test
    public void saveAppointmentTest() {

        when(appointmentService.saveAppointment(any())).thenReturn(prepareAppointment());
        when(responseFactory.saveResponse(any(), any())).thenReturn(res);

        ResponseEntity<?> response = appointmentController.saveAppointment(AppointmentRequest.builder()
                        .appointmentDate("2022-01-31")
                        .appointmentStatus(0)
                        .majorComplaint("headache")
                        .roomId("roomId")
                        .ticketId("ticketId")
                .build());

        assertNotNull(response);
        verify(appointmentService, times(1)).saveAppointment(any());
        verify(responseFactory, times(1)).saveResponse(any(), any());
    }

    @Test
    public void getAppointmentByIdTest() throws Exception {
        when(appointmentService.getAppointmentById(anyString())).thenReturn(prepareAppointmentResponse());
        when(responseFactory.getResponse(any())).thenReturn(res);

        ResponseEntity<?> response = appointmentController.getAppointmentById("id");

        assertNotNull(response);
        verify(appointmentService, times(1)).getAppointmentById(anyString());
        verify(responseFactory, times(1)).getResponse(any());
    }

    @Test
    public void updateAppointmentByIdTest() {
        doNothing().when(appointmentService).updateAppointmentById(anyString(), any());
        when(responseFactory.updateResponse(any())).thenReturn(res);
    
        ResponseEntity<ApiResponse<Object>> response = appointmentController.updateAppointmentById("id", new AppointmentRequest());

        assertNotNull(response);
        verify(appointmentService, times(1)).updateAppointmentById(anyString(), any());
        verify(responseFactory, times(1)).updateResponse(any());
    }

    @Test
    public void getAllAppointmentWithPageTest() {
        when(appointmentService.getAllPagedAppointment(anyInt(), anyInt())).thenReturn(pagedData);
        when(responseFactory.getResponse(any())).thenReturn(res);
    
        ResponseEntity<ApiResponse<Object>> response = appointmentController.getAllAppointment(0, 10);

        assertNotNull(response);
        verify(appointmentService, times(1)).getAllPagedAppointment(anyInt(), anyInt());
        verify(responseFactory, times(1)).getResponse(any());
    }

    @Test
    public void getAllAppointmentTest() {
        List<AppointmentResponse> list = new ArrayList<>();
        list.add(prepareAppointmentResponse());
        when(appointmentService.getAllAppointmentList()).thenReturn(list);
        when(responseFactory.getResponse(any())).thenReturn(res);
    
        ResponseEntity<ApiResponse<Object>> response = appointmentController.getAllAppointment(null, 10);

        assertNotNull(response);
        verify(appointmentService, times(1)).getAllAppointmentList();
        verify(responseFactory, times(1)).getResponse(any());
    }

    private Appointment prepareAppointment() {
        Appointment appointment = new Appointment();
        appointment.setId("id");
        appointment.setSerialNo("SI01");
        appointment.setAppointmentDate(LocalDate.now());
        appointment.setMajorComplaint("headache");
        appointment.setAppointmentStatus(0);
        appointment.setRoomId("roomId");
        appointment.setRoomName("room-01");
        appointment.setTicketId("ticketId");
        return appointment;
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
