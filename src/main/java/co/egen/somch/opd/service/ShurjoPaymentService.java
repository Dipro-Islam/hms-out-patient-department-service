package co.egen.somch.opd.service;

import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.proxy.registration_service.dto.PatientInfo;
import com.shurjomukhi.Shurjopay;
import com.shurjomukhi.ShurjopayException;
import com.shurjomukhi.model.PaymentReq;
import com.shurjomukhi.model.PaymentRes;
import com.shurjomukhi.model.VerifiedPayment;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ShurjoPaymentService {


  public String paymentRequest(PatientInfo patientInfo, Ticket ticket) {

    try {

      String uid = UUID.randomUUID().toString(); // transaction or ticket id as request

      Shurjopay shurjopay = new Shurjopay();

      // Prepare payment request to initiate payment
      PaymentReq request = new PaymentReq();
      request.setPrefix("DEM");
      request.setAmount(ticket.getPrice());
      request.setCustomerOrderId(uid);
      request.setCurrency("BDT");
      request.setCustomerName(patientInfo.getPatientName());
      request.setCustomerPhone(patientInfo.getPhoneNumber());
      request.setCustomerAddress(StringUtils.isNotEmpty(patientInfo.getPermanentAddress())
          ? patientInfo.getPermanentAddress(): "No Address Found");
      request.setCustomerCity(StringUtils.isNotEmpty(patientInfo.getPermanentAddressDivision())
          ? patientInfo.getPermanentAddressDivision(): "No City Found");
      request.setCustomerPostCode("1212");
      request.setCustomerEmail(StringUtils.isNotEmpty(patientInfo.getEmail()) ? patientInfo.getEmail(): "notfoundemail@gmail.com");

      // Calls first method to initiate a payment
      PaymentRes paymentRes = shurjopay.makePayment(request);

      return paymentRes.getPaymentUrl();
    } catch (ShurjopayException e) {
      e.printStackTrace();
      throw new UserInformException(String
          .format("Cannot make payment request for Ticket [%s]", ticket.getTicketNcId()));
    }

  }

  public VerifiedPayment verifyTransaction(String transactionId) {
    try {
      Shurjopay shurjopay = new Shurjopay();

      return shurjopay.verifyPayment(transactionId);
    } catch (ShurjopayException e) {
      e.printStackTrace();
      throw new UserInformException(String
          .format("Cannot verify payment request for transaction ID [%s] !!!", transactionId));
    }
  }
}
