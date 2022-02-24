package co.egen.somch.opd.service;

import co.egen.somch.common.service.ReportService;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.constant.AppointmentSortKey;
import co.egen.somch.opd.constant.AppointmentType;
import co.egen.somch.opd.constant.SortOrder;
import co.egen.somch.opd.constant.TicketType;
import co.egen.somch.opd.controller.request_dto.AppointmentRequest;
import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.controller.response_dto.AppointmentResponse;
import co.egen.somch.opd.controller.response_dto.RoomStatusResponse;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.QAppointment;
import co.egen.somch.opd.entity.QTicket;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.proxy.registration_service.dto.PatientInfo;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.repository.AppointmentRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.predicate.AppointmentPredicateService;
import co.egen.somch.opd.service.transform.AppointmentTransform;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.extern.slf4j.Slf4j;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.apache.commons.lang3.StringUtils;
import org.modelmapper.ModelMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ResourceUtils;

import javax.imageio.ImageIO;
import javax.persistence.EntityManager;
import java.io.File;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.DateUtility.getDateTime;
import static co.egen.somch.opd.service.predicate.AppointmentPredicateService.getAppointmentPredicate;

@Service
@Transactional
@Slf4j
public class AppointmentService {
    public static final String YYYY_MM_DD_TIME = "yyyy-MM-dd HH:mm:ss";
    public static final String DD_MM_YYYY = "dd/MM/yyyy";
    private final EntityManager entityManager;
    private final EntityValidationService entityValidationService;
    private final AppointmentRepository appointmentRepository;
    private final AppointmentTransform appointmentTransform;
    private final ReportService reportService;
    private final RegistrationSupport registrationSupport;

    public AppointmentService(EntityManager entityManager, EntityValidationService entityValidationService,
                              AppointmentRepository appointmentRepository, AppointmentTransform appointmentTransform, ReportService reportService, RegistrationSupport registrationSupport) {
        this.entityManager = entityManager;
        this.entityValidationService = entityValidationService;
        this.appointmentRepository = appointmentRepository;
        this.appointmentTransform = appointmentTransform;
        this.reportService = reportService;
        this.registrationSupport = registrationSupport;
    }

    public AppointmentResponse saveAppointment(AppointmentRequest appointmentRequest) {
        Ticket ticket = entityValidationService.validateTicket(appointmentRequest.getTicketId());
        if(ticket.getType().equals(TicketType.INVALID.getValue())){
            throw new RuntimeException("ticket is invalid");
        }
        LocalDateTime dt = getDateTime(appointmentRequest.getAppointmentDate(), YYYY_MM_DD_TIME);
        AppointmentResponse response = appointmentTransform.prepareAppointmentResponse(appointmentRequest, ticket, getSerialNo(appointmentRequest, appointmentRequest.getAppointmentDate()), AppointmentType.PENDING.getValue());
        Appointment appointment = new ModelMapper().map(response, Appointment.class);
        appointment.setAppointmentDate(dt);
        appointment = appointmentRepository.save(appointment);
        response.setId(appointment.getId());
        return response;
    }

    public AppointmentResponse getAppointmentById(String id) throws Exception {
        Appointment appointment = appointmentRepository.findById(id).orElseThrow(() -> new Exception("Appointment not found"));
        return appointmentTransform.prepareAppointmentResponse(appointment);
    }

    public AppointmentResponse updateAppointmentById(String id, AppointmentRequest appointmentRequest) {
        Appointment appointment = entityValidationService.validateAppointment(id);
        var ref = new Object() {
            Appointment updatedAppointment;
        };
        AppointmentType appointmentType = AppointmentType.parse(appointmentRequest.getAppointmentStatus());
        appointment.setDepartmentId(appointmentRequest.getDepartmentId());
        appointment.setRoomId(appointmentRequest.getRoomId());
        appointment.setTicket(entityValidationService.validateTicket(appointmentRequest.getTicketId()));
        appointment.setAppointmentDate(getDateTime(appointmentRequest.getAppointmentDate(), YYYY_MM_DD_TIME));
        appointment.setMajorComplaint(appointmentRequest.getMajorComplaint());
        appointment.setAppointmentStatus(appointmentType.getValue());
        ref.updatedAppointment = appointmentRepository.save(appointment);

        if(isAppointmentUsed(appointmentType)){
            Ticket ticket = entityValidationService.validateTicket(appointmentRequest.getTicketId());
            ticket.setType(TicketType.INVALID.getValue());
        }
        return appointmentTransform.prepareAppointmentResponse(ref.updatedAppointment);
    }

