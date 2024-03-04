package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.FavoriteTherapyDto;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.opd.controller.request_dto.FavoriteTherapySearchDto;
import co.egen.somch.opd.entity.FavoriteTherapy;
import co.egen.somch.opd.entity.QFavoriteTherapy;
import co.egen.somch.opd.repository.FavoriteTherapyRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.predicate.FavoriteTherapyPredicateService;
import co.egen.somch.opd.service.transform.FavoriteTherapyTransform;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class FavoriteTherapyService {

  private final EntityManager entityManager;
  private final FavoriteTherapyRepository favoriteTherapyRepository;
  private final CurrentEmployeeProvider currentEmployeeProvider;
  private final EntityValidationService entityValidationService;

  @org.springframework.transaction.annotation.Transactional
  public FavoriteTherapyDto save(FavoriteTherapyDto favoriteTherapyDto) {
    FavoriteTherapy favoriteTherapy = FavoriteTherapyTransform.toFavoriteTherapy(favoriteTherapyDto);
    return FavoriteTherapyTransform.toFavoriteTherapyDto(favoriteTherapyRepository.save(favoriteTherapy));
  }

  @org.springframework.transaction.annotation.Transactional
  public void delete(String id) {
    FavoriteTherapy favoriteTherapy = entityValidationService.validateFavoriteTherapy(id);
    if (Objects.nonNull(favoriteTherapy)) {
      favoriteTherapy.setEnabled(false);
      this.favoriteTherapyRepository.save(favoriteTherapy);
    }
  }

  public Page<FavoriteTherapyDto> searchFavoriteTherapyPage(FavoriteTherapySearchDto favoriteTherapySearchDto) {
    Predicate predicate = FavoriteTherapyPredicateService.getFavoriteTherapyPredicate(favoriteTherapySearchDto);
    Pageable pageable = PageRequest.of(favoriteTherapySearchDto.getPage(), favoriteTherapySearchDto.getSize(),
      Sort.by("createdDate").descending());
    final QFavoriteTherapy qFavoriteTherapy = QFavoriteTherapy.favoriteTherapy;
    final JPAQuery<FavoriteTherapy> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(FavoriteTherapy.class));
    var favoriteTherapyList = querydsl.applySorting(pageable.getSort(), query)
            .from(qFavoriteTherapy)
            .where(predicate)
            .limit(pageable.getPageSize())
            .offset(pageable.getOffset())
            .fetch();
    List<FavoriteTherapyDto> resultList = favoriteTherapyList.stream()
            .map(favoriteTherapy -> FavoriteTherapyTransform.toFavoriteTherapyDto(favoriteTherapy))
            .collect(Collectors.toList());
    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

}
