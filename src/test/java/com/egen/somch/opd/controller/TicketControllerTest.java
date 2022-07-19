//package com.egen.somch.opd.controller;
//
//import co.egen.somch.common.model.ApiResponse;
//import co.egen.somch.common.model.ApiResponseEntityFactory;
//import co.egen.somch.opd.controller.TicketController;
//import co.egen.somch.opd.controller.response_dto.TicketResponse;
//import co.egen.somch.opd.controller.request_dto.TicketSearchDto;
//import co.egen.somch.common.dto.opd_service.TicketDto;
//import co.egen.somch.opd.service.TicketService;
//import org.junit.Test;
//import org.junit.runner.RunWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.MockitoJUnitRunner;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageImpl;
//import org.springframework.http.ResponseEntity;
//
//import java.util.ArrayList;
//import java.util.List;
//
//import static org.junit.Assert.assertNotNull;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.*;
//
//@RunWith(MockitoJUnitRunner.class)
//public class TicketControllerTest {
//    @Mock
//    ApiResponseEntityFactory responseFactory;
//    @Mock
//    TicketService ticketService;
//    @Mock
//    private ResponseEntity<ApiResponse<Object>> res;
//    @Mock
//    private PageImpl pagedData;
//    @InjectMocks
//    TicketController ticketController;
//
//    @Test
//    public void saveTicketTest() {
//
//        when(ticketService.saveTicket(any())).thenReturn(prepareTicketResponse());
//        when(responseFactory.saveResponse(any(), any())).thenReturn(res);
//
//        ResponseEntity<ApiResponse<TicketResponse>> response = ticketController.save(TicketDto.builder()
//                .patientRegId("patientRegId")
//                .price(10.0)
//                .build());
//
//        assertNotNull(response);
//        verify(ticketService, times(1)).saveTicket(any());
//        verify(responseFactory, times(1)).saveResponse(any(), any());
//    }
//
//    @Test
//    public void getTicketByIdTest() throws Exception {
//        when(ticketService.getTicketById(anyString())).thenReturn(prepareTicketResponse());
//        when(responseFactory.getResponse(any())).thenReturn(res);
//
//        ResponseEntity<ApiResponse<TicketResponse>> response = ticketController.getById("id");
//
//        assertNotNull(response);
//        verify(ticketService, times(1)).getTicketById(anyString());
//        verify(responseFactory, times(1)).getResponse(any());
//    }
//
//    @Test
//    public void updateTicketByIdTest() {
//        when(ticketService.updateTicketById(anyString(), any())).thenReturn(prepareTicketResponse());
//        when(responseFactory.updateResponse(anyString(), any())).thenReturn(res);
//
//        ResponseEntity<ApiResponse<TicketResponse>> response = ticketController.update("id", new TicketDto());
//
//        assertNotNull(response);
//        verify(ticketService, times(1)).updateTicketById(anyString(), any());
//        verify(responseFactory, times(1)).updateResponse(anyString(), any());
//    }
//
////    @Test
////    public void getAllTicketWithPageTest() {
////        when(ticketService.searchTicketPage(any())).thenReturn(pagedData);
////        when(responseFactory.getResponse(any())).thenReturn(res);
////
////        ResponseEntity<ApiResponse<Page<TicketResponse>>> response = ticketController.searchTicket(TicketSearchDto
////                .builder().page(0).size(10).build());
////
////        assertNotNull(response);
////        verify(ticketService, times(1)).searchTicketPage(any());
////        verify(responseFactory, times(1)).getResponse(any());
////    }
//
///*    @Test
//    public void getAllTicketTest() {
//        List<TicketResponse> list = new ArrayList<>();
//        list.add(prepareTicketResponse());
//        Page<TicketResponse> pagedRes = new PageImpl<>(list);
//        when(ticketService.getAllTicketList()).thenReturn(pagedRes);
//        when(responseFactory.getResponse(any())).thenReturn(res);
//
//        ResponseEntity<ApiResponse<Page<TicketResponse>>> response = ticketController.searchTicket(TicketSearchDto
//                .builder().page(null).size(10).build());
//
//        assertNotNull(response);
//        verify(ticketService, times(1)).getAllTicketList();
//        verify(responseFactory, times(1)).getResponse(any());
//    }*/
//
//    private TicketResponse prepareTicketResponse() {
//        return TicketResponse.builder()
//                .id("id")
//                .genderName("male")
//                .presentAddress("dhaka")
//                .presentAddressUpazila("upzila")
//                .presentAddressDistrict("dhaka")
//                .phoneNumber("+088 10101010101")
//                .patientRegId("patientRegId")
//                .patientName("patientName")
//                .price(10.0)
//                .build();
//    }
//
//}