    public Page<AppointmentResponse> getAllAppointmentList() {
        List<AppointmentResponse> resultList = appointmentRepository.findAll().stream()
                .map(appointmentTransform::prepareAppointmentResponse)
                .collect(Collectors.toList());
        return new PageImpl<>(resultList);
    }

    public Page<AppointmentResponse> searchAppointment(AppointmentSearchDto searchDto){
        Predicate predicate = getAppointmentPredicate(searchDto);
        Pageable pageable = getPageable(searchDto);
        Page<Appointment> resultPageList = appointmentRepository.findAll(predicate, pageable);
        List<AppointmentResponse> resultList = resultPageList.getContent().stream()
                .map(appointmentTransform::prepareAppointmentResponse)
                .collect(Collectors.toList());
        List<AppointmentResponse> responseList = filterAppointmentResponseByPatientNameAndPhoneNumber(searchDto, resultList);
        return new PageImpl<>(responseList, pageable, responseList.size());
    }

    public Map<String, RoomStatusResponse> getAllRoomStatus(AppointmentSearchDto searchDto) {
        if(Objects.isNull(searchDto.getAppointmentEndDate())){
            searchDto.setAppointmentEndDate(searchDto.getAppointmentStartDate());
        }
        Iterable<Appointment> iterable = appointmentTransform.retrieveAppointments(searchDto);
        List<Appointment> list = appointmentTransform.convertToAppointmentList(iterable);
        return prepareRoomStatusResponseMap(iterable, list);
    }

    private String convertToSortKey(String key) {
        return AppointmentSortKey.sortKeyMap.get(key);
    }

    private Map<String, RoomStatusResponse> prepareRoomStatusResponseMap(Iterable<Appointment> iterable, List<Appointment> list) {
        Map<String, RoomStatusResponse> responseMap = new HashMap<>();
        for (Appointment firstAppointment: list) {
            Iterator<Appointment> secondAppointmentList = iterable.iterator();
            int countOfWaiting = 0;
            int countOfPrescribed = 0;
            while (secondAppointmentList.hasNext()) {
                Appointment secondAppointment = secondAppointmentList.next();
                if (firstAppointment.getRoomId().equals(secondAppointment.getRoomId())) {
                    if (secondAppointment.getAppointmentStatus().equals(AppointmentType.PENDING.getValue())) {
                        countOfWaiting++;
                        secondAppointmentList.remove();
                    }
                    if (!secondAppointment.getAppointmentStatus().equals(AppointmentType.PENDING.getValue()) &&
                            !secondAppointment.getAppointmentStatus().equals(AppointmentType.ABSENT.getValue())) {
                        countOfPrescribed++;
                        secondAppointmentList.remove();
                    }
                }
            }
            if(responseMap.get(firstAppointment.getRoomId()) == null) {
                responseMap.put(firstAppointment.getRoomId(), RoomStatusResponse.builder()
                        .roomId(firstAppointment.getRoomId())
                        .roomName(firstAppointment.getRoomName())
                        .waitingPatientNo(countOfWaiting)
                        .prescribedPatientNo(countOfPrescribed)
                        .build());
            }
        }
        return responseMap;
    }

    private Integer getSerialNo(AppointmentRequest appointmentRequest, String date) {
        String[] dt = date.split(" ");
        AppointmentSearchDto searchDto = AppointmentSearchDto.builder()
                .roomId(appointmentRequest.getRoomId())
                .appointmentStartDate(dt[0])
                .appointmentEndDate(dt[0])
                .build();
        Iterable<Appointment> appointmentList = appointmentTransform.retrieveAppointments(searchDto);
        if (appointmentList instanceof Collection) {
            return ((Collection<?>) appointmentList).size() + 1;
        }
        return 0;
    }

    private boolean isAppointmentUsed(AppointmentType appointmentType) {
        return !appointmentType.getValue().equals(AppointmentType.PENDING.getValue())
                && !appointmentType.getValue().equals(AppointmentType.ABSENT.getValue());
    }

