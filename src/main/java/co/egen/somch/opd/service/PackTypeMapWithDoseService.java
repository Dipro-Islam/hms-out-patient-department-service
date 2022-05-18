package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.PackTypeMapWithDoseSearchDto;
import co.egen.somch.opd.dto.PackTypeMapWithDoseDto;
import co.egen.somch.opd.entity.PackTypeMapWithDose;
import co.egen.somch.opd.entity.QOpdLookupDetail;
import co.egen.somch.opd.entity.QPackTypeMapWithDose;
import co.egen.somch.opd.service.enums.PackTypeMapWithDoseSortKey;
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
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.common.Utils.getPageable;
import static co.egen.somch.opd.service.predicate.PackTypeMapWithDosePredicateService.getPackTypeMapWithDosePredicate;
import static co.egen.somch.opd.service.transform.PackTypeMapWithDoseTransform.preparePackTypeMapWithDoseDto;

@Service
@Transactional
@AllArgsConstructor
public class PackTypeMapWithDoseService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public PackTypeMapWithDoseDto getPackTypeMapWithDoseById(String id) {
    entityValidationService.validatePackTypeMapWithDose(id);

    final QPackTypeMapWithDose ptmd = QPackTypeMapWithDose.packTypeMapWithDose;
    final QOpdLookupDetail oldd = new QOpdLookupDetail("oldd");
    final QOpdLookupDetail oldp = new QOpdLookupDetail("oldp");
    final JPAQuery<PackTypeMapWithDose> query = new JPAQuery<>(entityManager);

    var packTypeMapWithDose = query.from(ptmd)
        .leftJoin(ptmd.opdLookupDetailDose, oldd)
        .leftJoin(ptmd.opdLookupDetailPackType, oldp)
        .where(ptmd.enabled.eq(true)
            .and(ptmd.id.eq(id)))
        .fetchFirst();

    return preparePackTypeMapWithDoseDto(packTypeMapWithDose, PackTypeMapWithDoseDto.builder());
  }

  public Page<PackTypeMapWithDoseDto> searchPackTypeMapWithDosePage(PackTypeMapWithDoseSearchDto searchDto) {
    Predicate predicate = getPackTypeMapWithDosePredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PackTypeMapWithDoseSortKey.sortKeyMap);

    final QPackTypeMapWithDose ptmd = QPackTypeMapWithDose.packTypeMapWithDose;
    final QOpdLookupDetail oldd = new QOpdLookupDetail("oldd");
    final QOpdLookupDetail oldp = new QOpdLookupDetail("oldp");
    final JPAQuery<PackTypeMapWithDose> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PackTypeMapWithDose.class));
    var packTypeMapWithDoseList = querydsl.applySorting(pageable.getSort(), query)
        .from(ptmd)
        .leftJoin(ptmd.opdLookupDetailDose, oldd)
        .leftJoin(ptmd.opdLookupDetailPackType, oldp)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<PackTypeMapWithDoseDto> resultList = packTypeMapWithDoseList.stream()
        .map(packTypeMapWithDose -> preparePackTypeMapWithDoseDto(packTypeMapWithDose, PackTypeMapWithDoseDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<PackTypeMapWithDoseDto> searchPackTypeMapWithDoseList(PackTypeMapWithDoseSearchDto searchDto) {
    Predicate predicate = getPackTypeMapWithDosePredicate(searchDto);

    final QPackTypeMapWithDose ptmd = QPackTypeMapWithDose.packTypeMapWithDose;
    final QOpdLookupDetail oldd = new QOpdLookupDetail("oldd");
    final QOpdLookupDetail oldp = new QOpdLookupDetail("oldp");
    final JPAQuery<PackTypeMapWithDose> query = new JPAQuery<>(entityManager);

    var packTypeMapWithDoseList = query.from(ptmd)
        .leftJoin(ptmd.opdLookupDetailDose, oldd)
        .leftJoin(ptmd.opdLookupDetailPackType, oldp)
        .where(predicate)
        .fetch();

    List<PackTypeMapWithDoseDto> resultList = packTypeMapWithDoseList.stream()
        .map(packTypeMapWithDose -> preparePackTypeMapWithDoseDto(packTypeMapWithDose, PackTypeMapWithDoseDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
