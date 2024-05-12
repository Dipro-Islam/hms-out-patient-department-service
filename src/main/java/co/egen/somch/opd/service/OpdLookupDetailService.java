package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.OpdLookupDetailDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.utill.ObjectUtil;
import co.egen.somch.opd.controller.request_dto.OpdLookupDetailSearchDto;
import co.egen.somch.opd.controller.response_dto.OpdLookupDetailByLookupEnumResponse;
import co.egen.somch.opd.entity.OpdLookupDetail;
import co.egen.somch.opd.entity.QOpdLookupDetail;
import co.egen.somch.opd.repository.OpdLookupDetailRepository;
import co.egen.somch.opd.service.cache.LookupDetailCacheService;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.enums.LookupDetailSortKey;
import co.egen.somch.opd.service.predicate.OpdLookupDetailPredicateService;
import co.egen.somch.opd.service.transform.OpdLookupDetailTransformService;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.common.utill.PageSortUtil.getSort;

@Service
@AllArgsConstructor
public class OpdLookupDetailService {

  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final OpdLookupDetailRepository lookupDetailRepository;
  private final LookupDetailCacheService lookupDetailCacheService;

  @org.springframework.transaction.annotation.Transactional
  public OpdLookupDetailDto save(OpdLookupDetailDto opdLookupDetailDto) {
    final QOpdLookupDetail qOpdLookupDetail = QOpdLookupDetail.opdLookupDetail;
    final JPAQuery<OpdLookupDetail> query = new JPAQuery<>(entityManager);
    OpdLookupDetail opdLookupDetailFromDb = query.from(qOpdLookupDetail)
      .where(
        qOpdLookupDetail.name.equalsIgnoreCase(opdLookupDetailDto.getName())
          .and(qOpdLookupDetail.opdLookupEnumKey.eq(opdLookupDetailDto.getOpdLookupEnumKey()))
      )
      .fetchFirst();
    if (ObjectUtils.isEmpty(opdLookupDetailFromDb)) {
      OpdLookupDetail opdLookupDetail = OpdLookupDetailTransformService.toOpdLookupDetail(opdLookupDetailDto);
      OpdLookupDetail opdLookupDetailSaved = lookupDetailRepository.save(opdLookupDetail);
      return OpdLookupDetailTransformService.toOpdLookupDetailDto(opdLookupDetailSaved);
    } else {
      throw new UserInformException(String.format("OpdLookupDetail name already exist"));
    }
  }

  @org.springframework.transaction.annotation.Transactional
  public OpdLookupDetailDto update(String id, OpdLookupDetailDto opdLookupDetailDto) {
    final QOpdLookupDetail qOpdLookupDetail = QOpdLookupDetail.opdLookupDetail;
    final JPAQuery<OpdLookupDetail> query3 = new JPAQuery<>(entityManager);
    OpdLookupDetail opdLookupDetailFromDb3 = query3.from(qOpdLookupDetail)
      .where(
        qOpdLookupDetail.name.equalsIgnoreCase(opdLookupDetailDto.getName())
          .and(qOpdLookupDetail.opdLookupEnumKey.eq(opdLookupDetailDto.getOpdLookupEnumKey()))
          .and(qOpdLookupDetail.id.ne(opdLookupDetailDto.getId()))
      )
      .fetchFirst();
    if( Objects.nonNull(opdLookupDetailFromDb3)){
      throw new UserInformException(String.format("OpdLookupDetail name already exist"));
    }
    OpdLookupDetail ld = null;
    if (opdLookupDetailDto.getParentId() != null) {
      ld = lookupDetailRepository.findById(opdLookupDetailDto.getParentId()).get();
    }
    OpdLookupDetail opdLookupDetail = entityValidationService.validateLookupDetail(id);
    opdLookupDetail.setName(opdLookupDetailDto.getName());
    opdLookupDetail.setDescription(opdLookupDetailDto.getDescription());
    opdLookupDetail.setParentOpdLookupDetail(ld);
    opdLookupDetail.setSerialNo(opdLookupDetailDto.getSerialNo());
    opdLookupDetail.setOpdLookupEnumKey(opdLookupDetailDto.getOpdLookupEnumKey());
    opdLookupDetail.setOpdLookupEnumValue(opdLookupDetailDto.getOpdLookupEnumKey().getValue());
    opdLookupDetail.setEnabled(opdLookupDetailDto.getEnabled());
    return OpdLookupDetailTransformService.toOpdLookupDetailDto(
      lookupDetailRepository.save(opdLookupDetail));
  }

  @org.springframework.transaction.annotation.Transactional
  public void disable(String id) {
    OpdLookupDetail lookupDetail = entityValidationService.validateLookupDetail(id);
    lookupDetail.setEnabled(false);
    lookupDetailRepository.save(lookupDetail);
  }

