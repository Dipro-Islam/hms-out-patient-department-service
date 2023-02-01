package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.OpdLookupDetailDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.utill.ObjectUtil;
import co.egen.somch.opd.controller.request_dto.OpdLookupDetailSearchDto;
import co.egen.somch.opd.controller.response_dto.OpdLookupDetailByLookupEnumResponse;
import co.egen.somch.opd.entity.OpdLookupDetail;
import co.egen.somch.opd.entity.QOpdLookupDetail;
import co.egen.somch.opd.repository.OpdLookupDetailRepository;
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

  public OpdLookupDetailDto save(OpdLookupDetailDto opdLookupDetailDto) {
    // todo can not save lookup detail of some lookup enum (type enum), those value will be entered using db script
    final QOpdLookupDetail qOpdLookupDetail = QOpdLookupDetail.opdLookupDetail;
    final JPAQuery<OpdLookupDetail> query = new JPAQuery<>(entityManager);
    OpdLookupDetail existingOpdLookupDetail = query.from(qOpdLookupDetail)
            .where(qOpdLookupDetail.name.equalsIgnoreCase(opdLookupDetailDto.getName()))
            .fetchFirst();

    if(ObjectUtils.isEmpty(existingOpdLookupDetail)) {
      OpdLookupDetail lookupDetail = OpdLookupDetailTransformService.mapLookupDetail(new OpdLookupDetail(), opdLookupDetailDto);
      OpdLookupDetail savedLookupDetail = lookupDetailRepository.save(lookupDetail);
      return OpdLookupDetailTransformService.mapLookupDetailDto(savedLookupDetail, new OpdLookupDetailDto());
    }else {
      throw new UserInformException(String.format("OpdLookup name already exist"));
    }
  }

  public OpdLookupDetailDto update(String id, OpdLookupDetailDto lookupDetailDto) {
    OpdLookupDetail ld = null;
    if (lookupDetailDto.getParentId() != null) {
      ld = lookupDetailRepository.findById(lookupDetailDto.getParentId()).get();
    }
    OpdLookupDetail opdLookupDetail = entityValidationService.validateLookupDetail(id);
    opdLookupDetail.setName(lookupDetailDto.getName());
    opdLookupDetail.setDescription(lookupDetailDto.getDescription());
    opdLookupDetail.setParentOpdLookupDetail(ld);
    opdLookupDetail.setSerialNo(lookupDetailDto.getSerialNo());
    opdLookupDetail.setOpdLookupEnumKey(lookupDetailDto.getOpdLookupEnumKey());
    opdLookupDetail.setOpdLookupEnumValue(lookupDetailDto.getOpdLookupEnumKey().getValue());
    return OpdLookupDetailTransformService.mapLookupDetailDto(
      lookupDetailRepository.save(opdLookupDetail), new OpdLookupDetailDto());
  }

  public void disable(String id) {
    OpdLookupDetail lookupDetail = entityValidationService.validateLookupDetail(id);
    lookupDetail.setEnabled(false);
    lookupDetailRepository.save(lookupDetail);
  }

  public OpdLookupDetailDto getLookupDetailById(String id) {
    return OpdLookupDetailTransformService.mapLookupDetailDto(
      entityValidationService.validateLookupDetail(id), new OpdLookupDetailDto());
  }

  public List<OpdLookupDetailByLookupEnumResponse<OpdLookupDetailDto>>
  getAllLookupDetailListByEnumKeyListAndSearch(OpdLookupDetailSearchDto lookupDetailSearchDto) {
    Predicate predicate = OpdLookupDetailPredicateService.lookupDetailSearchByEnumKeyListAndNameLike(lookupDetailSearchDto);
    final QOpdLookupDetail ld = QOpdLookupDetail.opdLookupDetail;
    final JPAQuery<OpdLookupDetail> query = new JPAQuery<>(entityManager);
    var lookupDetailList = query.from(ld)
      .where(predicate)
      .fetch();
    List<OpdLookupDetail> modifiedLookupDetailList = !StringUtils.isEmpty(lookupDetailSearchDto.getSearchTerm())
        ? getOpdLookupDetailListStartWithSearchParam(lookupDetailSearchDto, lookupDetailList) : lookupDetailList;
    return lookupDetailSearchDto.getLookupEnumKeyList()
      .stream()
      .map(key -> OpdLookupDetailTransformService.mapToLookupDetailByLookupEnumResponse(key, modifiedLookupDetailList))
      .collect(Collectors.toList());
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
    List<OpdLookupDetail> modifiedLookupDetailList = !StringUtils.isEmpty(lookupDetailSearchDto.getSearchTerm()) ? getOpdLookupDetailListStartWithSearchParam(lookupDetailSearchDto, resultPageList) : resultPageList;


    var resultList = modifiedLookupDetailList.stream()
      .map(l -> OpdLookupDetailTransformService.mapLookupDetailDto(l, new OpdLookupDetailDto()))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<OpdLookupDetailDto> getAllLookupDetail(OpdLookupDetailSearchDto lookupDetailSearchDto) {
    Predicate predicate = OpdLookupDetailPredicateService.lookupDetailSearch(lookupDetailSearchDto);
    Sort sort = getSort(lookupDetailSearchDto, LookupDetailSortKey.sortKeyMap);
    final QOpdLookupDetail qOpdLookupDetail = QOpdLookupDetail.opdLookupDetail;
    final JPAQuery<OpdLookupDetail> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(OpdLookupDetail.class));

    List<OpdLookupDetail> resultPageList = querydsl.applySorting(sort, query).from(qOpdLookupDetail)
        .where(predicate)
        .fetch();

    List<OpdLookupDetail> modifiedLookupDetailList = !StringUtils.isEmpty(lookupDetailSearchDto.getSearchTerm()) ? getOpdLookupDetailListStartWithSearchParam(lookupDetailSearchDto, resultPageList) : resultPageList;

    List<OpdLookupDetailDto> lookupDetailDtoList = modifiedLookupDetailList.stream()
      .map(l -> OpdLookupDetailTransformService.mapLookupDetailDto(l, new OpdLookupDetailDto()))
      .collect(Collectors.toList());
    return new PageImpl<>(lookupDetailDtoList);
  }

  //todo remove
  private List<OpdLookupDetail> getOpdLookupDetailListStartWithSearchParam(OpdLookupDetailSearchDto lookupDetailSearchDto, List<OpdLookupDetail> lookupDetailList) {
    var startsWithStream = lookupDetailList.stream().filter(lookupDetail -> lookupDetail.getName().startsWith(lookupDetailSearchDto.getSearchTerm()));
    var notStartsWithStream = lookupDetailList.stream().filter(lookupDetail -> !lookupDetail.getName().startsWith(lookupDetailSearchDto.getSearchTerm()));
    return Stream.concat(startsWithStream, notStartsWithStream).collect(Collectors.toList());
  }
}
