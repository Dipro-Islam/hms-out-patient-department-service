package co.egen.somch.opd.shurjopay;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ShurjoPayPaymentResponse {

  @JsonProperty("checkout_url")
  private String paymentUrl;

  @JsonProperty("return_url")
  private String returnUrl;

  @JsonProperty("cancel_url")
  private String cancelUrl;

  private String amount;

  @JsonProperty("sp_order_id")
  private String spTxnId;

  @JsonProperty("intent")
  private String paymentCategory;

  private String transactionStatus;

  @JsonProperty("sp_code")
  private int spCode;

  @JsonProperty("client_ip")
  private String clientIp;

  private String currency;
  private String message;

  @JsonProperty("order_id")
  private String orderId;

  @JsonProperty("customer_order_id")
  private String customerOrderId;

  @JsonProperty("customer_name")
  private String customerName;

  @JsonProperty("customer_address")
  private String customerAddress;

  @JsonProperty("customer_phone")
  private String customerPhone;

  @JsonProperty("customer_city")
  private String customerCity;

  @JsonProperty("customer_email")
  private String customerEmail;

  @JsonProperty("shipping_address")
  private String shippingAddress;

  @JsonProperty("shipping_city")
  private String shippingCity;

  @JsonProperty("shipping_country")
  private String shippingCountry;

  @JsonProperty("received_person_name")
  private String shippingReceiverName;

  @JsonProperty("shipping_phone_number")
  private String shippingPhone;

}
