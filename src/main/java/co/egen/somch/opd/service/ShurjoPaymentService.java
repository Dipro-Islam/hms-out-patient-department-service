package co.egen.somch.opd.service;

import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.opd.entity.Ticket;

import co.egen.somch.opd.service.validator.TicketValidatorService;
import co.egen.somch.opd.shurjopay.*;

import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;


@Service
@RequiredArgsConstructor
public class ShurjoPaymentService {

  private final Environment env;
  private final TicketValidatorService ticketValidatorService;

  public ShurjoPayAuthResponse login() {
    try {
      String username = env.getProperty("app.shurjopay.username");
      String password = env.getProperty("app.shurjopay.password");
      String resourceUrl = env.getProperty("app.shurjopay.token-url");

      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_JSON);

      var request = new ShurjoPayAuthRequest(username, password);
      HttpEntity<ShurjoPayAuthRequest> requestEntity = new HttpEntity<>(request, headers);

      ResponseEntity<String> responseEntity = new RestTemplate().
          postForEntity(resourceUrl, requestEntity, String.class);

      return  new ObjectMapper()
          .readValue(responseEntity.getBody(),ShurjoPayAuthResponse.class);
    } catch (Exception e) {
      e.printStackTrace();
      throw new UserInformException("Payment cannot process !!!");
    }
  }


  public ShurjoPayPaymentResponse paymentRequest(PatientRegInfoDto patientRegInfoDto, Ticket ticket) {

    try {
      var authResponse = this.login();

      ShurjoPayPaymentRequest request = new ShurjoPayPaymentRequest();
      request.setPrefix("DEM");
      request.setAuthToken(authResponse.getToken());
      request.setReturnUrl(env.getProperty("app.shurjopay.return-url"));
      request.setCancelUrl(env.getProperty("app.shurjopay.cancel-url"));
      request.setStoreId(Integer.parseInt(authResponse.getStoreId()));
      request.setAmount(ticketValidatorService.validateAndReturnTicketAmount(patientRegInfoDto));
      request.setCustomerOrderId(ticket.getTicketNcId());
      request.setCurrency("BDT");
      request.setCustomerName(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientName());
      request.setCustomerPhone(patientRegInfoDto.getPatientRegInfoContactDto().getPhoneNumber());
      request.setCustomerAddress(StringUtils.isNotEmpty(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddress())
          ? patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddress(): "No Address Found");
      request.setCustomerCity(StringUtils.isNotEmpty(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressDivision())
          ? patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressDivision(): "No City Found");
      request.setCustomerPostCode("1212");
      request.setCustomerEmail(StringUtils.isNotEmpty(patientRegInfoDto.getPatientRegInfoContactDto().getEmail()) ? patientRegInfoDto.getPatientRegInfoContactDto().getEmail(): "notfoundemail@gmail.com");
      request.setClientIp("102.101.11.22");
      HttpEntity<ShurjoPayPaymentRequest> requestEntity = new HttpEntity<>(request, this.getTokenWithHeader(authResponse));
      ResponseEntity<String> responseEntity = new RestTemplate().
          postForEntity(authResponse.getExecuteUrl(), requestEntity, String.class);

      return new ObjectMapper().readValue(responseEntity.getBody(), ShurjoPayPaymentResponse.class);
    } catch (Exception e) {
      e.printStackTrace();
      throw new UserInformException(String
          .format("Cannot make payment request for Ticket [%s]", ticket.getTicketNcId()));
    }

  }

  public ShurjoPaymentVerifyResponse verifyTransaction(ShurjoPaymentVerifyRequest verifyRequest) {
    try {
      var authResponse = this.login();

      String resourceUrl = env.getProperty("app.shurjopay.verify-url");

      HttpEntity<ShurjoPaymentVerifyRequest> requestEntity = new HttpEntity<>(verifyRequest, this.getTokenWithHeader(authResponse));

      ResponseEntity<String> responseEntity = new RestTemplate().
          postForEntity(resourceUrl, requestEntity, String.class);

      System.out.println(responseEntity);

      var transactionList = new ObjectMapper().readValue(responseEntity.getBody(), ShurjoPaymentVerifyResponse[].class);

      return Arrays.stream(transactionList).findFirst().orElseThrow();
    } catch (Exception e) {
      e.printStackTrace();
      throw new UserInformException(String
          .format("Cannot verify payment request for transaction ID [%s] !!!", verifyRequest.getOrder_id()));
    }

  }

  private HttpHeaders getTokenWithHeader(ShurjoPayAuthResponse authResponse) {
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    headers.set("Authorization", String.format("Bearer %s", authResponse.getToken()));
    return headers;
  }
}
