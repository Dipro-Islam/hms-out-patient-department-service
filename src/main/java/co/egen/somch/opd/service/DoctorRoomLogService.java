package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.DoctorRoomLogSearchDto;
import co.egen.somch.opd.dto.DoctorRoomLogDto;
import co.egen.somch.opd.entity.DoctorRoomLog;
import co.egen.somch.opd.entity.QDoctorRoomLog;
import co.egen.somch.opd.enums.DoctorRoomLogSortKey;
import co.egen.somch.opd.enums.SortOrder;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.predicate.DoctorRoomLogPredicateService.getDoctorRoomLogPredicate;
import static co.egen.somch.opd.service.transform.DoctorRoomLogTransform.prepareDoctorRoomLogResponse;

@Service
@Transactional
public class DoctorRoomLogService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public DoctorRoomLogService(EntityValidationService entityValidationService, EntityManager entityManager) {
    this.entityValidationService = entityValidationService;
    this.entityManager = entityManager;
  }

  public DoctorRoomLogDto getDoctorRoomLogById(String id) {
    var doctorRoomLog = entityValidationService.validateDoctorRoomLog(id);
    return prepareDoctorRoomLogResponse(doctorRoomLog, new DoctorRoomLogDto());
  }

  public Page<DoctorRoomLogDto> searchDoctorRoomLogPage(DoctorRoomLogSearchDto searchDto) {
    Predicate predicate = getDoctorRoomLogPredicate(searchDto);
    Pageable pageable = getPageable(searchDto);

    final QDoctorRoomLog drl = QDoctorRoomLog.doctorRoomLog;
    final JPAQuery<DoctorRoomLog> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(DoctorRoomLog.class));
    var doctorRoomLogList = querydsl.applySorting(pageable.getSort(), query)
        .from(drl)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<DoctorRoomLogDto> resultList = doctorRoomLogList.stream()
        .map(doctorRoomLog -> prepareDoctorRoomLogResponse(doctorRoomLog, new DoctorRoomLogDto()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<DoctorRoomLogDto> searchDoctorRoomLogList(DoctorRoomLogSearchDto searchDto) {
    Predicate predicate = getDoctorRoomLogPredicate(searchDto);

    final QDoctorRoomLog drl = QDoctorRoomLog.doctorRoomLog;
    final JPAQuery<DoctorRoomLog> query = new JPAQuery<>(entityManager);

    var doctorRoomLogList = query.from(drl)
        .where(predicate)
        .fetch();

    List<DoctorRoomLogDto> resultList = doctorRoomLogList.stream()
        .map(doctorRoomLog -> prepareDoctorRoomLogResponse(doctorRoomLog, new DoctorRoomLogDto()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  private Pageable getPageable(DoctorRoomLogSearchDto searchDto) {
    Pageable pageable;
    if (Objects.nonNull(searchDto.getSortKey())) {
      Sort sortCriteria;
      if (searchDto.getSortOrder().equals(SortOrder.DESC.getParamSortOrder())) {
        sortCriteria = Sort.by(convertToSortKey(searchDto.getSortKey())).descending();
      } else {
        sortCriteria = Sort.by(convertToSortKey(searchDto.getSortKey())).ascending();
      }
      pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize(), sortCriteria);
    } else {
      pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize());
    }
    return pageable;
  }

  private String convertToSortKey(String key) {
    return DoctorRoomLogSortKey.sortKeyMap.get(key);
  }
}