  public List<OpdLookupDetailByLookupEnumResponse<OpdLookupDetailDto>>
  getAllLookupDetailListByEnumKeyListAndSearch(OpdLookupDetailSearchDto lookupDetailSearchDto) {

    String hashKey = lookupDetailCacheService.createHashKey(lookupDetailSearchDto);
    if(lookupDetailCacheService.isRedisConnectionAvailable()
      && lookupDetailCacheService.isKeyExists(hashKey)
      && StringUtils.isEmpty(lookupDetailSearchDto.getName())
      && StringUtils.isEmpty(lookupDetailSearchDto.getSearchTerm())) {
      return lookupDetailCacheService.getAllLookupDetailListByEnumKeyListAndSearchGetCache(hashKey);
    }

    final QOpdLookupDetail ld = QOpdLookupDetail.opdLookupDetail;
    final JPAQuery<OpdLookupDetail> query = new JPAQuery<>(entityManager);
    var lookupDetailList = query.from(ld)
      .where(OpdLookupDetailPredicateService.lookupDetailSearchByEnumKeyListAndNameLike(lookupDetailSearchDto))
      .fetch();

    List<OpdLookupDetail> modifiedLookupDetailList = !StringUtils.isEmpty(lookupDetailSearchDto.getSearchTerm())
      ? getOpdLookupDetailListStartWithSearchParam(lookupDetailSearchDto, lookupDetailList) : lookupDetailList;

    List<OpdLookupDetailByLookupEnumResponse<OpdLookupDetailDto>> lookupDetailDtoList = lookupDetailSearchDto.getLookupEnumKeyList()
      .stream()
      .map(e -> OpdLookupDetailTransformService.mapToLookupDetailByLookupEnumResponse(e, modifiedLookupDetailList))
      .collect(Collectors.toList());

    lookupDetailCacheService.getAllLookupDetailListByEnumKeyListAndSearchSetCache(hashKey, lookupDetailDtoList);

    return lookupDetailDtoList;
  }

  public Page<OpdLookupDetailDto> searchLookupDetail(OpdLookupDetailSearchDto lookupDetailSearchDto) {
    Predicate predicate = OpdLookupDetailPredicateService.lookupDetailSearch(lookupDetailSearchDto);
    Pageable pageable = getPageable(lookupDetailSearchDto, LookupDetailSortKey.sortKeyMap);
    final QOpdLookupDetail qOpdLookupDetail = QOpdLookupDetail.opdLookupDetail;
    final JPAQuery<OpdLookupDetail> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(OpdLookupDetail.class));

    List<OpdLookupDetail> resultPageList = querydsl.applySorting(pageable.getSort(), query).from(qOpdLookupDetail)
      .where(predicate)
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .fetch();
    //List<OpdLookupDetail> modifiedLookupDetailList = getOpdLookupDetailListStartWithSearchParam(lookupDetailSearchDto, resultPageList);
    List<OpdLookupDetail> modifiedLookupDetailList = !StringUtils.isEmpty(lookupDetailSearchDto.getSearchTerm())
      ? getOpdLookupDetailListStartWithSearchParam(lookupDetailSearchDto, resultPageList) : resultPageList;
    var resultList = modifiedLookupDetailList.stream()
      .map(e -> OpdLookupDetailTransformService.toOpdLookupDetailDto(e))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<OpdLookupDetailDto> getAllLookupDetail(OpdLookupDetailSearchDto opdLookupDetailSearchDto) {
    Predicate predicate = OpdLookupDetailPredicateService.lookupDetailSearch(opdLookupDetailSearchDto);
    Sort sort = getSort(opdLookupDetailSearchDto, LookupDetailSortKey.sortKeyMap);
    final QOpdLookupDetail qOpdLookupDetail = QOpdLookupDetail.opdLookupDetail;
    final JPAQuery<OpdLookupDetail> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(OpdLookupDetail.class));
    List<OpdLookupDetail> resultPageList = querydsl.applySorting(sort, query).from(qOpdLookupDetail)
      .where(predicate)
      .fetch();
    List<OpdLookupDetail> modifiedLookupDetailList = !StringUtils.isEmpty(opdLookupDetailSearchDto.getSearchTerm())
      ? getOpdLookupDetailListStartWithSearchParam(opdLookupDetailSearchDto, resultPageList) : resultPageList;
    List<OpdLookupDetailDto> lookupDetailDtoList = modifiedLookupDetailList.stream()
      .map(e -> OpdLookupDetailTransformService.toOpdLookupDetailDto(e))
      .collect(Collectors.toList());
    return new PageImpl<>(lookupDetailDtoList);
  }

  //todo remove
  public List<OpdLookupDetail> getOpdLookupDetailListStartWithSearchParam(OpdLookupDetailSearchDto lookupDetailSearchDto, List<OpdLookupDetail> lookupDetailList) {
    var startsWithStream = lookupDetailList.stream().filter(lookupDetail -> lookupDetail.getName().startsWith(lookupDetailSearchDto.getSearchTerm()));
    var notStartsWithStream = lookupDetailList.stream().filter(lookupDetail -> !lookupDetail.getName().startsWith(lookupDetailSearchDto.getSearchTerm()));
    return Stream.concat(startsWithStream, notStartsWithStream).collect(Collectors.toList());
  }
}
