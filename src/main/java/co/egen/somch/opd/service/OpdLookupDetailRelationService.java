package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.OpdLookupDetailRelationDto;
import co.egen.somch.common.dto.opd_service.OpdLookupDetailRelationTypeEnumDto;
import co.egen.somch.common.dto.opd_service.OpdLookupEnumDto;
import co.egen.somch.common.enums.opd_service.OpdLookupDetailRelationTypeEnum;
import co.egen.somch.opd.controller.request_dto.OpdLookupDetailRelationSearchDto;
import co.egen.somch.opd.entity.OpdLookupDetailRelation;
import co.egen.somch.opd.entity.QOpdLookupDetailRelation;
import co.egen.somch.opd.repository.OpdLookupDetailRelationRepository;
import co.egen.somch.opd.repository.OpdLookupDetailRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.enums.LookupDetailRelationSortKey;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.common.utill.PageSortUtil.getSort;
import static co.egen.somch.opd.service.predicate.OpdLookupDetailRelationPredicateService.getLookupDetailRelationPredicate;
import static co.egen.somch.opd.service.transform.OpdLookupDetailRelationTransform.mapLookupDetailRelationDto;

@Service
@AllArgsConstructor
public class OpdLookupDetailRelationService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final OpdLookupDetailRelationRepository opdLookupDetailRelationRepository;
  private final OpdLookupDetailRepository opdLookupDetailRepository;

  public List<OpdLookupDetailRelationTypeEnumDto> getEnumList() {
    return OpdLookupDetailRelationTypeEnum.getEnumListWithAllDetail()
      .stream()
      .map(le -> OpdLookupDetailRelationTypeEnumDto
        .builder()
        .lookupKey(le.getValue0())
        .lookupValue(le.getValue1())
        .firstModule(le.getValue2())
        .firstLookupEnum(le.getValue3())
        .secondModule(le.getValue4())
        .secondLookupEnum(le.getValue5())
        .description(le.getValue6())
        .build()
      )
      .collect(Collectors.toList());
  }

  @Transactional
  public OpdLookupDetailRelationDto save(OpdLookupDetailRelationDto opdLookupDetailRelationDto) {
    OpdLookupDetailRelation opdLookupDetailRelation = mapLookupDetailRelationDto(opdLookupDetailRelationDto);
    return mapLookupDetailRelationDto(opdLookupDetailRelationRepository.save(opdLookupDetailRelation));
  }

  @Transactional
  public OpdLookupDetailRelationDto update(String id, OpdLookupDetailRelationDto opdLookupDetailRelationDto) {
    OpdLookupDetailRelation opdLookupDetailRelation = entityValidationService.validateOpdLookupDetailRelation(id);
    BeanUtils.copyProperties(opdLookupDetailRelationDto, opdLookupDetailRelation);
    opdLookupDetailRelation.setId(id);
    opdLookupDetailRelationRepository.save(opdLookupDetailRelation);
    return mapLookupDetailRelationDto(opdLookupDetailRelation);
  }

  @Transactional
  public void disable(String id) {
    OpdLookupDetailRelation lookupDetailRelation = entityValidationService.validateOpdLookupDetailRelation(id);
    lookupDetailRelation.setEnabled(false);
    opdLookupDetailRelationRepository.save(lookupDetailRelation);
  }

  public OpdLookupDetailRelationDto getLookupDetailRelationById(String id) {
    entityValidationService.validateOpdLookupDetailRelation(id);

    final QOpdLookupDetailRelation oldr = QOpdLookupDetailRelation.opdLookupDetailRelation;
    final JPAQuery<OpdLookupDetailRelation> query = new JPAQuery<>(entityManager);

    var lookupDetailRelation = query.from(oldr)
      .where(oldr.enabled.eq(true)
        .and(oldr.id.eq(id)))
      .fetchFirst();

    return mapLookupDetailRelationDto(lookupDetailRelation);
  }

  public Page<OpdLookupDetailRelationDto> searchLookupDetailRelationPage(OpdLookupDetailRelationSearchDto searchDto) {
    Predicate predicate = getLookupDetailRelationPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, LookupDetailRelationSortKey.sortKeyMap);

    final QOpdLookupDetailRelation oldr = QOpdLookupDetailRelation.opdLookupDetailRelation;
    final JPAQuery<OpdLookupDetailRelation> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(OpdLookupDetailRelation.class));
    var lookupDetailRelationList = querydsl.applySorting(pageable.getSort(), query)
      .from(oldr)
      .where(predicate)
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .fetch();

    List<OpdLookupDetailRelationDto> resultList = lookupDetailRelationList.stream()
      .map(lookupDetailRelation -> mapLookupDetailRelationDto(lookupDetailRelation))
      .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<OpdLookupDetailRelationDto> searchLookupDetailRelationList(OpdLookupDetailRelationSearchDto searchDto) {
    Predicate predicate = getLookupDetailRelationPredicate(searchDto);
    Sort sort = getSort(searchDto, LookupDetailRelationSortKey.sortKeyMap);

    final QOpdLookupDetailRelation oldr = QOpdLookupDetailRelation.opdLookupDetailRelation;
    final JPAQuery<OpdLookupDetailRelation> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(OpdLookupDetailRelation.class));
    var lookupDetailRelationList = querydsl.applySorting(sort, query).from(oldr)
      .where(predicate)
      .fetch();

    List<OpdLookupDetailRelationDto> resultList = lookupDetailRelationList.stream()
      .map(lookupDetailRelation -> mapLookupDetailRelationDto(lookupDetailRelation))
      .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
