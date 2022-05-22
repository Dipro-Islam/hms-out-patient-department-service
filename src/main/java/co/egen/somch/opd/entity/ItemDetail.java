package co.egen.somch.opd.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "opd_item_detail")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class ItemDetail extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "item_name", length = 200)
  private String itemName;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "item_type_id", foreignKey = @ForeignKey(name = "fk_opd_item_detail_item_type_id"))
  private ItemType itemType;

  @Column(name = "item_type_id", insertable = false, updatable = false)
  private String itemTypeId;

  @Column(name = "department_id")
  private String departmentId;

  @Column(name = "active_status")
  private String activeStatus;

  @Column(name = "sales_price")
  private Integer salesPrice;

  @Column(name = "sales_price_previous")
  private Integer salesPricePrevious;

  @Column(name = "purchase_price")
  private Integer purchasePrice;

  @Column(name = "purchase_price_previous")
  private Integer purchasePricePrevious;

  @Column(name = "vat")
  private Integer vat;

  @Column(name = "disc_applicable")
  private Integer discApplicable;

  @Column(name = "maximum_discount_percent")
  private Double maximumDiscountPercent;

  @Column(name = "maximum_discount_amount")
  private Double maximumDiscountAmount;

  @Column(name = "urgent_fee_amount")
  private Double urgentFeeAmount;

  @Column(name = "ipd_urg_amount")
  private Double ipdUrgAmount;

  @Column(name = "stat_fee_percent")
  private Double statFeePercent;

  @Column(name = "normal_delivery_hour")
  private Double normalDeliveryHour;

  @Column(name = "urgent_delivery_hour")
  private Double urgentDeliveryHour;

  @Column(name = "stat_delivery_hour")
  private Double statDeliveryHour;

  @Column(name = "reference_head_no")
  private Double referenceHeadNo;

  @Column(name = "unit_of_measure_id")
  private Double unitOfMeasureId;

  @Column(name = "manufacturer_id")
  private String manufacturerId;

  @Column(name = "in_box_quantity")
  private Double inBoxQuantity;

  @Column(name = "generic_id")
  private String genericId;

  @Column(name = "pms_route_id ")
  private String routeId;

  @Column(name = "container_ind")
  private Integer containerInd;

  @Column(name = "analyzer_ind")
  private Integer analyzerInd;

  @Column(name = "modality_ind")
  private Integer modalityInd;

  @Column(name = "dynamic_rate_ind")
  private Integer dynamicRateInd;

  @Column(name = "emergency_item_ind")
  private Integer emergencyItemInd;

  @Column(name = "daycare_ind")
  private Integer daycareInd;

  @Column(name = "test_short_name", length = 200)
  private String testShortName;

  @Column(name = "test_sample_id")
  private String testSampleId;

  @Column(name = "default_analyzerpk_no")
  private String defaultAnalyzerNo;

  @Column(name = "test_template_id")
  private String testTemplateId;

  @Column(name = "test_method" , length = 2000)
  private String testMethod;

  @Column(name = "report_header", length = 2000)
  private String reportHeader;

  @Column(name = "comments", length = 2000)
  private String comments;

  @Column(name = "report_group", length = 2000)
  private String reportGroup;

  @Column(name = "no_sample_coll_req")
  private Integer noSampleCollReq;

  @Column(name = "no_sam_coll")
  private Integer noSamColl;

  @Column(name = "single_test_ind")
  private Integer singleTestInd;

  @Column(name = "re_order_level")
  private Integer reOrderLevel;

  @Column(name = "ot_service_ind")
  private Integer otServiceInd;

  @Column(name = "brand", length = 200)
  private String brand;

  @Column(name = "model_info", length = 200)
  private String modelInfo;

  @Column(name = "origin", length = 200)
  private String origin;

  @Column(name = "expirable")
  private Integer expirable;

  @Column(name = "batch_issue_type", length = 200)
  private String batchIssueType;

  @Column(name = "pur_account_id", length = 60)
  private String purAccountId;

  @Column(name = "pur_ret_account_id", length = 60)
  private String purRetAccountId;

  @Column(name = "item_uom_name", length = 200)
  private String itemUomName;

  @Column(name = "item_category", length = 200)
  private String itemCategory;

  @Column(name = "pack_type", length = 200)
  private String packType;

  @Column(name = "generic_name", length = 200)
  private String genericName;

  @Column(name = "route_name", length = 200)
  private String routeName;

  @Column(name = "ot_duration", length = 200)
  private String otDuration;

  @Column(name = "medicine_power")
  private Double medicinePower;

  @Column(name = "medicine_unit", length = 200)
  private String medicineUnit;

  @OneToMany(mappedBy = "itemDetail", fetch = FetchType.LAZY)
  private List<PrescriptionMedicine> prescriptionMedicineList;

  @OneToMany(mappedBy = "itemDetail", fetch = FetchType.LAZY)
  private List<TemplateSetupMedicine> templateSetupMedicineList;

  @OneToMany(mappedBy = "itemDetail", fetch = FetchType.LAZY)
  private List<DrugDiseaseInteraction> drugDiseaseInteractionList;

  @OneToMany(mappedBy = "itemDetailDrug", fetch = FetchType.LAZY)
  private List<DrugDrugInteraction> drugDrugInteractionListDrug;

  @OneToMany(mappedBy = "itemDetailInteractDrug", fetch = FetchType.LAZY)
  private List<DrugDrugInteraction> drugDrugInteractionListInteractDrug;

  @OneToMany(mappedBy = "itemDetail", fetch = FetchType.LAZY)
  private List<PatientDrugDiseasesInteraction> patientDrugDiseasesInteractionList;

}
