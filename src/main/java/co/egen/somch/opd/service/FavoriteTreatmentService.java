package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.FavoriteTreatmentDto;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.opd.controller.request_dto.FavoriteTreatmentSearchDto;
import co.egen.somch.opd.repository.FavoriteTreatmentRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
@Service
@AllArgsConstructor
public class FavoriteTreatmentService {

  private final EntityManager entityManager;
  private final FavoriteTreatmentRepository favoriteTreatmentRepository;
  private final CurrentEmployeeProvider currentEmployeeProvider;
  private final EntityValidationService entityValidationService;


  public FavoriteTreatmentDto save(FavoriteTreatmentDto favoriteTreatmentDto) {
    return null;
  }


  public FavoriteTreatmentDto delete(String id) {
    return null;
  }


  public Page<FavoriteTreatmentDto> searchPage(FavoriteTreatmentSearchDto favoriteTreatmentSearchDto) {
    return null;
  }

  public Page<FavoriteTreatmentDto> searchList(FavoriteTreatmentSearchDto favoriteTreatmentSearchDto) {
    return null;
  }
}
