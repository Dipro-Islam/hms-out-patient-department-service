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
      new ApiInfoDto("post","/api/v1/opd/test2/{id}")
    );

    return permitAllApiInfoDtoList;
  }

  public List<ApiInfoDto> getAuthenticateOnlyUriList(){
    return List.of();
  }


}
