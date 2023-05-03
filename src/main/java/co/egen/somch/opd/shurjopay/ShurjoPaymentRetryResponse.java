package co.egen.somch.opd.shurjopay;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ShurjoPaymentRetryResponse {

  private String paymentUrl;
  private String returnUrl;
  private String cancelUrl;
  private String amount;

  private String spStatusMsg;
  private String spStatusCode;
  private String txnStatus;
  private String spTxnId;
  private String customerOrderId;
}
