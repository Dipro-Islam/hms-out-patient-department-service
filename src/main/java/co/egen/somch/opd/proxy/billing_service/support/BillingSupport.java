package co.egen.somch.opd.proxy.billing_service.support;


import co.egen.somch.common.dto.billing_service.InvoiceDto;
import co.egen.somch.common.dto.billing_service.request.TicketInvoiceRequestDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.opd.proxy.billing_service.BillingAPI;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class BillingSupport {
  private final BillingAPI billingAPI;

  public BillingSupport(BillingAPI billingAPI) {
    this.billingAPI = billingAPI;
  }

  /*public InvoiceDto saveTicketInvoice(TicketInvoiceRequestDto ticketInvoiceRequest) {
    ApiResponse<InvoiceDto> apiRes = billingAPI.saveTicketInvoice(ticketInvoiceRequest).getBody();
    return Optional.of(apiRes.getData()).orElseThrow(() -> new RuntimeException("ticket Bill save failed in billing service."));
  }*/

  public InvoiceDto saveTicketInvoice(InvoiceDto invoiceDto) {
    ApiResponse<InvoiceDto> apiRes = billingAPI.saveTicketInvoice(invoiceDto).getBody();
    return Optional.of(apiRes.getData()).orElseThrow(() -> new RuntimeException("ticket Bill save failed in billing service."));
  }

}
