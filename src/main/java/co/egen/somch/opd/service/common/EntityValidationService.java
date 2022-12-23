package co.egen.somch.opd.service.common;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.opd.controller.request_dto.PrescriptionTherapySearchDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.repository.*;
import com.querydsl.core.types.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class EntityValidationService {

  private final TicketRepository ticketRepository;
  private final AppointmentRepository appointmentRepository;
  private final OpdLookupDetailRepository lookupDetailRepository;
  private final DoctorRoomLogRepository doctorRoomLogRepository;
  private final OpdFavoriteRepository favoriteSetupRepository;
  private final OpdLookupDetailDepartmentRepository opdLookupDetailDepartmentRepository;
  private final PatientAllergyRepository patientAllergyRepository;
  private final PatientVitalRepository patientVitalRepository;
  private final PrescriptionRepository prescriptionRepository;
  private final PrescriptionEyeRepository prescriptionEyeRepository;
  private final PrescriptionTemplateRepository prescriptionTemplateRepository;
  private final OpdFavoriteRepository opdFavoriteRepository;
  private final FavoriteInvestigationRepository favoriteInvestigationRepository;
  private final FavoriteTreatmentRepository favoriteTreatmentRepository;
  private final FavoriteTherapyRepository favoriteTherapyRepository;

  public Ticket validateTicket(String id) {
    Objects.requireNonNull(id);
    return ticketRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("Ticket not found with id: [%s]", id)));
  }

  public Appointment validateAppointment(String id) {
    Objects.requireNonNull(id);
    return appointmentRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("Appointment not found with id: [%s]", id)));
  }

  public OpdLookupDetail validateLookupDetail(String id) {
    Objects.requireNonNull(id);
    return lookupDetailRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("LookupDetail not found with id: [%s]", id)));
  }

  public DoctorRoomLog validateDoctorRoomLog(String id) {
    Objects.requireNonNull(id);
    return doctorRoomLogRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("DoctorRoomLog not found with id: [%s]", id)));
  }

  public OpdFavorite validateFavoriteSetup(String id) {
    Objects.requireNonNull(id);
    return favoriteSetupRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("FavoriteSetup not found with id: [%s]", id)));
  }

  public OpdLookupDetailDepartment validateOpdLookupDetailDepartment(String id) {
    Objects.requireNonNull(id);
    return opdLookupDetailDepartmentRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("LookupDetailDepartment not found with id: [%s]", id)));
  }

  public PrescriptionAllergy validatePatientAllergy(String id) {
    Objects.requireNonNull(id);
    return patientAllergyRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("PatientAllergy not found with id: [%s]", id)));
  }

  public PrescriptionVital validatePatientVital(String id) {
    Objects.requireNonNull(id);
    return patientVitalRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("PatientVital not found with id: [%s]", id)));
  }

  public Prescription validatePrescription(String id) {
    Objects.requireNonNull(id);
    return prescriptionRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("Prescription not found with id: [%s]", id)));
  }

  public PrescriptionEye validatePrescriptionEye(String id) {
    Objects.requireNonNull(id);
    return prescriptionEyeRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("PrescriptionEye not found with id: [%s]", id)));
  }

  public PrescriptionTemplate validatePrescriptionTemplate(String id) {
    Objects.requireNonNull(id);
    return prescriptionTemplateRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("TemplateSetup not found with id: [%s]", id)));
  }

  public OpdFavorite validateFavorite(String id) {
    Objects.requireNonNull(id);
    return opdFavoriteRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("OpdFavorite not found with id: [%s]", id)));
  }

  public FavoriteInvestigation validateFavoriteInvestigation(String id) {
    Objects.requireNonNull(id);
    return favoriteInvestigationRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("FavoriteInvestigation not found with id: [%s]", id)));
  }


  public FavoriteTreatment validateFavoriteTreatment(String id) {
    Objects.requireNonNull(id);
    return favoriteTreatmentRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("FavoriteTreatment not found with id: [%s]", id)));
  }

  public FavoriteTherapy validateFavoriteTherapy(String id) {
    Objects.requireNonNull(id);
    return favoriteTherapyRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("FavoriteTreatment not found with id: [%s]", id)));
  }
}
