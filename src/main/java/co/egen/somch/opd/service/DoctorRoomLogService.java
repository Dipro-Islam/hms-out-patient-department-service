package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.DoctorRoomLogSearchDto;
import co.egen.somch.opd.dto.DoctorRoomLogDto;
import co.egen.somch.opd.entity.DoctorRoomLog;
import co.egen.somch.opd.entity.QDoctorRoomLog;
import co.egen.somch.opd.service.enums.DoctorRoomLogSortKey;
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
import static co.egen.somch.opd.service.predicate.DoctorRoomLogPredicateService.getDoctorRoomLogPredicate;
import static co.egen.somch.opd.service.transform.DoctorRoomLogTransform.prepareDoctorRoomLogResponse;

@Service
@Transactional
@AllArgsConstructor
public class DoctorRoomLogService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public DoctorRoomLogDto getDoctorRoomLogById(String id) {
    var doctorRoomLog = entityValidationService.validateDoctorRoomLog(id);
    return prepareDoctorRoomLogResponse(doctorRoomLog, DoctorRoomLogDto.builder());
  }

  public Page<DoctorRoomLogDto> searchDoctorRoomLogPage(DoctorRoomLogSearchDto searchDto) {
    Predicate predicate = getDoctorRoomLogPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, DoctorRoomLogSortKey.sortKeyMap);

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
        .map(doctorRoomLog -> prepareDoctorRoomLogResponse(doctorRoomLog, DoctorRoomLogDto.builder()))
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
        .map(doctorRoomLog -> prepareDoctorRoomLogResponse(doctorRoomLog, DoctorRoomLogDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
