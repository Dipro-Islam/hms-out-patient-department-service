package co.egen.somch.opd.service.common;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class EntityValidationService {
  private final TicketRepository ticketRepository;
  private final AppointmentRepository appointmentRepository;
  private final OpdLookupRepository lookupRepository;
  private final OpdLookupDetailRepository lookupDetailRepository;
  private final AllergySetupRepository allergySetupRepository;
  private final DoctorRoomLogRepository doctorRoomLogRepository;
  private final DrugDiseaseInteractionRepository drugDiseaseInteractionRepository;
  private final DrugDrugInteractionRepository drugDrugInteractionRepository;
  private final FavoriteSetupRepository favoriteSetupRepository;
  private final ItemTypeRepository itemTypeRepository;
  private final OpdLookupDetailDepartmentRepository opdLookupDetailDepartmentRepository;
  private final OpdLookupDetailRelationRepository opdLookupDetailRelationRepository;
  private final PackTypeMapWithDoseRepository packTypeMapWithDoseRepository;
  private final PatientAllergyRepository patientAllergyRepository;
  private final PatientDrugDiseasesInteractionRepository patientDrugDiseasesInteractionRepository;
  private final PatientVitalRepository patientVitalRepository;
  private final PhysicalFindingRepository physicalFindingRepository;
  private final PrescriptionRepository prescriptionRepository;
  private final PrescriptionDetailRepository prescriptionDetailRepository;
  private final PrescriptionEyeRepository prescriptionEyeRepository;
  private final PrescriptionMedicineRepository prescriptionMedicineRepository;
  private final TemplateSetupRepository templateSetupRepository;
  private final TemplateSetupDetailRepository templateSetupDetailRepository;
  private final TemplateSetupMedicineRepository templateSetupMedicineRepository;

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

  public OpdLookup validateLookup(String id) {
    Objects.requireNonNull(id);
    return lookupRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("Lookup not found with id: [%s]", id)));
  }

  public OpdLookupDetail validateLookupDetail(String id) {
    Objects.requireNonNull(id);
    return lookupDetailRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("LookupDetail not found with id: [%s]", id)));
  }

  public AllergySetup validateAllergySetup(String id) {
    Objects.requireNonNull(id);
    return allergySetupRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("AllergySetup not found with id: [%s]", id)));
  }

  public DoctorRoomLog validateDoctorRoomLog(String id) {
    Objects.requireNonNull(id);
    return doctorRoomLogRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("DoctorRoomLog not found with id: [%s]", id)));
  }

  public DrugDiseaseInteraction validateDrugDiseaseInteraction(String id) {
    Objects.requireNonNull(id);
    return drugDiseaseInteractionRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("DrugDiseaseInteraction not found with id: [%s]", id)));
  }

  public DrugDrugInteraction validateDrugDrugInteraction(String id) {
    Objects.requireNonNull(id);
    return drugDrugInteractionRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("DrugDrugInteraction not found with id: [%s]", id)));
  }

  public FavoriteSetup validateFavoriteSetup(String id) {
    Objects.requireNonNull(id);
    return favoriteSetupRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("FavoriteSetup not found with id: [%s]", id)));
  }

  public ItemType validateItemType(String id) {
    Objects.requireNonNull(id);
    return itemTypeRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("ItemType not found with id: [%s]", id)));
  }

  public OpdLookupDetailDepartment validateOpdLookupDetailDepartment(String id) {
    Objects.requireNonNull(id);
    return opdLookupDetailDepartmentRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("LookupDetailDepartment not found with id: [%s]", id)));
  }

  public OpdLookupDetailRelation validateOpdLookupDetailRelation(String id) {
    Objects.requireNonNull(id);
    return opdLookupDetailRelationRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("LookupDetailRelation not found with id: [%s]", id)));
  }

  public PackTypeMapWithDose validatePackTypeMapWithDose(String id) {
    Objects.requireNonNull(id);
    return packTypeMapWithDoseRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("PackTypeMapWithDose not found with id: [%s]", id)));
  }

  public PatientAllergy validatePatientAllergy(String id) {
    Objects.requireNonNull(id);
    return patientAllergyRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("PatientAllergy not found with id: [%s]", id)));
  }

  public PatientDrugDiseasesInteraction validatePatientDrugDiseases(String id) {
    Objects.requireNonNull(id);
    return patientDrugDiseasesInteractionRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("PatientDrugDiseasesInteraction not found with id: [%s]", id)));
  }

  public PatientVital validatePatientVital(String id) {
    Objects.requireNonNull(id);
    return patientVitalRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("PatientVital not found with id: [%s]", id)));
  }

  public PhysicalFinding validatePhysicalFinding(String id) {
    Objects.requireNonNull(id);
    return physicalFindingRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("PhysicalFinding not found with id: [%s]", id)));
  }

  public Prescription validatePrescription(String id) {
    Objects.requireNonNull(id);
    return prescriptionRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("Prescription not found with id: [%s]", id)));
  }

  public PrescriptionDetail validatePrescriptionDetail(String id) {
    Objects.requireNonNull(id);
    return prescriptionDetailRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("PrescriptionDetail not found with id: [%s]", id)));
  }

  public PrescriptionEye validatePrescriptionEye(String id) {
    Objects.requireNonNull(id);
    return prescriptionEyeRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("PrescriptionEye not found with id: [%s]", id)));
  }

  public PrescriptionMedicine validatePrescriptionMedicine(String id) {
    Objects.requireNonNull(id);
    return prescriptionMedicineRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("PrescriptionMedicine not found with id: [%s]", id)));
  }

  public TemplateSetup validateTemplateSetup(String id) {
    Objects.requireNonNull(id);
    return templateSetupRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("TemplateSetup not found with id: [%s]", id)));
  }

  public TemplateSetupDetail validateTemplateSetupDetail(String id) {
    Objects.requireNonNull(id);
    return templateSetupDetailRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("TemplateSetupDetail not found with id: [%s]", id)));
  }

  public TemplateSetupMedicine validateTemplateSetupMedicine(String id) {
    Objects.requireNonNull(id);
    return templateSetupMedicineRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(String
            .format("TemplateSetupMedicine not found with id: [%s]", id)));
  }
}
