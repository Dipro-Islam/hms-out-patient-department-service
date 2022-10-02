package co.egen.somch.opd.controller;


import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.service.ReferredPatientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/referred-patient", produces = {"application/json"})
@RequiredArgsConstructor
@Slf4j
public class ReferredPatientController {
  private final ApiResponseEntityFactory responseFactory;
  private final ReferredPatientService referredPatientService;



}
