package co.egen.somch.opd.proxy.billing_service;

import co.egen.somch.common.dto.billing_service.InvoiceDto;
import co.egen.somch.common.feign.FeignProxyConfig;
import co.egen.somch.common.feign.OpdMicroServiceUsingFeignApi;
import co.egen.somch.common.model.ApiResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "billing-service",
  configuration = FeignProxyConfig.class)
public interface BillingAPI {

  @PostMapping(OpdMicroServiceUsingFeignApi.PharmacyAPISaveTicketInvoice)
  ResponseEntity<ApiResponse<InvoiceDto>> saveTicketInvoice(@RequestBody InvoiceDto invoiceDto);

}
