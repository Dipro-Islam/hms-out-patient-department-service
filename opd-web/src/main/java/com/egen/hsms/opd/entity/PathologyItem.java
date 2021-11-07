package com.egen.hsms.opd.entity;

import com.egen.hsms.common.entity.Auditable;
import com.egen.hsms.common.entity.Department;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.math.BigInteger;

@Entity
@Table(name = "sgc_serviceitem")
@Getter
@Setter
@NoArgsConstructor
public class PathologyItem extends Auditable<String> {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "item_pk_no")
    private Long id;

    @Column(name = "item_uid")
    private String itemUid;

    @Column(name = "item_name")
    private String itemName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "itemtype_pk_no")
    private SGCItemType sgcItemType;

    @OneToOne(cascade = CascadeType.DETACH, optional = true)
    @JoinColumn(name = "su_pk_no")
    private Department department;

    @Column(name = "active_stat")
    private Integer activeStatus;

    @Column(name = "sales_price")
    private Double salesPrice;

    @Column(name = "sales_price_previous")
    private Double salesPricePrevious;

    @Column(name = "purchase_price")
    private Double purchasePrice;

    @Column(name = "purchase_price_previous")
    private Double purchasePricePrevious;

    @Column(name = "vat")
    private Double vat;

    @Column(name = "disc_aplicable")
    private Integer discountAplicable;

    @Column(name = "max_disc_pct")
    private Double maxDiscountPackage;

    @Column(name = "max_disc_amt")
    private Double maxDiscountAmount;

    @Column(name = "urgent_fee_amt")
    private Double urgentFeeAmt;

    @Column(name = "urgent_fee_pct")
    private Double urgentFeePct;

//    @Column(name = "ipd_urg_pct")
//    private Double ipdUrgentPct;

//    @Column(name = "ipd_urg_amt")
//    private Double ipdUrgentAmt;

//    @Column(name = "stat_fee_amt")
//    private Double stateFeeAmt;

//    @Column(name = "stat_fee_pct")
//    private Double stateFeePct;

    @Column(name = "normal_delivery_hour")
    private Double normalDeliveryHour;

    @Column(name = "urgent_delivery_hour")
    private Double urgentDeliveryHour;

    @Column(name = "stat_delivery_hour")
    private Double statDeliveryHour;

    @Column(name = "exam_by_gender")
    private String examByGender;

    @Column(name = "ref_head_no")
    private Double referenceHeaderNumber;

//    @Column(name = "uom_pk_no")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "uom_pk_no")
    private PrescriptionLookupList unitOfMeasurement;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manufacturer_pk_no")
    private Supplier manufacturer;

    @Column(name = "in_box_qty")
    private BigInteger inBoxQuentity;

//    @Column(name = "generic_pk_no")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "generic_pk_no")
    private Generic generic;

    @Column(name = "route_pk_no")
    private Long routeId;

    @Column(name = "container_ind")
    private Integer containerIndicator;

    @Column(name = "analyzer_ind")
    private Integer analyzerIndicator;

    @Column(name = "modality_ind")
    private Integer modalityIndicator;

    @Column(name = "dynamic_rate_ind")
    private Integer dynamicRateInd;

    @Column(name = "emergency_item_ind")
    private Integer emergencyItemIndicator;

    @Column(name = "daycare_ind")
    private Integer daycareIndicator;

    @Column(name = "test_short_name")
    private String testShortName;

    @OneToOne(cascade = CascadeType.DETACH, optional = true)
    @JoinColumn(name = "sam_pk_no")
    private DMPSample dmpSample;

    @Column(name = "con_pk_no")
    private BigInteger configId;


    @OneToOne(cascade = CascadeType.DETACH, optional = true)
    @JoinColumn(name = "default_analyzerpk_no")
    private Analyzer analyzer;

    @OneToOne(cascade = CascadeType.DETACH, optional = true)
    @JoinColumn(name = "pres_template_pk_no")
    private PrescriptionTemplate prescriptionTemplate;

    @Column(name = "test_temp_pk_no")
    private Long testTemporaryId;

    @Column(name = "test_method")
    private String testMethod;

    @Column(name = "report_header")
    @Enumerated(EnumType.STRING)
    private ReportHeaderEnum reportHeader;

    @Column(name = "note")
    private String note;

    @Column(name = "interpretation")
    private String interpretation;

