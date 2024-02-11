package co.egen.somch.opd.service.query;

import co.egen.somch.opd.controller.request_dto.TeleMedicineEntrySearchDto;
import co.egen.somch.opd.entity.QTeleMedicineEntry;
import co.egen.somch.opd.entity.QTeleMedicineEntryDetail;
import co.egen.somch.opd.entity.TeleMedicineEntryDetail;
import co.egen.somch.opd.service.predicate.TeleMedicineEntryPredicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;

@Service
@RequiredArgsConstructor
public class TeleMedicineEntryQueryService {

  private final EntityManager entityManager;

  public Page<TeleMedicineEntryDetail> searchPage(TeleMedicineEntrySearchDto searchDto) {

    Pageable pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize());

    final QTeleMedicineEntry qTeleMedicineEntry = QTeleMedicineEntry.teleMedicineEntry;
    final QTeleMedicineEntryDetail qTeleMedicineEntryDetail = QTeleMedicineEntryDetail.teleMedicineEntryDetail;

    final JPAQuery<TeleMedicineEntryDetail> teleMedicineEntryDetailJPAQuery = new JPAQuery<>(entityManager);

    var jpaQuery = teleMedicineEntryDetailJPAQuery.from(qTeleMedicineEntryDetail)
      .leftJoin(qTeleMedicineEntryDetail.teleMedicineEntry, qTeleMedicineEntry).fetchJoin()
      .where(TeleMedicineEntryPredicate.makePredicate(searchDto))
      .orderBy(qTeleMedicineEntryDetail.createdDate.desc())
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset());

    return new PageImpl<>(jpaQuery.fetch(), pageable, jpaQuery.fetchCount());
  }

}
