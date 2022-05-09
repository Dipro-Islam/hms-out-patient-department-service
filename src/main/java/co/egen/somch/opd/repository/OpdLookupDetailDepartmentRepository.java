package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.OpdLookupDetailDepartment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface OpdLookupDetailDepartmentRepository extends JpaRepository<OpdLookupDetailDepartment, String>, QuerydslPredicateExecutor<OpdLookupDetailDepartment> {
}
