package com.egen.hsms.opd.repository;

import com.egen.hsms.opd.entity.Analyzer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface AnalyzerRepository extends JpaRepository<Analyzer, Long> {

    List<Analyzer> findAllByOrderByIdDesc();

}
