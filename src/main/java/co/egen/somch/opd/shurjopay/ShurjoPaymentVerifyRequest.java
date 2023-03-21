package co.egen.somch.opd.shurjopay;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ShurjoPaymentVerifyRequest {

  @JsonProperty("order_id")
  private String order_id;
}
