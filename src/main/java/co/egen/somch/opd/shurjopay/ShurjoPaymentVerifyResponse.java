package co.egen.somch.opd.shurjopay;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ShurjoPaymentVerifyResponse {

  private Long id;

  @JsonProperty("client_ip")
  protected String clientIp;

  protected String currency;
  protected String message;
  protected String name;

  @JsonProperty("customer_name")
  protected String customerName;
  @JsonProperty("customer_address")
  protected String customerAddress;
  @JsonProperty("customer_phone")
  protected String customerPhone;
  @JsonProperty("customer_city")
  protected String customerCity;
  @JsonProperty("customer_email")
  protected String customerEmail;
  @JsonProperty("shipping_address")
  protected String shippingAddress;
  @JsonProperty("shipping_city")
  protected String shippingCity;
  @JsonProperty("shipping_country")
  protected String shippingCountry;
  @JsonProperty("received_person_name")
  protected String shippingReceiverName;
  @JsonProperty("shipping_phone_number")
  protected String shippingPhone;


  @JsonProperty("order_id")
  private String spTxnId;

  @JsonProperty("customer_order_id")
  private String customerOrderId;

  private Double amount;

  @JsonProperty("payable_amount")
  private Double payableAmount;

  @JsonProperty("recived_amount")
  private Double receivedAmount;

  @JsonProperty("discount_amount")
  private Double discountAmount;
  @JsonProperty("disc_percent")
  private Double discpercent;
  @JsonProperty("usd_amt")
  private Double usdAmt;
  @JsonProperty("usd_rate")
  private Double usdRate;
  @JsonProperty("received_amount")
  private Double receivedAmt;
  @JsonProperty("card_holder_name")
  private String cardHolder;
  @JsonProperty("card_number")
  private String cardNumber;
  @JsonProperty("phone_no")
  private String phoneNo;
  @JsonProperty("bank_trx_id")
  private String bankTxnId;
  @JsonProperty("invoice_no")
  private String invoiceNo;
  @JsonProperty("bank_status")
  private String bankStatus;
  @JsonProperty("sp_code")
  private String spStatusCode;
  @JsonAlias({"sp_massage", "sp_message"})
  private String spStatusMsg;
  @JsonProperty("transaction_status")
  private String txnStatus;
  @JsonProperty("method")
  private String paymentMethod;
  @JsonProperty("date_time")
  private String txnTime;
  private String value1;
  private String value2;
  private String value3;
  private String value4;
}
