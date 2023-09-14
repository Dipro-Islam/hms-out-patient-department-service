package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.opd_service.IpdReferredInfoDto;
import co.egen.somch.common.exception.BadRequestHandler;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.IpdReferredInfoSearchDto;
import co.egen.somch.opd.service.IpdReferredInfoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/ipd-referred-info")
@RequiredArgsConstructor
@Slf4j
public class IpdReferredInfoController extends BadRequestHandler {

  private final ApiResponseEntityFactory responseFactory;
  private final IpdReferredInfoService ipdReferredInfoService;

  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<IpdReferredInfoDto>>> search(@RequestBody IpdReferredInfoSearchDto ipdReferredInfoSearchDto) {
    return responseFactory.getResponse(ipdReferredInfoService.search(ipdReferredInfoSearchDto));
  }

}
