package co.egen.somch.opd.proxy.billing_service;

import co.egen.somch.common.dto.billing_service.InvoiceDto;
import co.egen.somch.common.dto.billing_service.request.TicketInvoiceRequestDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.service.ProxyConfiguration;
import co.egen.somch.opd.proxy.pharmacy_service.dto.MedicineDeliveryDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "billing-service",
  fallbackFactory = BillingAPIFallbackFactory.class,
  configuration = ProxyConfiguration.class)
public interface BillingAPI {

  @PostMapping("/api/v1/billing/invoice/invoice-for-ticket")
  @PreAuthorize("hasAnyRole('system-admin')")
  ResponseEntity<ApiResponse<InvoiceDto>> saveTicketInvoice(@RequestBody TicketInvoiceRequestDto ticketInvoiceRequest);

}
