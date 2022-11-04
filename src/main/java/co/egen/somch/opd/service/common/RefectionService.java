package co.egen.somch.opd.service.common;


import co.egen.somch.opd.entity.PrescriptionTreatment;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import java.util.List;

@Service
@AllArgsConstructor
public class RefectionService {

  private final EntityManager entitymanager;


  public void equal(Class<?> clazz) {

    CriteriaBuilder criteriaBuilder = entitymanager.getCriteriaBuilder();
    CriteriaQuery<Object> criteriaQuery = criteriaBuilder.createQuery();
    Root<PrescriptionTreatment> prescriptionTreatmentRoot = criteriaQuery.from(PrescriptionTreatment.class);

    //CriteriaQuery<AbstractEntity> cq = cb.createQuery(AbstractEntity.class);

//    CriteriaQuery<Object> select = criteriaQuery.select(from);
//    TypedQuery<Object> typedQuery = entitymanager.createQuery(select);
//    List<Object> resultlist = typedQuery.getResultList();
//
//    for(Object o:resultlist) {
//      PrescriptionTreatment e = (PrescriptionTreatment)o;
//      System.out.println("EID : " + e.getId() + " Ename : " + e.getPrescriptionId());
//    }
//
//    CriteriaQuery<Object> select1 = criteriaQuery.select(prescriptionTreatmentRoot);
//    select1.orderBy(criteriaBuilder.asc(prescriptionTreatmentRoot.get("ename")));
//    TypedQuery<Object> typedQuery1 = entitymanager.createQuery(select);
//    List<Object> resultlist1 = typedQuery1.getResultList();
//
//    for(Object o:resultlist1){
//      Object e=(clazz)o;
//      System.out.println("EID : " + e.getEid() + " Ename : " + e.getEname());
//    }
//
//    entitymanager.close( );
//    emfactory.close( );

  }



}
