package co.egen.somch.opd.proxy.billing_service;

import co.egen.somch.common.dto.billing_service.InvoiceDto;
import co.egen.somch.common.dto.billing_service.request.TicketInvoiceRequestDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;

@Component
public class BillingAPIFallbackFactory implements FallbackFactory<BillingAPI> {

  private final ApiResponseEntityFactory responseFactory;

  @Autowired
  public BillingAPIFallbackFactory(ApiResponseEntityFactory responseFactory) {
    this.responseFactory = responseFactory;
  }

  @Override
  public BillingAPI create(Throwable cause) {
    return new BillingAPI() {
      @Override
      public ResponseEntity<ApiResponse<InvoiceDto>> saveTicketInvoice(TicketInvoiceRequestDto ticketInvoiceRequest) {
        return responseFactory.errorResponse("saveTicketInvoice TicketInvoiceRequestDto of billing_service ERROR");
      }
    };
  }
}
