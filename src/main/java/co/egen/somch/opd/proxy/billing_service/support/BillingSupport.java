package co.egen.somch.opd.proxy.billing_service.support;


import co.egen.somch.common.dto.billing_service.FeeSetupDto;
import co.egen.somch.common.dto.billing_service.InvoiceDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.opd.proxy.billing_service.BillingAPI;
import co.egen.somch.opd.proxy.billing_service.dto.FeeSetupSearchDto;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class BillingSupport {
  private final BillingAPI billingAPI;

  public BillingSupport(BillingAPI billingAPI) {
    this.billingAPI = billingAPI;
  }

  public InvoiceDto saveTicketInvoice(InvoiceDto invoiceDto) {
    ApiResponse<InvoiceDto> apiRes = billingAPI.saveTicketInvoice(invoiceDto).getBody();
    return Optional.of(apiRes.getData()).orElseThrow(() -> new UserInformException("ticket Bill save failed in billing service."));
  }

  public List<FeeSetupDto> getFeeAmount(FeeSetupSearchDto feeSetupSearchDto) {
    ApiResponse<Page<FeeSetupDto>> response = billingAPI.getFeeAmount(feeSetupSearchDto).getBody();
    assert response != null;
    return response.getData().getContent();
  }
}
