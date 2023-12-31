package co.egen.somch.opd.proxy.billing_service.dto;

import co.egen.somch.common.dto.SearchDto;
import co.egen.somch.common.enums.billing_service.FeeType;
import lombok.*;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FeeSetupSearchDto extends SearchDto {
  @Enumerated(EnumType.STRING)
  private List<FeeType> feeTypeKeyList;
}
