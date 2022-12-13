package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.opd_service.PrescriptionAdviceDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PrescriptionAdviceSearchDto;
import co.egen.somch.opd.service.PrescriptionAdviceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
@RequestMapping(path = "/prescription-file-upload")
@RequiredArgsConstructor
@Slf4j
public class PrescriptionFileUploadController {
  private final ApiResponseEntityFactory responseFactory;



}
