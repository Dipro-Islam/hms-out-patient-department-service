package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.DoctorQueueDisplayDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.utill.TransformUtil;
import co.egen.somch.opd.controller.request_dto.DoctorQueueDisplaySearchDto;
import co.egen.somch.opd.entity.DoctorQueueDisplay;
import co.egen.somch.opd.entity.QDoctorQueueDisplay;
import co.egen.somch.opd.repository.DoctorQueueDisplayRepository;
import co.egen.somch.opd.service.predicate.DoctorQueueDisplayPredicate;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DoctorQueueDisplayService {
  private final DoctorQueueDisplayRepository doctorQueueDisplayRepository;
  private final EntityManager entityManager;

  @Transactional
  public DoctorQueueDisplayDto save(DoctorQueueDisplayDto doctorQueueDisplayDto) {
    return TransformUtil.copyProp(doctorQueueDisplayRepository.save(
      TransformUtil.copyProp(doctorQueueDisplayDto, DoctorQueueDisplay.class)), DoctorQueueDisplayDto.class);
  }

  public DoctorQueueDisplayDto update(DoctorQueueDisplayDto doctorQueueDisplayDto) {
    DoctorQueueDisplay doctorQueueDisplay = doctorQueueDisplayRepository
      .findById(doctorQueueDisplayDto.getId()).orElseThrow(() ->
        new UserInformException("Doctor Queue Display not found"));
    doctorQueueDisplayDto.setId(doctorQueueDisplay.getId());
    return TransformUtil.copyProp(doctorQueueDisplayRepository.save(
      TransformUtil.copyProp(doctorQueueDisplayDto, DoctorQueueDisplay.class)), DoctorQueueDisplayDto.class);
  }

  public List<DoctorQueueDisplayDto> search(DoctorQueueDisplaySearchDto searchDto) {
    final QDoctorQueueDisplay qDoctorQueueDisplay = QDoctorQueueDisplay.doctorQueueDisplay;
    final JPAQuery<DoctorQueueDisplay> query = new JPAQuery<>(entityManager);
    Predicate predicate = DoctorQueueDisplayPredicate.makePredicate(searchDto);
    var doctorQueueDisplayList = query.from(qDoctorQueueDisplay)
      .where(predicate)
      .orderBy(qDoctorQueueDisplay.createdDate.desc())
      .fetch();
    return doctorQueueDisplayList.parallelStream().map(e -> TransformUtil.copyProp(e, DoctorQueueDisplayDto.class))
      .collect(Collectors.toList());
  }

  public DoctorQueueDisplayDto searchByDoctorComputerIp(DoctorQueueDisplaySearchDto searchDto) {
    final QDoctorQueueDisplay qDoctorQueueDisplay = QDoctorQueueDisplay.doctorQueueDisplay;
    final JPAQuery<DoctorQueueDisplay> query = new JPAQuery<>(entityManager);
    Predicate predicate = DoctorQueueDisplayPredicate.makePredicate(searchDto);
    var doctorQueueDisplay = query.from(qDoctorQueueDisplay)
      .where(predicate)
      .orderBy(qDoctorQueueDisplay.createdDate.desc())
      .fetchFirst();
    return TransformUtil.copyProp(doctorQueueDisplay, DoctorQueueDisplayDto.class);
  }


}
