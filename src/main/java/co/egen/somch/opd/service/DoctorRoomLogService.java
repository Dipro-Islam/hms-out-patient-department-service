package co.egen.somch.opd.service;

import co.egen.somch.opd.service.common.EntityValidationService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;

@Service

@AllArgsConstructor
public class DoctorRoomLogService {

  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;


}
