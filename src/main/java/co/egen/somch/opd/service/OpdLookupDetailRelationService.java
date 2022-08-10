package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.OpdLookupDetailRelationDto;
import co.egen.somch.opd.controller.request_dto.OpdLookupDetailRelationSearchDto;
import co.egen.somch.opd.entity.OpdLookupDetail;
import co.egen.somch.opd.entity.OpdLookupDetailRelation;
import co.egen.somch.opd.entity.QOpdLookupDetail;
import co.egen.somch.opd.entity.QOpdLookupDetailRelation;
import co.egen.somch.opd.repository.OpdLookupDetailRelationRepository;
import co.egen.somch.opd.repository.OpdLookupDetailRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.enums.LookupDetailRelationSortKey;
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
import java.util.Optional;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.opd.service.predicate.OpdLookupDetailRelationPredicateService.getLookupDetailRelationPredicate;
import static co.egen.somch.opd.service.transform.OpdLookupDetailRelationTransform.mapLookupDetailRelationDto;

@Service
@AllArgsConstructor
public class OpdLookupDetailRelationService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final OpdLookupDetailRelationRepository opdLookupDetailRelationRepository;
  private final OpdLookupDetailRepository opdLookupDetailRepository;

  @Transactional
  public OpdLookupDetailRelationDto save(OpdLookupDetailRelationDto opdLookupDetailRelationDto) {
    OpdLookupDetailRelation opdLookupDetailRelation = OpdLookupDetailRelation.builder()
//            .opdLookupDetailOneId(opdLookupDetailRelationDto.getOpdLookupDetailOneId())
//            .opdLookupDetailManyId(opdLookupDetailRelationDto.getOpdLookupDetailManyId())
            .build();
//    opdLookupDetailRepository.findById(opdLookupDetailRelationDto.getOpdLookupDetailOneId())
//            .ifPresent(opdLookupDetail -> opdLookupDetailRelation.setOpdLookupDetailOne(opdLookupDetail));
//    opdLookupDetailRepository.findById(opdLookupDetailRelationDto.getOpdLookupDetailManyId())
//            .ifPresent(opdLookupDetail -> opdLookupDetailRelation.setOpdLookupDetailMany(opdLookupDetail));
    OpdLookupDetailRelation savedOpdLookupDetailRelation = opdLookupDetailRelationRepository.save(opdLookupDetailRelation);
    return mapLookupDetailRelationDto(savedOpdLookupDetailRelation);
  }

  public OpdLookupDetailRelationDto getLookupDetailRelationById(String id) {
    entityValidationService.validateOpdLookupDetailRelation(id);

    final QOpdLookupDetailRelation oldr = QOpdLookupDetailRelation.opdLookupDetailRelation;
    final QOpdLookupDetail oldro = new QOpdLookupDetail("oldro");
    final QOpdLookupDetail oldrm = new QOpdLookupDetail("oldrm");
    final JPAQuery<OpdLookupDetailRelation> query = new JPAQuery<>(entityManager);

    var lookupDetailRelation = query.from(oldr)
//        .leftJoin(oldr.opdLookupDetailOne, oldro).fetchJoin()
//        .leftJoin(oldr.opdLookupDetailMany, oldrm).fetchJoin()
        .where(oldr.enabled.eq(true)
            .and(oldr.id.eq(id)))
        .fetchFirst();

    return mapLookupDetailRelationDto(lookupDetailRelation);
  }

  public Page<OpdLookupDetailRelationDto> searchLookupDetailRelationPage(OpdLookupDetailRelationSearchDto searchDto) {
    Predicate predicate = getLookupDetailRelationPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, LookupDetailRelationSortKey.sortKeyMap);

    final QOpdLookupDetailRelation oldr = QOpdLookupDetailRelation.opdLookupDetailRelation;
    final QOpdLookupDetail oldro = new QOpdLookupDetail("oldro");
    final QOpdLookupDetail oldrm = new QOpdLookupDetail("oldrm");
    final JPAQuery<OpdLookupDetailRelation> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(OpdLookupDetailRelation.class));
    var lookupDetailRelationList = querydsl.applySorting(pageable.getSort(), query)
        .from(oldr)
//        .leftJoin(oldr.opdLookupDetailOne, oldro).fetchJoin()
//        .leftJoin(oldr.opdLookupDetailMany, oldrm).fetchJoin()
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

    final QOpdLookupDetailRelation oldr = QOpdLookupDetailRelation.opdLookupDetailRelation;
    final QOpdLookupDetail oldro = new QOpdLookupDetail("oldro");
    final QOpdLookupDetail oldrm = new QOpdLookupDetail("oldrm");
    final JPAQuery<OpdLookupDetailRelation> query = new JPAQuery<>(entityManager);

    var lookupDetailRelationList = query.from(oldr)
//        .leftJoin(oldr.opdLookupDetailOne, oldro).fetchJoin()
//        .leftJoin(oldr.opdLookupDetailMany, oldrm).fetchJoin()
        .where(predicate)
        .fetch();

    List<OpdLookupDetailRelationDto> resultList = lookupDetailRelationList.stream()
        .map(lookupDetailRelation -> mapLookupDetailRelationDto(lookupDetailRelation))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
