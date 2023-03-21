package co.egen.somch.opd.shurjopay;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ShurjoPayPaymentRequest {

  private String prefix;

  @JsonProperty("token")
  private String authToken;

  @JsonProperty("return_url")
  private String returnUrl;

  @JsonProperty("cancel_url")
  private String cancelUrl;

  @JsonProperty("store_id")
  private int storeId;
  private double amount;

  @JsonProperty("order_id")
  private String customerOrderId;

  @JsonProperty("customer_post_code")
  private String customerPostCode;

  private String currency;
  private String message;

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

  @JsonProperty("client_ip")
  private String clientIp;

}