//    @Column(name = "comments")
//    private String comments;

    @Column(name = "plain_text")
    private String plainText;

    @Column(name = "sc_instructions")
    private String specialInstructions;

    @Column(name = "report_group")
    private String reportGroup;

    @Column(name = "no_sample_coll_req")
    private Integer numberOfSampleCollectionRequired;

    @Column(name = "no_of_label")
    private Integer numberOfLabel;

    @Column(name = "no_sam_coll")
    private Integer numberOfSampleCollection;

    @Column(name = "single_test_ind")
    private Integer singleTestIndicator;

    @Column(name = "formula_app")
    private Integer formulaApplication;

    @Column(name = "dyn_sql")
    private Integer dynamicSql;

//    @Column(name = "wo_consd_sample")
//    private Integer woConsdSample;

//    @Column(name = "pkg_type")
//    private String packageType;

//    @Column(name = "default_discount_pct")
//    private Double defaultDiscountPckage;

    @Column(name = "re_order_level")
    private Double reOrderLevel;

//    @Column(name = "ref_hide_ind")
//    private Integer referenceHideIndicator;

//    @Column(name = "applied_for")
//    private String appliedFor;

    @Column(name = "ot_service_ind")
    private Integer otServiceIndicator;

    @Column(name = "dk_category_pk_no")
    private BigInteger dkCategoryId;

//    @Column(name = "dk_current_ind")
//    private Integer dietAndKitchenCurrentIndicator;

    @Column(name = "vac_inf_age_below")
    private Double vacineInfantAgeBelow;

    @Column(name = "vac_inf_age_below_type")
    private String vaccineInfantAgeBelowType;

    @Column(name = "vac_inf_age_high")
    private Double vaccineInfantAgeHigh;

    @Column(name = "vac_inf_age_high_type")
    private String vaccineInfantAgeHighType;

    @Column(name = "vac_chd_age_below")
    private Double vaccineChildAgeBelow;

    @Column(name = "vac_chd_age_below_type")
    private String vaccineChildAgeBelowType;

    @Column(name = "vac_chd_age_high")
    private Double vaccineChildAgeHigh;

    @Column(name = "vac_chd_age_high_type")
    private String vaccineChildAgeHighType;

    @Column(name = "vac_adl_age_below")
    private Double vaccineAdultAgeBelow;

    @Column(name = "vac_adl_age_below_type")
    private String vaccineAdultAgeBelowType;

    @Column(name = "vac_adl_age_high")
    private Double vaccineAdultAgeHigh;

    @Column(name = "vac_adl_age_high_type")
    private String vaccineAdultAgeHighType;

//    @Column(name = "l_sl_trg_unit")
//    private Double lSltrgUnit;

//    @Column(name = "l_sl_trg_value")
//    private Double lSltrgValue;

//    @Column(name = "h_sl_trg_unit")
//    private Double hSltrgUnit;

//    @Column(name = "h_sl_trg_value")
//    private Double hSltrgValue;

//    @Column(name = "daycare_service_type")
//    private Double daycareServiceType;

//    @Column(name = "bp_valid_days")
//    private Double bpValidDays;

    @Column(name = "blood_draw_ind")
    private Double bloodDrawInd;

    @Column(name = "radio_tracer")
    private String radioTracer;

//    @Column(name = "pkg_st_dt")
//    @JsonFormat(pattern = "dd/MM/yyyy")
//    @Temporal(TemporalType.TIMESTAMP)
//    private Date pkgStDt;

//    @Column(name = "pkg_type_c_g")
//    private String pkgTypeCG;

//    @Column(name = "pkg_out_lh")
//    private Integer pkgOutLh;

//    @Column(name = "pkg_out_hc")
//    private Integer pkgOutHc;

//    @Column(name = "pkg_out_xl")
//    private Integer pkgOutXl;

//    @Column(name = "pkg_for_his_pat")
//    private Integer pkgForHisPat;

//    @Column(name = "pkg_dynamic")
//    private Integer pkgDynamic;

//    @Column(name = "pkg_days_app_ind")
//    private Integer pkgDaysAppInd;

//    @Column(name = "pkg_valid_days")
//    private Double pkgValidDays;

//    @Column(name = "pkg_cov_type")
//    private Integer pkgCovType;

    @Column(name = "vac_ned_ind")
    private Integer vacNeedInd;

//    @Column(name = "coll_ind")
//    private Integer collInd;

//    @Column(name = "coll_indi_needle")
//    private Integer collIndiNeedle;

//    @Column(name = "descr")
//    private String description;

    @Column(name = "subitem_of")
    private Double subitemOf;

    @Column(name = "foreign_ind")
    private Integer foreignInd;

//    @Column(name = "uoc_no")
//    private Double uocNo;

//    @Column(name = "sp_type")
//    private String spType;

//    @Column(name = "lvl_no")
//    private Integer lvlNo;

