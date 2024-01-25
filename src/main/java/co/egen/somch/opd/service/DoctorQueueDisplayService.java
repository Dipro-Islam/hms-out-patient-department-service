package co.egen.somch.opd.service;

import co.egen.somch.common.dto.clinical_service.AdmissionRequestDto;
import co.egen.somch.common.dto.opd_service.DoctorQueueDisplayDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.utill.TransformUtil;
import co.egen.somch.opd.controller.request_dto.DoctorQueueDisplaySearchDto;
import co.egen.somch.opd.controller.response_dto.DoctorQueueDisplayResponseDto;
import co.egen.somch.opd.controller.response_dto.MessageDto;
import co.egen.somch.opd.controller.response_dto.TokenDto;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.DoctorQueueDisplay;
import co.egen.somch.opd.entity.QDoctorQueueDisplay;
import co.egen.somch.opd.repository.DoctorQueueDisplayRepository;
import co.egen.somch.opd.service.predicate.DoctorQueueDisplayPredicate;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.transaction.Transactional;
import java.util.List;
import java.util.Objects;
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

  public DoctorQueueDisplayDto updateFromPrescription(Appointment appointment) {
    final QDoctorQueueDisplay qDoctorQueueDisplay = QDoctorQueueDisplay.doctorQueueDisplay;
    final JPAQuery<DoctorQueueDisplay> query = new JPAQuery<>(entityManager);
    DoctorQueueDisplay doctorQueueDisplay = query.from(qDoctorQueueDisplay)
      .where(qDoctorQueueDisplay.doctorId.eq(appointment.getPrescribingById()))
      .orderBy(qDoctorQueueDisplay.createdDate.desc())
      .fetchFirst();
    if (!Objects.nonNull(doctorQueueDisplay)) {
      return new DoctorQueueDisplayDto();
    }
    doctorQueueDisplay.setPatientId(appointment.getPatientId());
    doctorQueueDisplay.setPatientName(appointment.getPatientName());
    doctorQueueDisplay.setCurrentSerialId(String.valueOf(appointment.getSerialNo()));
    doctorQueueDisplay.setNextSerialId(String.valueOf(appointment.getSerialNo() + 1));

    return TransformUtil.copyProp(doctorQueueDisplayRepository.save(doctorQueueDisplay), DoctorQueueDisplayDto.class);
  }

  public DoctorQueueDisplayDto update(DoctorQueueDisplayDto doctorQueueDisplayDto) {
    DoctorQueueDisplay doctorQueueDisplay = doctorQueueDisplayRepository
      .findById(doctorQueueDisplayDto.getId()).orElseThrow(() ->
        new UserInformException("Doctor Queue Display not found"));
    doctorQueueDisplayDto.setId(doctorQueueDisplay.getId());
    return TransformUtil.copyProp(doctorQueueDisplayRepository.save(
      TransformUtil.copyProp(doctorQueueDisplayDto, DoctorQueueDisplay.class)), DoctorQueueDisplayDto.class);
  }

  public Page<DoctorQueueDisplayDto> search(DoctorQueueDisplaySearchDto doctorQueueDisplaySearchDto) {
    final QDoctorQueueDisplay qDoctorQueueDisplay = QDoctorQueueDisplay.doctorQueueDisplay;
    final JPAQuery<DoctorQueueDisplay> query = new JPAQuery<>(entityManager);
    Pageable pageable = PageRequest.of(doctorQueueDisplaySearchDto.getPage(), doctorQueueDisplaySearchDto.getSize());
    Predicate predicate = DoctorQueueDisplayPredicate.makePredicate(doctorQueueDisplaySearchDto);
    var doctorQueueDisplayJPAQuery = query.from(qDoctorQueueDisplay)
      .where(predicate)
      .orderBy(qDoctorQueueDisplay.createdDate.desc());

    return new PageImpl<>(TransformUtil.copyList(doctorQueueDisplayJPAQuery.fetch(), DoctorQueueDisplayDto.class),
      pageable, doctorQueueDisplayJPAQuery.fetchCount());
  }

  public DoctorQueueDisplayResponseDto searchByDoctorComputerIp(DoctorQueueDisplaySearchDto doctorQueueDisplaySearchDto) {
    final QDoctorQueueDisplay qDoctorQueueDisplay = QDoctorQueueDisplay.doctorQueueDisplay;
    final JPAQuery<DoctorQueueDisplay> query = new JPAQuery<>(entityManager);
    var doctorQueueDisplay = query.from(qDoctorQueueDisplay)
      .where(qDoctorQueueDisplay.doctorComputerIp.eq(doctorQueueDisplaySearchDto.getDevice_ip()))
      .fetchFirst();

    var doctorQueueDisplayResponseDto = new DoctorQueueDisplayResponseDto();
    if (ObjectUtils.isNotEmpty(doctorQueueDisplay)) {
      var token = new TokenDto();
      token.setToken_part_1("S"+doctorQueueDisplay.getCurrentSerialId());
      token.setPart_1_color("RED");
      token.setPart_1_border_color("GREEN");
      token.setPart_1_border_shape("SQUARE");
      token.setToken_part_2(doctorQueueDisplay.getRoomName());
      token.setPart_2_color("GREEN");
      token.setPart_2_border_color("RED");
      token.setPart_2_border_shape("ROUND");
      token.setRecalled_current_serial_no(ObjectUtils.defaultIfNull(doctorQueueDisplay.getRecalledCurrentSerialId(),false));
      doctorQueueDisplayResponseDto.setToken(token);
    } else {
      var message = new MessageDto();
      message.setMessage("Device IP is not Registered");
      message.setMessage_color("RED");
      message.setBorder_color("GREEN");
      message.setBorder_shape("ROUND");
      doctorQueueDisplayResponseDto.setMessage(message);
    }

    if(ObjectUtils.defaultIfNull(doctorQueueDisplay.getRecalledCurrentSerialId(),false)){
      doctorQueueDisplay.setRecalledCurrentSerialId(false);
      doctorQueueDisplayRepository.save(doctorQueueDisplay);
    }

    return doctorQueueDisplayResponseDto;
  }


}
