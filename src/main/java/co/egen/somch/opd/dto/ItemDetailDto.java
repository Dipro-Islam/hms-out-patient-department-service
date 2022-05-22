package co.egen.somch.opd.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class ItemDetailDto {
  private String id;
  private String itemName;
  private ItemTypeDto itemTypeDto;
  private String itemTypeId;
  private String departmentId;
  private String activeStatus;
  private Integer salesPrice;
  private Integer salesPricePrevious;
  private Integer purchasePrice;
  private Integer purchasePricePrevious;
  private Integer vat;
  private Integer discApplicable;
  private Double maximumDiscountPercent;
  private Double maximumDiscountAmount;
  private Double urgentFeeAmount;
  private Double ipdUrgAmount;
  private Double statFeePercent;
  private Double normalDeliveryHour;
  private Double urgentDeliveryHour;
  private Double statDeliveryHour;
  private Double referenceHeadNo;
  private Double unitOfMeasureId;
  private String manufacturerId;
  private Double inBoxQuantity;
  private String genericId;
  private String routeId;
  private Integer containerInd;
  private Integer analyzerInd;
  private Integer modalityInd;
  private Integer dynamicRateInd;
  private Integer emergencyItemInd;
  private Integer daycareInd;
  private String testShortName;
  private String testSampleId;
  private String defaultAnalyzerNo;
  private String testTemplateId;
  private String testMethod;
  private String reportHeader;
  private String comments;
  private String reportGroup;
  private Integer noSampleCollReq;
  private Integer noSamColl;
  private Integer singleTestInd;
  private Integer reOrderLevel;
  private Integer otServiceInd;
  private String brand;
  private String modelInfo;
  private String origin;
  private Integer expirable;
  private String batchIssueType;
  private String purAccountId;
  private String purRetAccountId;
  private String itemUomName;
  private String itemCategory;
  private String packType;
  private String genericName;
  private String routeName;
  private String otDuration;
  private Double medicinePower;
  private String medicineUnit;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  protected LocalDateTime createdDate;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  protected LocalDateTime lastModifiedDate;
}
