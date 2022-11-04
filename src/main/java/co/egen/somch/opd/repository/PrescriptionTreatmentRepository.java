package co.egen.somch.opd.repository;


import co.egen.somch.opd.config.persistance_config.BaseRepository;
import co.egen.somch.opd.entity.PrescriptionTreatment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionTreatmentRepository extends JpaRepository<PrescriptionTreatment, String>,
  QuerydslPredicateExecutor<PrescriptionTreatment> {
}

/*public interface PrescriptionTreatmentRepository extends BaseRepository<PrescriptionTreatment, String>,
  QuerydslPredicateExecutor<PrescriptionTreatment> {
}*/