    public byte[] generateDepartmentSerialSlip(String id) throws Exception {
        String jasperBuildFileLocation = "/reports/jrxml/opd_department_serial_slip_bn.jrxml";
        AppointmentResponse appointment = getAppointmentById(id);
        Map<String, Object> params = new HashMap<>();
        String eGenerationLogo = ResourceUtils.getFile("classpath:reports/images/eGeneration.png").getAbsolutePath();
        String marsLogo = ResourceUtils.getFile("classpath:reports/images/mars.png").getAbsolutePath();
        params.put("eGenerationLogo", ImageIO.read(new File(eGenerationLogo)));
        params.put("marsLogo", ImageIO.read(new File(marsLogo)));
        params.put("preparedAt", DateUtility.getStringFromDateTime(LocalDateTime.now(), "dd-MM-yyyy, hh:mm a"));
        return reportService.generateByte(jasperBuildFileLocation, params, new JRBeanCollectionDataSource(Collections.singleton(appointment)));
    }


    public Page<AppointmentResponse> searchAppointedPatient(AppointmentSearchDto searchDto) {

        final QAppointment qAppointment = QAppointment.appointment;
        final QTicket qTicket = QTicket.ticket;

        Predicate predicate = AppointmentPredicateService.getPatientAppointmentSearchPredicate(searchDto);

        Pageable pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize(),
                Sort.by("appointmentDate").ascending());

        final JPAQuery<Appointment> query = new JPAQuery<>(entityManager);
        query.from(qAppointment)
                .leftJoin(qAppointment.ticket, qTicket)
                .where(predicate)
                .orderBy(qAppointment.appointmentDate.asc())
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        var resultList = query.fetch().stream()
                .map(itm-> {
                    var patientInfo = registrationSupport
                            .getPatientRegInfo(PatientRegistrationSearch.builder()
                                    .patientRegId(itm.getTicket().getPatientRegId())
                                    .build());
                    System.out.println(patientInfo);
                    var  rest = new AppointmentResponse();
                    BeanUtils.copyProperties(itm, rest);
                    var ticket = itm.getTicket();
                    BeanUtils.copyProperties(ticket, rest);
                    BeanUtils.copyProperties(patientInfo, rest);
                    rest.setTicketId(ticket.getId());
                    rest.setGender(patientInfo.getGenderName());
                    rest.setAppointmentDate(DateUtility
                            .getStringFromDateTime(itm.getAppointmentDate(), DD_MM_YYYY));
                    return rest;
                }).collect(Collectors.toList());

        return new PageImpl<>(resultList, pageable, query.stream().count());


    }

    private Pageable getPageable(AppointmentSearchDto searchDto) {
        Pageable pageable;
        if (Objects.nonNull(searchDto.getSortKey())) {
            Sort sortCriteria;
            if (searchDto.getSortOrder().equals(SortOrder.DESC.getParamSortOrder())) {
                sortCriteria = Sort.by(convertToSortKey(searchDto.getSortKey())).descending();
            } else {
                sortCriteria = Sort.by(convertToSortKey(searchDto.getSortKey())).ascending();
            }
            pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize(), sortCriteria);
        } else {
            pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize());
        }
        return pageable;
    }

    private List<AppointmentResponse> filterAppointmentResponseByPatientNameAndPhoneNumber(AppointmentSearchDto searchDto, List<AppointmentResponse> resultList) {
        if(!StringUtils.isEmpty(searchDto.getPatientName()) && !StringUtils.isEmpty(searchDto.getPhoneNumber())){
            return resultList.stream().filter(a -> a.getPatientName().equals(searchDto.getPatientName())
                    && a.getPhoneNumber().equals(searchDto.getPhoneNumber())).collect(Collectors.toList());
        }
        else if(!StringUtils.isEmpty(searchDto.getPatientName())) {
            return resultList.stream().filter(a -> a.getPatientName().equals(searchDto.getPatientName())).collect(Collectors.toList());
        }
        else if(!StringUtils.isEmpty(searchDto.getPhoneNumber())) {
            return resultList.stream().filter(a -> a.getPhoneNumber().equals(searchDto.getPhoneNumber())).collect(Collectors.toList());
        }
        return resultList;
    }
}
