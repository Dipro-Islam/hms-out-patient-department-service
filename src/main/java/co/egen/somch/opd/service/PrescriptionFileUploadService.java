package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionAllergyDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionAllergySearchDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionAllergy;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionAllergy;
import co.egen.somch.opd.repository.PrescriptionAllergyRepository;
import co.egen.somch.opd.repository.PrescriptionFileUploadRepository;
import co.egen.somch.opd.service.enums.PrescriptionAllergySortKey;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.opd.service.predicate.PrescriptionAllergyPredicateService.getPrescriptionAllergyPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionAllergyTransform.*;

@Service
@AllArgsConstructor
public class PrescriptionFileUploadService {
  private final PrescriptionFileUploadRepository prescriptionFileUploadRepository;
  private final EntityManager entityManager;


}
