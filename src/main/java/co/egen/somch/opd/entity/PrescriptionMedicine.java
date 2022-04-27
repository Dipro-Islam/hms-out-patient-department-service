package co.egen.somch.opd.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "opd_prescription_medicine_info")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor

public class PrescriptionMedicine extends Auditable {

    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @Column(name = "prescription_id")
    private String prescriptionId; //todo

    @Column(name = "admission_id")
    private String admissionId;

    @Column(name = "item_id")
    private String itemId;

    @Column(name = "item_name")
    private String itemName;

    @Column(name = "pack_type")
    private String packType;

    @Column(name = "dosage")
    private String dosage;

    @Column(name = "duration")
    private String duration;

    @Column(name = "brand_id")
    private String brandId;

    @Column(name = "brand_name")
    private String brandName;

    @Column(name = "in_report_serial")
    private String inReportSerial;

    @Column(name = "quantity")
    private String quantity;

    @Column(name = "medicine_comment")
    private String medicineComment;

    @Column(name = "relation_with_meal")
    private String relationWithMeal;

    @Column(name = "route")
    private String route;

    @Column(name = "strength")
    private String strength;

    @Column(name = "continue_indicator")
    private String continueIndicator;

    @Column(name = "duration_comment")
    private String durationComment;

    @Column(name = "duration_monitor_unit")
    private String durationMonitorUnit;

    @Column(name = "medicine_status")
    private String medicineStatus;

    @Column(name = "mix_medicine_indicator")
    private String mixMedicineIndicator;

    @Column(name = "doctor_id")
    private String doctorId;  // todo

    @Column(name = "doctor_name")
    private String doctorName;

    @Column(name = "ipd_nurse_entry_indicator")
    private String ipdNurseEntryIndicator;

    @Column(name = "nurse_person_id")
    private String nursePersonId; // todo

    @Column(name = "nurse_name")
    private String nurseName;

    @Column(name = "single_medicine_quantity_ind")
    private String singleMedicineQuantityInd;

    @Column(name = "multi_dose_indicator")
    private String multiDoseIndicator;

    @Column(name = "additional_note")
    private String additionalNote;

    @Column(name = "mix_med_group_no")
    private String mixMedGroupNo;

    @Column(name = "mix_med_group_sequence")
    private String mixMedGroupSequence;

    @Column(name = "ot_note_type")
    private String otNoteType;

    @Column(name = "ot_request_id")
    private String otRequestId;

}
