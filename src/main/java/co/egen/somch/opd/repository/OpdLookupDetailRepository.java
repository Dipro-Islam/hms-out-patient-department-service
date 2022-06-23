package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.OpdLookupDetail;
import co.egen.somch.common.enums.opd_service.OpdLookupEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OpdLookupDetailRepository extends JpaRepository<OpdLookupDetail, String>, QuerydslPredicateExecutor<OpdLookupDetail> {

  List<OpdLookupDetail> findByEnabledTrue();

  List<OpdLookupDetail> findByLookupEnumKeyIn(List<OpdLookupEnum> lookupDetailEnumKey);

}
