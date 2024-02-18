package co.egen.somch.opd.service.validator;

import co.egen.somch.common.dto.billing_service.FeeSetupDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.enums.billing_service.FeeType;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.proxy.billing_service.dto.FeeSetupSearchDto;
import co.egen.somch.opd.proxy.billing_service.support.BillingSupport;
import co.egen.somch.opd.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class TicketValidatorService {

  private final TicketRepository ticketRepository;
  private final BillingSupport billingSupport;

  public Ticket ifFoundByIdReturnElseThrow(String id) {
    Objects.requireNonNull(id);
    return ticketRepository.findById(id)
            .orElseThrow(() -> new UserInformException(String
                    .format("Ticket not found with id [%s] !!!", id)));
  }

  public void ifTicketNotPaidThrow(Ticket ticket) {
    Objects.requireNonNull(ticket);
    if (!ticket.getPaidFlag()) {
      throw new UserInformException(String
              .format("Ticket [%s] not paid.", ticket.getTicketNcId()));
    }
  }

  public Double validateAndReturnTicketAmount(PatientRegInfoDto patientRegInfoDto) {
    List<FeeSetupDto> feeSetupDtoList = billingSupport.getFeeAmount(FeeSetupSearchDto.builder()
            .feeTypeKeyList(List.of(FeeType.OPD_GENERAL_TICKET_FEE,
                    FeeType.OPD_PRIVILEGE_TICKET_FEE,
                    FeeType.OPD_EMERGENCY_GENERAL_TICKET_FEE,
                    FeeType.OPD_EMERGENCY_PRIVILEGE_TICKET_FEE))
            .build());
    if (Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto().getPrivilegedPatientApproved()) &&
        patientRegInfoDto.getPatientRegInfoBasicDto().getPrivilegedPatientApproved()) {
      return feeSetupDtoList.stream()
              .filter(feeSetupDto -> feeSetupDto.getFeeTypeKey().equals(FeeType.OPD_PRIVILEGE_TICKET_FEE))
              .map(FeeSetupDto::getAmount).findFirst()
              .orElseThrow(() -> new UserInformException("Ticket bill setup not found"));
    }
    return feeSetupDtoList.stream()
            .filter(feeSetupDto -> feeSetupDto.getFeeTypeKey().equals(FeeType.OPD_GENERAL_TICKET_FEE))
            .map(FeeSetupDto::getAmount).findFirst()
            .orElseThrow(() -> new UserInformException("Ticket bill setup not found"));
  }
}
