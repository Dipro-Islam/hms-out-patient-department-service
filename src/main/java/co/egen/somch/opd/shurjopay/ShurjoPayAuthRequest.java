package co.egen.somch.opd.shurjopay;

import lombok.Data;

@Data
public class ShurjoPayAuthRequest {

  private String username;
  private String password;

  public ShurjoPayAuthRequest(String username, String password) {
    this.username = username;
    this.password = password;
  }

  public ShurjoPayAuthRequest() {
  }
}
