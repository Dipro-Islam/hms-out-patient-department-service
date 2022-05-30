package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.FavoriteSetupSearchDto;
import co.egen.somch.opd.dto.FavoriteDto;
import co.egen.somch.opd.entity.Favorite;
import co.egen.somch.opd.entity.QFavoriteSetup;
import co.egen.somch.opd.service.enums.FavoriteSetupSortKey;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.repository.FavoriteSetupRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.common.Utils.getPageable;
import static co.egen.somch.opd.service.predicate.FavoriteSetupPredicateService.getFavoriteSetupPredicate;
import static co.egen.somch.opd.service.transform.FavoriteSetupTransform.prepareFavoriteSetup;
import static co.egen.somch.opd.service.transform.FavoriteSetupTransform.prepareFavoriteSetupDto;

@Service
@Transactional
@AllArgsConstructor
public class FavoriteSetupService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final RegistrationSupport registrationSupport;
  private final FavoriteSetupRepository favoriteSetupRepository;

  public FavoriteDto getFavoriteSetupById(String id) {
    var favoriteSetup = entityValidationService.validateFavoriteSetup(id);
    return prepareFavoriteSetupDto(favoriteSetup, FavoriteDto.builder());
  }

  public FavoriteDto saveFavoriteSetup(FavoriteDto favoriteSetupDto) {
    String departmentName = registrationSupport.getDepartmentName(favoriteSetupDto.getDepartmentId());
    favoriteSetupDto.setDepartmentName(departmentName);
    Favorite favoriteSetup = prepareFavoriteSetup(Favorite.builder(), favoriteSetupDto);
    favoriteSetup = favoriteSetupRepository.save(favoriteSetup);
    return prepareFavoriteSetupDto(favoriteSetup, FavoriteDto.builder());
  }

  public FavoriteDto updateFavoriteSetupById(String id, FavoriteDto favoriteSetupDto) {
    Favorite favoriteSetup = entityValidationService.validateFavoriteSetup(id);
    favoriteSetupDto.setDepartmentName(registrationSupport.getDepartmentName(favoriteSetupDto.getDepartmentId()));
    prepareFavoriteSetup(favoriteSetup, favoriteSetupDto);
    return prepareFavoriteSetupDto(favoriteSetupRepository.save(favoriteSetup), FavoriteDto.builder());
  }

  public void disableFavoriteSetup(String id) {
    Favorite favoriteSetup = entityValidationService.validateFavoriteSetup(id);
    if (Objects.nonNull(favoriteSetup)) {
      favoriteSetup.setEnabled(false);
      favoriteSetupRepository.save(favoriteSetup);
    }
  }

  public Page<FavoriteDto> searchFavoriteSetupPage(FavoriteSetupSearchDto searchDto) {
    Predicate predicate = getFavoriteSetupPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, FavoriteSetupSortKey.sortKeyMap);

    new Querydsl(entityManager, (new PathBuilderFactory()).create(Favorite.class));
    var favoriteSetupList = favoriteSetupRepository.findAll(predicate, pageable);

    List<FavoriteDto> resultList = favoriteSetupList.stream()
        .map(favoriteSetup -> prepareFavoriteSetupDto(favoriteSetup, FavoriteDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, favoriteSetupRepository.count(predicate));
  }

  public Page<FavoriteDto> searchFavoriteSetupList(FavoriteSetupSearchDto searchDto) {
    Predicate predicate = getFavoriteSetupPredicate(searchDto);

    final QFavoriteSetup fs = QFavoriteSetup.favoriteSetup;
    final JPAQuery<Favorite> query = new JPAQuery<>(entityManager);

    var favoriteSetupList = query.from(fs)
        .where(predicate)
        .fetch();

    List<FavoriteDto> resultList = favoriteSetupList.stream()
        .map(favoriteSetup -> prepareFavoriteSetupDto(favoriteSetup, FavoriteDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
