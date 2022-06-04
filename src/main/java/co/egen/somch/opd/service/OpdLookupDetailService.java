package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.OpdLookupDetailSearchDto;
import co.egen.somch.opd.controller.response_dto.OpdLookupDetailByLookupEnumResponse;
import co.egen.somch.opd.dto.OpdLookupDetailDto;
import co.egen.somch.opd.entity.OpdLookupDetail;
import co.egen.somch.opd.entity.QOpdLookupDetail;
import co.egen.somch.opd.repository.OpdLookupDetailRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.predicate.OpdLookupDetailPredicateService;
import co.egen.somch.opd.service.transform.OpdLookupDetailTransformService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;


@Service
@AllArgsConstructor
public class OpdLookupDetailService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  private final OpdLookupDetailRepository lookupDetailRepository;

  public OpdLookupDetailDto save(OpdLookupDetailDto lookupDetailDto) {
    OpdLookupDetail lookupDetail = OpdLookupDetailTransformService.mapLookupDetail(new OpdLookupDetail(), lookupDetailDto);
    OpdLookupDetail savedLookupDetail = lookupDetailRepository.save(lookupDetail);
    return OpdLookupDetailTransformService.mapLookupDetailDto(savedLookupDetail, new OpdLookupDetailDto());
  }

  public OpdLookupDetailDto update(String id, OpdLookupDetailDto lookupDetailDto) {
    OpdLookupDetail ld = null;
    if (lookupDetailDto.getParentId() != null) {
      ld = lookupDetailRepository.findById(lookupDetailDto.getParentId()).get();
    }
    OpdLookupDetail lookupDetail = entityValidationService.validateLookupDetail(id);
    lookupDetail .setName(lookupDetailDto.getName());
    lookupDetail .setDescription(lookupDetailDto.getDescription());
    lookupDetail .setParentOpdLookupDetail(ld);
    lookupDetail.setSerialNo(lookupDetailDto.getSerialNo());
    lookupDetail.setLookupEnumKey(lookupDetailDto.getLookupEnumKey());
    lookupDetail.setLookupEnumValue(lookupDetailDto.getLookupEnumKey().getValue());
    return OpdLookupDetailTransformService.mapLookupDetailDto(
      lookupDetailRepository.save(lookupDetail), new OpdLookupDetailDto());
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
  getAllLookupDetailPageByEnumKeyList(OpdLookupDetailSearchDto lookupDetailSearchDto) {

    final QOpdLookupDetail ld = QOpdLookupDetail.opdLookupDetail;
    final QOpdLookupDetail ldp = new QOpdLookupDetail("ldp");
    final JPAQuery<OpdLookupDetail> query = new JPAQuery<>(entityManager);

    List<OpdLookupDetail> lookupDetailList = query.from(ld)
      .leftJoin(ld.parentOpdLookupDetail, ldp)
      .where(
        ld.enabled.eq(true)
          .and(ld.lookupEnumKey.in(lookupDetailSearchDto.getLookupEnumKeyList()))
      )
      .fetch();

    return lookupDetailSearchDto.getLookupEnumKeyList()
      .stream()
      .map(key -> OpdLookupDetailTransformService.mapToLookupDetailByLookupEnumResponse(key, lookupDetailList))
      .collect(Collectors.toList());

  }

  public Page<OpdLookupDetailDto> searchLookupDetail(OpdLookupDetailSearchDto lookupDetailSearchDto) {
    Predicate predicate = OpdLookupDetailPredicateService.lookupDetailSearch(lookupDetailSearchDto);
    Pageable pageable = PageRequest.of(lookupDetailSearchDto.getPage(), lookupDetailSearchDto.getSize(),
      Sort.by("createdDate").descending());
    var resultPageList = lookupDetailRepository.findAll(predicate, pageable);
    var resultList = resultPageList.getContent().stream()
      .map(l -> OpdLookupDetailTransformService.mapLookupDetailDto(l, new OpdLookupDetailDto()))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList, pageable, resultPageList.getTotalElements());
  }

  public Page<OpdLookupDetailDto> getAllLookupDetail(OpdLookupDetailSearchDto lookupDetailSearchDto) {
    List<OpdLookupDetailDto> lookupDetailDtoList = lookupDetailRepository.findByEnabledTrue().stream()
      .filter(o -> Objects.requireNonNullElse(o.getEnabled(), true))
      .map(l -> OpdLookupDetailTransformService.mapLookupDetailDto(l, new OpdLookupDetailDto()))
      .collect(Collectors.toList());
    return new PageImpl<>(lookupDetailDtoList);
  }

}
