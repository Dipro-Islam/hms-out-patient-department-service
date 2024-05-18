package co.egen.somch.opd.security_config;


import co.egen.somch.common.dto.registration_service.ApiInfoDto;
import co.egen.somch.common.security_config.PermissionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PermissionServiceImpl implements PermissionService {

  public List<String> getAllAccessRoleList(){
    return List.of("system-admin"  );
  }

  public List<ApiInfoDto> getPermitAllUriList(){
    List<ApiInfoDto> permitAllApiInfoDtoList= List.of(
      new ApiInfoDto("get","/api/v1/opd/swagger-ui/index.html"),
      new ApiInfoDto("get","/api/v1/opd/swagger-ui/swagger-ui.css"),
      new ApiInfoDto("get","/api/v1/opd/swagger-ui/swagger-ui-bundle.js"),
      new ApiInfoDto("get","/api/v1/opd/swagger-ui/swagger-ui-standalone-preset.js"),
      new ApiInfoDto("get","/api/v1/opd/swagger-ui/index.css"),
      new ApiInfoDto("get","/api/v1/opd/swagger-ui/swagger-initializer.js"),
      new ApiInfoDto("get","/api/v1/opd/v3/api-docs/swagger-config"),
      new ApiInfoDto("get","/api/v1/opd/swagger-ui/favicon-32x32.png"),
      new ApiInfoDto("get","/api/v1/opd/v3/api-docs"),
      new ApiInfoDto("post","/api/v1/opd/test-with-out-auth"),
      new ApiInfoDto("get","/api/v1/opd/test-with-out-auth-2"),
      new ApiInfoDto("post","/api/v1/opd/queue-display"),
      new ApiInfoDto("post","/api/v1/opd/prescription/prescription-minimal-search"),
      new ApiInfoDto("get", "/api/v1/opd/actuator/prometheus")
    );

    return permitAllApiInfoDtoList;
  }

  public List<ApiInfoDto> getAuthenticateOnlyUriList(){
    return List.of();
  }


}
