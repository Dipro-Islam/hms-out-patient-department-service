//package co.egen.somch.opd.controller.response_dto;
//
//import co.egen.somch.common.dto.opd_service.PrescriptionDoseDto;
//import co.egen.somch.common.enums.opd_service.MedicationType;
//import lombok.*;
//
//import javax.persistence.EnumType;
//import javax.persistence.Enumerated;
//import java.util.List;
//
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class PrescriptionMedicationQuantityDto {
//    private String id;
//    private String prescriptionNcId;
//    private String prescriptionId;
//    private String prescribedById;
//    private String prescribedByName;
//    private String patientId;
//    private String patientRegId;
//    private String admissionId;
//    @Enumerated(EnumType.STRING)
//    private MedicationType medicationType;
//    private String medicinePackTypeId;
//    private String medicinePackTypeName;
//    private String genericId;
//    private String genericName;
//    private String medicineId;
//    private String medicineName;
//    private Double totalMedicineQuantity;
//    private Double givenMedicineQuantity;
//    private String replaceMedicineId;
//    private String replaceMedicineName;
//    private Double givenReplaceMedicineQuantity;
//    private String routeId;
//    private String routeName;
//    private String detailNote;
//    private Integer medicationSequence;
//    private String referenceId;
//    List<PrescriptionDoseDto> prescriptionDoseDtoList;
//}
