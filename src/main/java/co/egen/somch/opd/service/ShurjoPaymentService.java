package co.egen.somch.opd.service;

import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.opd.controller.request_dto.ShurjoPaymentVerifyDto;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.proxy.registration_service.dto.PatientInfo;
import com.shurjomukhi.Shurjopay;
import com.shurjomukhi.ShurjopayException;
import com.shurjomukhi.model.PaymentReq;
import com.shurjomukhi.model.PaymentRes;
import com.shurjomukhi.model.VerifiedPayment;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;


@Service
public class ShurjoPaymentService {


  public PaymentRes paymentRequest(PatientRegInfoDto patientRegInfoDto, Ticket ticket) {

    try {

      Shurjopay shurjopay = new Shurjopay();

      // Prepare payment request to initiate payment
      PaymentReq request = new PaymentReq();
      request.setPrefix("DEM");
      //todo: need to update
//      request.setAmount(ticket.getPrice());
      request.setAmount(2);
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


      return shurjopay.makePayment(request);
    } catch (ShurjopayException e) {
      e.printStackTrace();
      throw new UserInformException(String
          .format("Cannot make payment request for Ticket [%s]", ticket.getTicketNcId()));
    }

  }

  public VerifiedPayment verifyTransaction(ShurjoPaymentVerifyDto shurjoPaymentVerifyDto) {
    try {
      Shurjopay shurjopay = new Shurjopay();

      return shurjopay.verifyPayment(shurjoPaymentVerifyDto.getTransactionId());
    } catch (ShurjopayException e) {
      e.printStackTrace();
      throw new UserInformException(String
          .format("Cannot verify payment request for transaction ID [%s] !!!", shurjoPaymentVerifyDto.getTransactionId()));
    }
  }
}
