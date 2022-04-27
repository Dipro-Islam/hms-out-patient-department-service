package co.egen.somch.opd.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "opd_item_detail")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class ItemDetail {
	
	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;

	@Column(name = "item_name", length = 500)
	private String itemName;
	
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
	
	@Column(name = "urgent_fee_percent")
	private Double urgentFeePercent;
	
	@Column(name = "ipd_urg_percent")
	private Double ipdUrgPercent;
	
	@Column(name = "ipd_urg_amount")
	private Double ipdUrgAmount;
	
	@Column(name = "stat_fee_amount")
	private Double statFeeAmount;
	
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
	
	@Column(name = "manufacturer")
	private Integer manufacturer;
	
	@Column(name = "in_box_quantity")
	private Double inBoxQuantity;
	
	@Column(name = "generic_id")
	private String genericId;
	
	@Column(name = "route_id")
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
	
	@Column(name = "test_short_name")
	private String testShortName;

	@Column(name = "sam_id")
	private String samId;

	@Column(name = "con_id")
	private String conId;

	@Column(name = "default_analyzerpk_no")
	private String defaultAnalyzerNo;

	@Column(name = "test_temp_id")
	private String testTempId;

	@Column(name = "test_method", columnDefinition="text")
	private String testMethod;

	@Column(name = "report_header", length = 500)
	private String reportHeader;

	@Column(name = "note", columnDefinition="text")
	private String note;

	@Column(name = "interpretation", columnDefinition="text")
	private String interpretation;

	@Column(name = "comments", columnDefinition="text")
	private String comments;

	@Column(name = "plain_text", columnDefinition="text")
	private String plain_text;

	@Column(name = "sc_instructions", columnDefinition = "text")
	private String scInstructions;

	@Column(name = "sc_min_volume")
	private String scMinVolume;

	@Column(name = "report_group")
	private String reportGroup;

	@Column(name = "no_sample_coll_requester")
	private Integer noSampleCollRequester;

	@Column(name = "no_of_label")
	private Integer noOfLabel;

	@Column(name = "no_sam_coll")
	private Integer noSamColl;

	@Column(name = "single_test_ind")
	private Integer singleTestInd;

	@Column(name = "formula_app")
	private Integer formulaApp;

	@Column(name = "dyn_sql")
	private Integer dynSql;

	@Column(name = "wo_consd_sample")
	private String woConsdSample;

	@Column(name = "package_type")
	private String packageType;

	@Column(name = "default_discount_pct")
	private Double defaultDiscountPct;

	@Column(name = "re_order_level")
	private Integer reOrderLevel;

	@Column(name = "ref_hide_ind")
	private Integer refHideInd;

	@Column(name = "applied_for")
	private Character appliedFor;

	@Column(name = "ot_service_ind")
	private Integer otServiceInd;

	@Column(name = "dk_category_id")
	private String dkCategoryId;

	@Column(name = "dk_current_ind")
	private Integer dkCurrentInd;

	@Column(name = "vac_inf_age_below")
	private Integer vacInfAgeBelow;

	@Column(name = "vac_inf_age_below_type")
	private String vacInfAgeBelowType;

	@Column(name = "vac_inf_age_high")
	private Integer vacInfAgeHigh;

	@Column(name = "vac_inf_age_high_type")
	private String vacInfAgeHighType;

	@Column(name = "vac_chd_age_below")
	private Integer vacChdAgeBelow;

	@Column(name = "vac_chd_age_below_type")
	private String vacChdAgeBelowType;

	@Column(name = "vac_chd_age_high")
	private Integer vacChdAgeHigh;

	@Column(name = "vac_chd_age_high_type")
	private String vacChdAgeHighType;

	@Column(name = "vac_adl_age_below")
	private Integer vacAdlAgeBelow;

	@Column(name = "vac_adl_age_below_type")
	private String vacAdlAgeBelowType;

	@Column(name = "vac_adl_age_high")
	private Integer vacAdlAgeHigh;

	@Column(name = "vac_adl_age_high_type")
	private String vacAdlAgeHighType;

	@Column(name = "daycare_service_type")
	private Integer daycareServiceType;

	@Column(name = "bp_valid_days")
	private Integer bpValidDays;

	@Column(name = "blood_draw_ind")
	private Integer bloodDrawInd;

	@Column(name = "radio_tracer")
	private String radioTracer;

	@Column(name = "pkg_st_dt")
	private LocalDateTime pkgStDt;

	@Column(name = "pkg_exp_dt")
	private LocalDateTime pkgExpDt;

	@Column(name = "pkg_type_c_g")
	private String pkgTypeCG;

	@Column(name = "pkg_out_lh")
	private Integer pkgOutLh;

	@Column(name = "pkg_out_hc")
	private Integer pkgOutHc;

	@Column(name = "pkg_out_xl")
	private Integer pkgOutXl;

	@Column(name = "pkg_for_his_pat")
	private Integer pkgForHisPat;

	@Column(name = "pkg_dynamic")
	private Integer pkgDynamic;

	@Column(name = "pkg_days_app_ind")
	private Integer pkgDaysAppInd;

	@Column(name = "pkg_valid_days")
	private Integer pkgValidDays;

	@Column(name = "pkg_cov_type")
	private Integer pkgCovType;

	@Column(name = "vac_ned_ind")
	private Integer vacNedInd;

	@Column(name = "coll_ind")
	private Integer collInd;

	@Column(name = "coll_indi_needle")
	private Integer collIndiNeedle;

	@Column(name = "descr", columnDefinition = "text")
	private String descr;

	@Column(name = "subitem_of")
	private Integer subitemOf;

	@Column(name = "foreign_ind")
	private Integer foreignInd;

	@Column(name = "uoc_no")
	private Integer uocNo;

	@Column(name = "sp_type")
	private String spType;

	@Column(name = "lvl_no")
	private Integer lvlNo;

	@Column(name = "initial_price")
	private Integer initialPrice;

	@Column(name = "brand")
	private String brand;

	@Column(name = "model_info")
	private String modelInfo;

	@Column(name = "origin")
	private String origin;

	@Column(name = "cost_per")
	private Integer costPer;

	@Column(name = "reorder_type")
	private Character reorderType;

	@Column(name = "group_ind")
	private Integer groupInd;

	@Column(name = "asset_ind")
	private Integer assetInd;

	@Column(name = "serial_ind")
	private Integer serialInd;

	@Column(name = "expireable")
	private Integer expireable;

	@Column(name = "non_stock_ind")
	private Integer nonStockInd;

	@Column(name = "ignore_budget")
	private Integer ignoreBudget;

	@Column(name = "wastage_ind")
	private Integer wastageInd;

	@Column(name = "batch_issue_type")
	private String batchIssueType;

	@Column(name = "pur_account_id")
	private Integer purAccountId;

	@Column(name = "pur_ret_account_id")
	private Integer purRetAccountId;

	@Column(name = "wastage_item_id")
	private Integer wastageItemId;

	@Column(name = "serial_unit_of_measure_id")
	private Integer serialUnitOfMeasureId;

	@Column(name = "pr_unit_of_measure_id")
	private Integer prUnitOfMeasureId;

	@Column(name = "inv_unit_of_measure_id")
	private Integer invUnitOfMeasureId;

	@Column(name = "pd_unit_of_measure_id")
	private Integer pdUnitOfMeasureId;

	@Column(name = "pack_id")
	private String packId;

	@Column(name = "reference_company_no")
	private Integer referenceCompanyNo;

	@Column(name = "item_size_id")
	private String itemSizeId;

	@Column(name = "packing_pk_uom")
	private Double packingPkUom;

	@Column(name = "anaesthesia_cat_ind")
	private Integer anaesthesiaCatInd;

	@Column(name = "prd_op_quantity")
	private Double prdOpQuantity;

	@Column(name = "discount_per")
	private Double discountPer;

	@Column(name = "hs_code")
	private String hsCode;

	@Column(name = "trade_item_ind")
	private Integer tradeItemInd;

	@Column(name = "color_id")
	private String colorId;

	@Column(name = "ci_no")
	private Integer ciNo;

	@Column(name = "packing_group_ind")
	private Integer packingGroupInd;

	@Column(name = "srl_range_ind")
	private Integer srlRangeInd;

	@Column(name = "country_id")
	private Integer countryId;

	@Column(name = "supplier_id")
	private Integer supplierId;

	@Column(name = "testbygender_ind")
	private Integer testByGenderInd;

	@Column(name = "non_lab_patinfo")
	private Integer nonLabPatientInfo;

	@Column(name = "pkg_referral_ind")
	private Integer pkgReferralInd;

	@Column(name = "pkg_referral_amt")
	private Integer pkgReferralAmt;

	@Column(name = "pkg_referral_pct")
	private Integer pkgReferralPct;

	@Column(name = "test_perform_time")
	private LocalDateTime testPerformTime;

	@Column(name = "exceptional_item_ind")
	private Integer exceptionalItemInd;

	@Column(name = "item_uom_name")
	private String itemUomName;

	@Column(name = "item_type")
	private String itemType;

	@Column(name = "su_name")
	private String suName;

	@Column(name = "item_category")
	private String itemCategory;

	@Column(name = "pack_type")
	private String packType;

	@Column(name = "generic_name", columnDefinition = "text")
	private String genericName;

	@Column(name = "route_name")
	private String routeName;

	@Column(name = "route_name_nls")
	private String routeNameNls;

	@Column(name = "ot_duration")
	private String otDuration;

	@Column(name = "demand_ind")
	private Integer demandInd;

	@Column(name = "single_medicine_quantity_ind")
	private Integer singleMedicineQuantityInd;

	@Column(name = "generic_ind")
	private Integer genericInd;

	@Column(name = "actual_item")
	private String actualItem;

	@Column(name = "quantity_not_reduce_ind")
	private Integer quantityNotReduceInd;

	@Column(name = "med_power")
	private Integer medPower;

	@Column(name = "med_unit")
	private String medUnit;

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
