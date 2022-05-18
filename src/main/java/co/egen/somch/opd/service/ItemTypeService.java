package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.ItemTypeSearchDto;
import co.egen.somch.opd.dto.ItemTypeDto;
import co.egen.somch.opd.entity.ItemType;
import co.egen.somch.opd.entity.QItemType;
import co.egen.somch.opd.service.enums.ItemTypeSortKey;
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
import static co.egen.somch.opd.service.predicate.ItemTypePredicateService.getItemTypePredicate;
import static co.egen.somch.opd.service.transform.ItemTypeTransform.prepareItemTypeDto;

@Service
@Transactional
@AllArgsConstructor
public class ItemTypeService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public ItemTypeDto getItemTypeById(String id) {
    entityValidationService.validateItemType(id);

    final QItemType it = QItemType.itemType;
    final QItemType itp = new QItemType("itp");
    final JPAQuery<ItemType> query = new JPAQuery<>(entityManager);

    var itemType = query.from(it)
        .leftJoin(it.parentItemType, itp)
        .where(it.enabled.eq(true)
            .and(it.id.eq(id)))
        .fetchFirst();

    return prepareItemTypeDto(itemType, ItemTypeDto.builder());
  }

  public Page<ItemTypeDto> searchItemTypePage(ItemTypeSearchDto searchDto) {
    Predicate predicate = getItemTypePredicate(searchDto);
    Pageable pageable = getPageable(searchDto, ItemTypeSortKey.sortKeyMap);

    final QItemType it = QItemType.itemType;
    final QItemType itp = new QItemType("itp");
    final JPAQuery<ItemType> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(ItemType.class));
    var itemTypeList = querydsl.applySorting(pageable.getSort(), query)
        .from(it)
        .leftJoin(it.parentItemType, itp)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<ItemTypeDto> resultList = itemTypeList.stream()
        .map(itemType -> prepareItemTypeDto(itemType, ItemTypeDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<ItemTypeDto> searchItemTypeList(ItemTypeSearchDto searchDto) {
    Predicate predicate = getItemTypePredicate(searchDto);

    final QItemType it = QItemType.itemType;
    final QItemType itp = new QItemType("itp");
    final JPAQuery<ItemType> query = new JPAQuery<>(entityManager);

    var itemTypeList = query.from(it)
        .leftJoin(it.parentItemType, itp)
        .where(predicate)
        .fetch();

    List<ItemTypeDto> resultList = itemTypeList.stream()
        .map(itemType -> prepareItemTypeDto(itemType, ItemTypeDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