//    @Column(name = "initial_price")
//    private Double initialPrice;

    @Column(name = "brand")
    private String brand;

    @Column(name = "model_info")
    private String modelInfo;

    @Column(name = "origin")
    private String origin;

    @Column(name = "cost_per")
    private Double costPercentage;

    @Column(name = "reorder_type")
    private String reorderType;

    @Column(name = "group_ind")
    private Integer groupIndicator;

    @Column(name = "asset_ind")
    private Integer assetIndicator;

//    @Column(name = "srl_ind")
//    private Integer srlIndicator;

    @Column(name = "expireable")
    private Integer expireable;

    @Column(name = "non_stock_ind")
    private Integer nonStockIndicator;

    @Column(name = "ignor_budget")
    private Integer ignoreBudget;

    @Column(name = "wastage_ind")
    private Integer wastageIndicator;

    @Column(name = "exclude_req_ind")
    private Integer excludeReqIndicator;

    @Column(name = "batch_issue_type")
    private String batchIssueType;

    @Column(name = "pur_acc_pk_no")
    private BigInteger purchaseAccountId;

    @Column(name = "pur_ret_acc_pk_no")
    private BigInteger purchaseRetailAccountId;

//    @Column(name = "wastage_item_pk_no")
//    private BigInteger wastageItId;

//    @Column(name = "sl_uom_pk_no")
//    private BigInteger serialUnitOfMeasurementId;

//    @Column(name = "pr_uom_pk_no")
//    private BigInteger purchaseUnitOfMeasurementId;

//    @Column(name = "inv_uom_pk_no")
//    private BigInteger inventoryUnitOfMeasurementId;

//    @Column(name = "pd_uom_pk_no")
//    private BigInteger purchaseDeliveryUnitOfMeasurementId;

//    @Column(name = "pack_pk_no")
//    private Long packId;

//    @Column(name = "ref_company_no")
//    private Double refCompanyNo;

//    @Column(name = "itemsize_pk_no")
//    private Integer itemsizeId;

//    @Column(name = "packing_pk_uom")
//    private Double packingUom;

//    @Column(name = "anaesthesia_cat_ind")
//    private Integer anaesthesiaCatIndicator;

    @Column(name = "prd_op_qty")
    private Double productOpQty;

    @Column(name = "discount_per")
    private Integer discountPer;

    @Column(name = "hs_code")
    private String hsCode;

    @Column(name = "trade_item_ind")
    private Integer tradeItemIndicator;

    @Column(name = "color_pk_no")
    private BigInteger colorId;

//    @Column(name = "ci_no")
//    private Double ciNo;

    @Column(name = "packing_group_ind")
    private Integer packingGroupIndicator;

//    @Column(name = "srl_range_ind")
//    private Integer serialRangeIndicator;

    @Column(name = "country_pk_no")
    private BigInteger countryId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "supplier_pk_no")
    private Supplier supplier;

    @Column(name = "testbygender_ind")
    private Integer testByGenederIndicator;

//    @Column(name = "non_lab_patinfo")
//    private Double nonLabPatientInfo;

//    @Column(name = "pkg_referral_ind")
//    private Integer pkgReferralIndicator;

//    @Column(name = "pkg_referral_amt")
//    private Double pkgReferralAmt;

//    @Column(name = "pkg_referral_pct")
//    private Double pkgReferralPct;

//    @Column(name = "test_perform_time")
//    private Double testPerformTime;

    @Column(name = "exceptional_item_ind")
    private Integer exceptionalItemIndicator;

    @Column(name = "status")
    private Integer status;

    @Column(name = "item_uom_name")
    private String itemUomName;

    @Column(name = "item_type")
    private String itemType;

    @Column(name = "su_name")
    private String serviceUnitName;

    @Column(name = "item_category")
    private String itemCategory;

//    @Column(name = "pack_type")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pack_type")
    private PrescriptionLookupList packType;

    @Column(name = "generic_name")
    private String genericName;

    @Column(name = "route_name")
    private String routeName;

    @Column(name = "route_name_nls")
    private String routeNameNls;

    @Column(name = "ot_duration")
    private String otDuration;

//    @JsonFormat(pattern = "dd/MM/yyyy")
//    @Column(name = "pkg_exp_dt")
//    @Temporal(TemporalType.TIMESTAMP)
//    private Date expiredDate;

    @Column(name = "sc_min_volume")
    private String minimumCollectionVolume;

    @Column(name = "demand_ind")
    private Integer demandIndicator;

    @Column(name = "edsims_flag")
    private Integer edsimsFlag;

    @Column(name = "single_medicine_qty_ind")
    private Integer singleMedicineQtyIndicator;

    @Column(name = "generic_ind")
    private Integer genericIndicator;

    @Column(name = "quantity_not_reduce_ind")
    private Integer quantityAdjustExcludeIndicator;

}
