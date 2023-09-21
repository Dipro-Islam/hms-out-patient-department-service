package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.IpdReferredInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface IpdReferredInfoRepository extends JpaRepository<IpdReferredInfo, String>, QuerydslPredicateExecutor<IpdReferredInfo> {
}
