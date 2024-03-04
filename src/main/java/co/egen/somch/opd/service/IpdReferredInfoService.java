package co.egen.somch.opd.service;
import co.egen.somch.common.dto.clinical_service.request_dto.PatientAdmissionInfoSearchDto;
import co.egen.somch.common.dto.opd_service.IpdReferredInfoDto;

import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.enums.opd_service.IpdReferredInfoStatus;
import co.egen.somch.common.utill.TransformUtil;
import co.egen.somch.opd.controller.request_dto.IpdReferredInfoSearchDto;
import co.egen.somch.opd.entity.IpdReferredInfo;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.QIpdReferredInfo;
import co.egen.somch.opd.proxy.clinical_service.support.ClinicalSupport;
import co.egen.somch.opd.repository.IpdReferredInfoRepository;
import co.egen.somch.opd.service.predicate.IpdReferredInfoPredicate;
import co.egen.somch.opd.service.transform.IpdReferredInfoTransform;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.thymeleaf.util.StringUtils;

import javax.persistence.EntityManager;
import java.util.Objects;


@Service
@RequiredArgsConstructor
public class IpdReferredInfoService {

  private final EntityManager entityManager;
  private final IpdReferredInfoRepository ipdReferredInfoRepository;
  private final ClinicalSupport clinicalSupport;

  @org.springframework.transaction.annotation.Transactional
  public IpdReferredInfoDto save(IpdReferredInfoDto ipdReferredInfoDto) {
  var patientAdmissionInfoDto =  clinicalSupport.getOneAdmissionInfoByPatient(
    new PatientAdmissionInfoSearchDto().setPatientId(ipdReferredInfoDto.getPatientId()));
    ipdReferredInfoDto.setWardId(patientAdmissionInfoDto.getWardId());
    ipdReferredInfoDto.setWardName(patientAdmissionInfoDto.getWardName());
    ipdReferredInfoDto.setBedId(patientAdmissionInfoDto.getBedId());
    ipdReferredInfoDto.setBedName(patientAdmissionInfoDto.getBedName());
    ipdReferredInfoDto.setIpdUnitId(patientAdmissionInfoDto.getIpdUnitId());
    ipdReferredInfoDto.setIpdUnitName(patientAdmissionInfoDto.getIpdUnitName());
    ipdReferredInfoDto.setIpdReferredInfoStatusKey(IpdReferredInfoStatus.PENDING);
    ipdReferredInfoDto.setIpdReferredInfoStatusValue(IpdReferredInfoStatus.PENDING.getValue());
    ipdReferredInfoDto.setAdmittedUnderDoctorId(patientAdmissionInfoDto.getAdmittedUnderDoctorId());
    ipdReferredInfoDto.setAdmittedUnderDoctorName(patientAdmissionInfoDto.getAdmittedUnderDoctorName());
    return TransformUtil.copyProp(
      ipdReferredInfoRepository.save(
        TransformUtil.copyProp(ipdReferredInfoDto, IpdReferredInfo.class)), IpdReferredInfoDto.class);
  }

  @org.springframework.transaction.annotation.Transactional
  public void update(PrescriptionDto prescriptionDto) {
    final QIpdReferredInfo qIpdReferredInfo = QIpdReferredInfo.ipdReferredInfo;
    final JPAQuery<IpdReferredInfo> query = new JPAQuery<>(entityManager);
    var ipdReferredInfoDtoFromDB = query.from(qIpdReferredInfo)
      .where(qIpdReferredInfo.prescriptionId.eq(prescriptionDto.getId()))
      .fetchFirst();
    if (Objects.isNull(ipdReferredInfoDtoFromDB) &&
      StringUtils.isEmpty(prescriptionDto.getReferredDepartmentId())
      || StringUtils.isEmpty(prescriptionDto.getReferredDoctorId())) {
      this.save(IpdReferredInfoTransform.toIpdReferredInfoDto(prescriptionDto));
    }
    if (!Objects.isNull(ipdReferredInfoDtoFromDB)) {
      if (StringUtils.isEmpty(prescriptionDto.getReferredDepartmentId())
        || StringUtils.isEmpty(prescriptionDto.getReferredDoctorId())) {
        ipdReferredInfoDtoFromDB.setReferredDepartmentId(prescriptionDto.getReferredDepartmentId());
        ipdReferredInfoDtoFromDB.setReferredDepartmentName(prescriptionDto.getReferredDepartmentName());
        ipdReferredInfoDtoFromDB.setReferredToDoctorId(prescriptionDto.getReferredDoctorId());
        ipdReferredInfoDtoFromDB.setReferredToDoctorName(prescriptionDto.getReferredDoctorName());
        ipdReferredInfoDtoFromDB.setReferredHospitalId(prescriptionDto.getReferredHospitalId());
        ipdReferredInfoDtoFromDB.setReferredHospitalName(prescriptionDto.getReferredHospitalName());
        this.save(TransformUtil.copyProp(ipdReferredInfoDtoFromDB, IpdReferredInfoDto.class));
      } else {
        ipdReferredInfoRepository.deleteById(ipdReferredInfoDtoFromDB.getId());
      }
    }
  }

  public Page<IpdReferredInfoDto> search(IpdReferredInfoSearchDto searchDto) {
    final QIpdReferredInfo qIpdReferredInfo = QIpdReferredInfo.ipdReferredInfo;
    final JPAQuery<IpdReferredInfo> query = new JPAQuery<>(entityManager);
    Predicate predicate = IpdReferredInfoPredicate.makePredicate(searchDto);
    Pageable pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize(),
      Sort.by("createdDate").descending());
    var ipdReferredInfoJPAQuery = query.from(qIpdReferredInfo)
      .where(predicate)
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset());
    return new PageImpl<>(TransformUtil.copyList(ipdReferredInfoJPAQuery.fetch(), IpdReferredInfoDto.class),
      pageable, ipdReferredInfoJPAQuery.fetchCount());
  }


}