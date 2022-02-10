package com.egen.somch.opd.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.AppointmentController;
import co.egen.somch.opd.controller.request_dto.AppointmentRequest;
import co.egen.somch.opd.controller.response_dto.AppointmentResponse;
import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.service.AppointmentService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.ResponseEntity;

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

        when(appointmentService.saveAppointment(any())).thenReturn(prepareAppointmentResponse());
        when(responseFactory.saveResponse(any(), any())).thenReturn(res);

        ResponseEntity<?> response = appointmentController.save(AppointmentRequest.builder()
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

        ResponseEntity<ApiResponse<AppointmentResponse>> response = appointmentController.getById("id");

        assertNotNull(response);
        verify(appointmentService, times(1)).getAppointmentById(anyString());
        verify(responseFactory, times(1)).getResponse(any());
    }

    @Test
    public void updateAppointmentByIdTest() {
        when(appointmentService.updateAppointmentById(anyString(), any())).thenReturn(prepareAppointmentResponse());
        when(responseFactory.updateResponse(anyString(),any())).thenReturn(res);

        ResponseEntity<ApiResponse<AppointmentResponse>> response = appointmentController.update("id", new AppointmentRequest());

        assertNotNull(response);
        verify(appointmentService, times(1)).updateAppointmentById(anyString(), any());
        verify(responseFactory, times(1)).updateResponse(anyString(), any());
    }

    @Test
    public void getAllAppointmentWithPageTest() {
        when(appointmentService.searchAppointment(any())).thenReturn(pagedData);
        when(responseFactory.getResponse(any())).thenReturn(res);

        ResponseEntity<ApiResponse<Page<AppointmentResponse>>> response = appointmentController.searchAppointment(
                AppointmentSearchDto.builder()
                .page(0).size(10).build());

        assertNotNull(response);
        verify(appointmentService, times(1)).searchAppointment(any());
        verify(responseFactory, times(1)).getResponse(any());
    }

    @Test
    public void getAllAppointmentTest() {
        List<AppointmentResponse> list = new ArrayList<>();
        list.add(prepareAppointmentResponse());
        Page<AppointmentResponse> pagedRes = new PageImpl<>(list);
        when(appointmentService.getAllAppointmentList()).thenReturn(pagedRes);
        when(responseFactory.getResponse(any())).thenReturn(res);

        ResponseEntity<ApiResponse<Page<AppointmentResponse>>> response = appointmentController.searchAppointment(AppointmentSearchDto.builder()
                .page(null).size(10).build());

        assertNotNull(response);
        verify(appointmentService, times(1)).getAllAppointmentList();
        verify(responseFactory, times(1)).getResponse(any());
    }

    @Test
    public void getAllByTicketIdTest() {
        List<AppointmentResponse> list = new ArrayList<>();
        list.add(prepareAppointmentResponse());
        Page<AppointmentResponse> pagedRes = new PageImpl<>(list);
        when(appointmentService.searchAppointment(any())).thenReturn(pagedRes);
        when(responseFactory.getResponse(any())).thenReturn(res);

        ResponseEntity<ApiResponse<Page<AppointmentResponse>>> response = appointmentController.searchAppointment(
                AppointmentSearchDto.builder().ticketId("ticketId").page(0).build());

        assertNotNull(response);
        verify(appointmentService, times(1)).searchAppointment(any());
        verify(responseFactory, times(1)).getResponse(any());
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
