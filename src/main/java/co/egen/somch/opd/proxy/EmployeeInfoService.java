package co.egen.somch.opd.proxy;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.opd.proxy.registration_service.RegistrationAPI;
import co.egen.somch.opd.proxy.registration_service.dto.EmployeeSearchDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeInfoService {

  private final RegistrationAPI registrationAPI;
  private final CurrentEmployeeProvider currentEmployeeProvider;

  public Map<String, EmployeeDto> getEmployeeDtoMap(List<String> ids) {
    List<String> idList = ids.stream().filter(itm-> Objects.nonNull(itm)).collect(Collectors.toList());
    return registrationAPI.searchEmployee(EmployeeSearchDto.builder()
            .idList(idList).build())
        .getBody().getData().getContent().stream()
        .collect(Collectors.toMap(itm -> itm.getId(), itm -> itm));
  }

  public EmployeeDto getCurrentUser() {
    var userId = currentEmployeeProvider.getCurrentEmployee().getId();
    return getEmployeeDtoMap(List.of(userId)).get(userId);
  }
}
