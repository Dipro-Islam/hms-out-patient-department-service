package co.egen.somch.opd.service;

import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.controller.request_dto.TicketSearchDto;
import co.egen.somch.opd.dto.response.TotalTicketDepartmentWiseResponse;
import co.egen.somch.opd.dto.response.TotalTicketResponse;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.service.cache.TicketDashboardCacheService;
import co.egen.somch.opd.service.query.TicketQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.enums.CacheEnum.OPD_DASHBOARD_DEPARTMENT_WISE_TOTAL_TICKET;
import static co.egen.somch.opd.service.enums.CacheEnum.OPD_DASHBOARD_TOTAL_TICKET;

@Service
@RequiredArgsConstructor
public class TicketDashboardService {

  private final TicketQueryService ticketQueryService;
  private final TicketDashboardCacheService ticketDashboardCacheService;

  public TotalTicketResponse getTotalTicket(TicketSearchDto searchDto) {
    String hashKey = ticketDashboardCacheService.createHashKey(searchDto, OPD_DASHBOARD_TOTAL_TICKET);
    if(ticketDashboardCacheService.isRedisConnectionAvailable() && ticketDashboardCacheService.isKeyExists(hashKey)) {
      return ticketDashboardCacheService.getTotalTicketGetCache(hashKey);
    }

    List<Ticket> ticketList = ticketQueryService.searchList(searchDto);

    var response = TotalTicketResponse.builder()
      .startDate(searchDto.getFromDate())
      .startDateFormatted(DateUtility.formatDate(searchDto.getFromDate()))
      .endDate(searchDto.getToDate())
      .endDateFormatted(DateUtility.formatDate(searchDto.getToDate()))
      .totalTicket(ticketList.size())
      .build();
    ticketDashboardCacheService.getTotalTicketSetCache(hashKey, response);
    return response;
  }

  public List<TotalTicketDepartmentWiseResponse> getDepartmentWiseTotalTicket(TicketSearchDto searchDto) {
    String hashKey = ticketDashboardCacheService.createHashKey(searchDto, OPD_DASHBOARD_DEPARTMENT_WISE_TOTAL_TICKET);
    if(ticketDashboardCacheService.isRedisConnectionAvailable() && ticketDashboardCacheService.isKeyExists(hashKey)) {
      return ticketDashboardCacheService.getDepartmentWiseTotalTicketGetCache(hashKey);
    }

    Map<String, List<Ticket>> patientRegInfoGroupByDepartmentId = ticketQueryService.searchList(searchDto).stream()
      .collect(Collectors.groupingBy(Ticket::getDepartmentId));

    List<TotalTicketDepartmentWiseResponse> responseList = patientRegInfoGroupByDepartmentId.entrySet().stream()
      .map(itm -> TotalTicketDepartmentWiseResponse.builder()
        .startDate(searchDto.getFromDate())
        .startDateFormatted(DateUtility.formatDate(searchDto.getFromDate()))
        .endDate(searchDto.getToDate())
        .endDateFormatted(DateUtility.formatDate(searchDto.getToDate()))
        .departmentId(itm.getKey())
        .departmentName(itm.getValue().stream().findFirst().orElseThrow().getDepartmentName())
        .totalTicket(itm.getValue().size())
        .build()).sorted(Comparator.comparing(TotalTicketDepartmentWiseResponse::getDepartmentName,
        Comparator.nullsFirst(Comparator.naturalOrder())))
      .collect(Collectors.toList());
    ticketDashboardCacheService.getDepartmentWiseTotalTicketSetCache(hashKey, responseList);
    return responseList;
  }

}
