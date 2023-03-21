package co.egen.somch.opd.shurjopay;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ShurjoPayAuthResponse {

  private String token;
  @JsonProperty("store_id")
  private String storeId;
  @JsonProperty("execute_url")
  private String executeUrl;
  @JsonProperty("token_type")
  private String tokenType;
  @JsonProperty("sp_code")
  private String spCode;
  @JsonProperty("message")
  private String message;
  @JsonProperty("token_create_time")
  private String tokenCreateTime;
  @JsonProperty("expires_in")
  private String expiresIn;

}
